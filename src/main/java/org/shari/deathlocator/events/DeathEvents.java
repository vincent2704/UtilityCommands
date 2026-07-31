package org.shari.deathlocator.events;


import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import org.shari.deathlocator.DeathLocatorMod;
import org.shari.deathlocator.storage.DeathLocationData;
import org.shari.deathlocator.storage.DeathStorage;
import org.shari.deathlocator.util.ChatUtil;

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

        player.sendSystemMessage(ChatUtil.createDeathMessage(deathLocation));

        DeathLocatorMod.LOGGER.info("Gracz {} zmarł na pozycji {}, {}, {} w wymiarze {}.",
                player.getName().getString(), deathLocation.x(), deathLocation.y(), deathLocation.z(),
                deathLocation.dimension());
    }
}