package com.corewars;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.ScoreAccess;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;

public final class CoreWarsMod implements ModInitializer {
    public static final String MOD_ID = "corewars";
    public static final ResourceKey<Item> VOID_REAPER_KEY = ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, "void_reaper"));
    public static final ResourceKey<Item> CORE_BREAKER_KEY = ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, "core_breaker"));
    public static final Item VOID_REAPER = registerItem(VOID_REAPER_KEY);
    public static final Item CORE_BREAKER = registerItem(CORE_BREAKER_KEY);

    private static Item registerItem(ResourceKey<Item> key) {
        Item item = new Item(new Item.Properties().setId(key).stacksTo(1));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }
    public static final MatchState MATCH = new MatchState();

    @Override
    public void onInitialize() {
        registerCommands();
        registerCombat();
        ServerTickEvents.END_SERVER_TICK.register(MATCH::tick);
        ServerLifecycleEvents.SERVER_STARTED.register(CoreWarsMod::initializeEconomy);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> initializePlayer(server, handler.getPlayer()));
    }

    private static void initializeEconomy(MinecraftServer server) {
        runConsole(server, "scoreboard objectives add cw_coins dummy");
        runConsole(server, "scoreboard objectives add cw_initialized dummy");
        runConsole(server, "team add cw_red");
        runConsole(server, "team modify cw_red color red");
        runConsole(server, "team modify cw_red friendlyFire false");
        runConsole(server, "team add cw_blue");
        runConsole(server, "team modify cw_blue color aqua");
        runConsole(server, "team modify cw_blue friendlyFire false");
    }

    private static void initializePlayer(MinecraftServer server, ServerPlayer player) {
        String name = player.getScoreboardName();
        if (!name.matches("[A-Za-z0-9_]{1,16}")) return;
        runConsole(server, "scoreboard players add " + name + " cw_coins 0");
        runConsole(server, "execute unless score " + name + " cw_initialized matches 1 run scoreboard players set " + name + " cw_coins 100");
        runConsole(server, "scoreboard players set " + name + " cw_initialized 1");
        player.sendSystemMessage(Component.literal("§6Core Wars wallet ready. Starting balance: 100 coins."));
    }

    private static void runConsole(MinecraftServer server, String command) {
        try { server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), command); }
        catch (Exception ignored) { }
    }

    private static int purchase(net.minecraft.commands.CommandSourceStack source, Item item, String itemName, int cost) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        String name = player.getScoreboardName();
        if (!name.matches("[A-Za-z0-9_]{1,16}")) return 0;
        Scoreboard scoreboard = source.getServer().getScoreboard();
        Objective coins = scoreboard.getObjective("cw_coins");
        if (coins == null) {
            player.sendSystemMessage(Component.literal("§cCore Wars economy is not initialized."));
            return 0;
        }
        ScoreAccess balance = scoreboard.getOrCreatePlayerScore((ScoreHolder) player, coins);
        if (balance.get() < cost) {
            player.sendSystemMessage(Component.literal("§cNot enough coins. Required: " + cost + ". Your balance: " + balance.get() + "."));
            return 0;
        }
        balance.set(balance.get() - cost);
        player.getInventory().add(new net.minecraft.world.item.ItemStack(item));
        player.sendSystemMessage(Component.literal("§aPurchased " + itemName + " for " + cost + " coins."));
        return 1;
    }

    private static int chooseTeam(net.minecraft.commands.CommandSourceStack source, String team) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        runConsole(source.getServer(), "team join " + team + " " + player.getScoreboardName());
        player.sendSystemMessage(Component.literal(team.equals("cw_red") ? "§cYou joined RED." : "§bYou joined BLUE."));
        return 1;
    }

    private static int damageCoreCommand(net.minecraft.commands.CommandSourceStack source, boolean red, int damage) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        if (player.getTeam() == null || !player.getTeam().getName().equals(red ? "cw_blue" : "cw_red")) {
            player.sendSystemMessage(Component.literal("§cOnly the opposing team can damage that core."));
            return 0;
        }
        return MATCH.damageCore(source.getServer(), red, damage);
    }

    private static void registerCombat() {
        AttackEntityCallback.EVENT.register((player, world, hand, target, hit) -> {
            if (!(player instanceof ServerPlayer) || world.isClientSide()) return InteractionResult.PASS;
            ServerPlayer serverPlayer = (ServerPlayer) player;
            net.minecraft.world.item.ItemStack weaponStack = player.getItemInHand(hand);
            Item held = weaponStack.getItem();
            if (held != VOID_REAPER && held != CORE_BREAKER) return InteractionResult.PASS;
            if (player.getCooldowns().isOnCooldown(weaponStack)) return InteractionResult.SUCCESS;

            float bonus = held == VOID_REAPER ? 5.0F : 3.0F;
            boolean landed = target.hurtServer((ServerLevel) world, serverPlayer.damageSources().playerAttack(player), bonus);
            if (landed) {
                if (held == VOID_REAPER) player.heal(1.5F);
                player.getCooldowns().addCooldown(weaponStack, held == VOID_REAPER ? 12 : 8);
                serverPlayer.sendSystemMessage(Component.literal(held == VOID_REAPER
                    ? "§5Void Reaper §7drains the target and restores a heart."
                    : "§bCore Breaker §7strikes for bonus damage."));
            }
            return InteractionResult.SUCCESS;
        });
    }

    private static void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            com.mojang.brigadier.builder.LiteralArgumentBuilder<net.minecraft.commands.CommandSourceStack> root = Commands.literal("corewars");
            root.then(Commands.literal("help").executes(ctx -> {
                ctx.getSource().sendSystemMessage(Component.literal("§bCore Wars§r: /corewars team red|blue, start, stop, shop, buy <void_reaper|core_breaker>, stats, core <red|blue> <damage>"));
                return 1;
            }));
            root.then(Commands.literal("start").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes(ctx -> {
                MATCH.start(ctx.getSource().getServer());
                return 1;
            }));
            root.then(Commands.literal("stop").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS)).executes(ctx -> {
                MATCH.stop(ctx.getSource().getServer(), "Match stopped by host.");
                return 1;
            }));
            root.then(Commands.literal("team")
                .then(Commands.literal("red").executes(ctx -> chooseTeam(ctx.getSource(), "cw_red")))
                .then(Commands.literal("blue").executes(ctx -> chooseTeam(ctx.getSource(), "cw_blue"))));
            root.then(Commands.literal("shop").executes(ctx -> {
                ServerPlayer p = ctx.getSource().getPlayerOrException();
                p.sendSystemMessage(Component.literal("§6CORE WARS ARMOURY\n§5/corewars buy void_reaper — 40 coins; leeches health\n§b/corewars buy core_breaker — 60 coins; bonus strike damage\n§7Balance: /scoreboard players get @s cw_coins"));
                return 1;
            }));
            root.then(Commands.literal("buy")
                .then(Commands.literal("void_reaper").executes(ctx -> purchase(ctx.getSource(), VOID_REAPER, "Void Reaper", 40)))
                .then(Commands.literal("core_breaker").executes(ctx -> purchase(ctx.getSource(), CORE_BREAKER, "Core Breaker", 60))));
            root.then(Commands.literal("stats").executes(ctx -> {
                ctx.getSource().sendSystemMessage(Component.literal(MATCH.statusLine()));
                return 1;
            }));
            root.then(Commands.literal("core")
                .then(Commands.literal("red").then(Commands.argument("damage", IntegerArgumentType.integer(1, 100))
                    .executes(ctx -> damageCoreCommand(ctx.getSource(), true, IntegerArgumentType.getInteger(ctx, "damage")))))
                .then(Commands.literal("blue").then(Commands.argument("damage", IntegerArgumentType.integer(1, 100))
                    .executes(ctx -> damageCoreCommand(ctx.getSource(), false, IntegerArgumentType.getInteger(ctx, "damage"))))));
            dispatcher.register(root);
        });
    }

    public static final class MatchState {
        private boolean running;
        private int ticksLeft;
        private int prepSeconds;
        private int redCore = 100;
        private int blueCore = 100;

        public void start(MinecraftServer server) {
            if (running) {
                server.getPlayerList().broadcastSystemMessage(Component.literal("§cCore Wars is already running."), false);
                return;
            }
            boolean redPresent = server.getPlayerList().getPlayers().stream().anyMatch(p -> p.getTeam() != null && p.getTeam().getName().equals("cw_red"));
            boolean bluePresent = server.getPlayerList().getPlayers().stream().anyMatch(p -> p.getTeam() != null && p.getTeam().getName().equals("cw_blue"));
            if (!redPresent || !bluePresent) {
                server.getPlayerList().broadcastSystemMessage(Component.literal("§eBoth teams need a player. Use /corewars team red and /corewars team blue."), false);
                return;
            }
            running = true;
            ticksLeft = 600 * 20;
            prepSeconds = 60;
            redCore = blueCore = 100;
            server.getPlayerList().broadcastSystemMessage(Component.literal("§bCORE WARS §7— 60 seconds preparation. /corewars help"), false);
        }

        public void stop(MinecraftServer server, String message) {
            running = false;
            ticksLeft = 0;
            server.getPlayerList().broadcastSystemMessage(Component.literal("§c" + message), false);
        }

        public int damageCore(MinecraftServer server, boolean red, int damage) {
            if (!running) {
                server.getPlayerList().broadcastSystemMessage(Component.literal("§cNo active Core Wars match."), false);
                return 0;
            }
            if (prepSeconds > 0) {
                server.getPlayerList().broadcastSystemMessage(Component.literal("§eCores are shielded during preparation."), false);
                return 0;
            }
            if (red) redCore = Math.max(0, redCore - damage); else blueCore = Math.max(0, blueCore - damage);
            int hp = red ? redCore : blueCore;
            server.getPlayerList().broadcastSystemMessage(Component.literal((red ? "§cRED" : "§bBLUE") + " CORE: " + hp + "%"), false);
            if (hp == 0) stop(server, (red ? "BLUE" : "RED") + " team wins — enemy core destroyed!");
            return 1;
        }

        public void tick(MinecraftServer server) {
            if (!running || server.getTickCount() % 20 != 0) return;
            ticksLeft = Math.max(0, ticksLeft - 20);
            boolean wasProtected = prepSeconds > 0;
            if (prepSeconds > 0) prepSeconds--;
            if (wasProtected && prepSeconds == 0) server.getPlayerList().broadcastSystemMessage(Component.literal("§cCore shields down — battle live!"), false);
            if (ticksLeft == 0) stop(server, "Time expired. Match drawn.");
        }

        public String statusLine() {
            return "§bCore Wars§r: " + (running ? "§aLIVE" : "§7waiting") + " | RED " + redCore + "% | BLUE " + blueCore + "% | prep " + prepSeconds + "s";
        }
    }
}
