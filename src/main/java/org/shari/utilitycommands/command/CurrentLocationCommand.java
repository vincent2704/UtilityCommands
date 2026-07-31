package org.shari.utilitycommands.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import static net.minecraft.commands.Commands.literal;

public class CurrentLocationCommand {

    public static void register() {
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) ->
                        dispatcher.register(literal("location")
                                .executes(CurrentLocationCommand::execute)));
    }

    private static int execute(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();

        BlockPos position = player.blockPosition();
        int x = position.getX();
        int y = position.getY();
        int z = position.getZ();
        String dimension = player.level().dimension().identifier().toString();

        String locationInfo = "Obecna lokalizacja: X: %d, Y: %d, Z: %d [%s]".formatted(x, y, z, dimension);

        player.sendSystemMessage(Component.literal(locationInfo).withStyle(ChatFormatting.GOLD));

        return Command.SINGLE_SUCCESS;
    }

}
