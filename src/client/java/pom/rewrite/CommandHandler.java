package pom.rewrite;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import pom.rewrite.features.debug.Logging;
import pom.rewrite.utility.Util;
import pom.rewrite.utility.server.ServerStats;

public class CommandHandler {

    private final Minecraft mc = Minecraft.getInstance();

    public void registerCommands(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(ClientCommands.literal("pom")
                .executes(context -> {
                    Util.sendMsg(Component.literal("Open Ping Offset Miner from OneConfig's configured keybind or mod list."));
                    return 1;
                })
                .then(ClientCommands.literal("tps")
                        .executes(context -> {
                            Util.sendMsg(
                                    Component.empty()
                                            .append(Component.literal("TPS: ")).withStyle(ChatFormatting.BOLD, ChatFormatting.WHITE)
                                            .append(Component.literal(String.format(String.format("%.1f", ServerStats.getTps()))).withStyle(ChatFormatting.BOLD, ChatFormatting.AQUA))
                            );
                            return -1;
                        }))
                .then(ClientCommands.literal("ping")
                        .executes(context -> {
                            Util.sendMsg(
                                    Component.empty()
                                            .append(Component.literal("Ping: ")).withStyle(ChatFormatting.BOLD, ChatFormatting.WHITE)
                                            .append(Component.literal(String.valueOf(ServerStats.getPing())).withStyle(ChatFormatting.BOLD, ChatFormatting.AQUA))
                            );
                            return -1;
                        }))
                .then(ClientCommands.literal("hud")
                        .executes(context -> {
                            Util.sendMsg(Component.literal("Use OneConfig's HUD editor to position and configure POM HUDs."));
                            return 1;
                        }))
        );
        dispatcher.register(ClientCommands.literal("igetit").executes(context -> {
            mc.execute(() -> {
                Logging.igetit.setEnabled(true);
            });
            return -1;
        }));
        dispatcher.register(ClientCommands.literal("idontgetit").executes(context -> {
            mc.execute(() -> {
                Logging.igetit.setEnabled(false);
            });
            return -1;
        }));
    }
}
