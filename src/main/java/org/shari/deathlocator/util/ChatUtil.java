package org.shari.deathlocator.util;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import org.shari.deathlocator.storage.DeathLocationData;

public final class ChatUtil {

    private ChatUtil() {}

    public static Component createDeathMessage(DeathLocationData death) {
        return Component.empty()
                .append(Component.literal("Umarłeś! ").withStyle(ChatFormatting.RED))
                .append(Component.literal("Miejsce śmierci: ").withStyle(ChatFormatting.GRAY))
                .append(createCoordinates(death))
                .append(Component.literal(" [" + formatDimension(death.dimension()) + "]").withStyle(ChatFormatting.DARK_GRAY));
    }

    public static Component createLastDeathMessage(
            DeathLocationData death) {
        return Component.empty()
                .append(Component.literal("Ostatnia śmierć: ")
                        .withStyle(ChatFormatting.GOLD))
                .append(createCoordinates(death))
                .append(Component.literal(
                                " [" + formatDimension(death.dimension()) + "]")
                        .withStyle(ChatFormatting.GRAY));
    }

    public static Component createNoDeathMessage() {
        return Component.literal("Nie zapisano jeszcze żadnego miejsca śmierci.")
                .withStyle(ChatFormatting.YELLOW);
    }

    private static Component createCoordinates(DeathLocationData death) {
        return Component.literal("X: " + death.x()
                        + ", Y: " + death.y()
                        + ", Z: " + death.z())
                .withStyle(ChatFormatting.AQUA);
    }

    private static String formatDimension(String dimension) {
        return switch (dimension) {
            case "minecraft:overworld" -> "Overworld";
            case "minecraft:the_nether" -> "Nether";
            case "minecraft:the_end" -> "End";
            default -> dimension;
        };
    }
}