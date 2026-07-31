package org.shari.deathlocator;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Deathlocator implements ModInitializer {

    public static final String MOD_ID = "death_location";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (!(entity instanceof ServerPlayer player)) {
                return;
            }

            BlockPos deathPosition = player.blockPosition();

            int x = deathPosition.getX();
            int y = deathPosition.getY();
            int z = deathPosition.getZ();

            String dimension = player.level()
                    .dimension()
                    .identifier()
                    .toString();

            Component message = Component.empty()
                    .append(Component.literal("Zdechłeś frajerze! ")
                            .withStyle(ChatFormatting.RED))
                    .append(Component.literal("Miejsce, gdzie dałeś dupy: ")
                            .withStyle(ChatFormatting.GRAY))
                    .append(Component.literal("X: " + x + ", Y: " + y + ", Z: " + z)
                            .withStyle(ChatFormatting.YELLOW))
                    .append(Component.literal(" [" + dimension + "]")
                            .withStyle(ChatFormatting.DARK_GRAY));

            player.sendSystemMessage(message);

            LOGGER.info("{} zdechł na pozycji {}, {}, {} w wymiarze {}. Zajebany przez: {}",
                    player.getName().getString(), x, y, z, dimension, damageSource.getEntity());
        });

        LOGGER.info("Death Location został uruchomiony.");
    }

}
