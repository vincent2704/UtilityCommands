package org.shari.utilitycommands.events;


import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import org.shari.utilitycommands.storage.DeathLocationData;
import org.shari.utilitycommands.storage.DeathStorage;

public final class DeathEvents {

    public static void register() {
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
                    if (!(entity instanceof ServerPlayer player)) {
                        return;
                    }
                    handlePlayerDeath(player);
                }
        );
    }

    private static void handlePlayerDeath(ServerPlayer player) {
        BlockPos position = player.blockPosition();

        String dimension = player.level()
                .dimension()
                .identifier()
                .toString();

        DeathLocationData deathLocation =
                new DeathLocationData(
                        position.getX(), position.getY(), position.getZ(), dimension, System.currentTimeMillis());

        DeathStorage.saveDeath(player.getUUID(), deathLocation);
    }
}