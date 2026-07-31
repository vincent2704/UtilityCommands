package org.shari.utilitycommands.util;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import org.shari.utilitycommands.storage.DeathLocationData;

import java.time.format.DateTimeFormatter;

public final class ChatUtil {

    public static Component createLastDeathMessage(
            DeathLocationData death) {
        return Component.empty()
                .append(Component.literal("Ostatnia śmierć: ").withStyle(ChatFormatting.GOLD))
                .append(createCoordinates(death))
                .append(Component.literal(" [" + formatDimension(death.dimension()) + "]").withStyle(ChatFormatting.DARK_AQUA))
                .append(Component.literal("Godzina: " + formatHour(death.timestamp()) ));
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

    private static String formatHour(long timestamp) {
        java.time.Instant instant = java.time.Instant.ofEpochMilli(timestamp);
        java.time.ZonedDateTime dateTime = instant.atZone(java.time.ZoneId.systemDefault());

        return dateTime.format(DateTimeFormatter.ISO_DATE_TIME);
    }

}