package org.shari.utilitycommands.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import org.shari.utilitycommands.storage.DeathLocationData;
import org.shari.utilitycommands.storage.DeathStorage;
import org.shari.utilitycommands.util.ChatUtil;

import static net.minecraft.commands.Commands.literal;

public final class LastDeathCommand {

    public static void register() {
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) ->
                        dispatcher.register(literal("lastdeath")
                                .executes(LastDeathCommand::execute)));
    }

    private static int execute(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();

        DeathLocationData death = DeathStorage.getLastDeath(player.getUUID()).orElse(null);

        if (death == null) {
            player.sendSystemMessage(ChatUtil.createNoDeathMessage());
            return 0;
        }

        player.sendSystemMessage(ChatUtil.createLastDeathMessage(death));

        return Command.SINGLE_SUCCESS;
    }
}