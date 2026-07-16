// net/anas/doubledropmod/DoubleDropCommands.java
package net.anas.doubledropmod;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.permissions.Permissions;

public class DoubleDropCommands {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("doubledrop")
                        .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR)) // ต้องเป็น op ระดับ 2 ขึ้นไป (เหมือน /gamerule)
                        .then(Commands.literal("get")
                                .executes(DoubleDropCommands::executeGet))
                        .then(Commands.literal("set")
                                .then(Commands.argument("multiplier", IntegerArgumentType.integer(1))
                                        .executes(DoubleDropCommands::executeSet)))));
    }

    private static int executeGet(CommandContext<CommandSourceStack> context) {
        int current = DoubleDropConfig.INSTANCE.dropMultiplier;
        context.getSource().sendSuccess(() -> Component.literal("Current drop multiple: x" + current), false);
        return 1;
    }

    private static int executeSet(CommandContext<CommandSourceStack> context) {
        int value = IntegerArgumentType.getInteger(context, "multiplier");
        DoubleDropConfig.INSTANCE.dropMultiplier = value;
        DoubleDropConfig.save();
        context.getSource().sendSuccess(() -> Component.literal("You set drop multipliers into" + value), true);
        return 1;
    }
}