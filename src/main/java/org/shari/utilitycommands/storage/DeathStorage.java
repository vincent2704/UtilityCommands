package org.shari.utilitycommands.storage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.loader.api.FabricLoader;
import org.shari.utilitycommands.UtilityCommands;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public final class DeathStorage {

    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    private static final Type STORAGE_TYPE =
            new TypeToken<Map<String, DeathLocationData>>() {}
                    .getType();

    private static final Path STORAGE_DIRECTORY =
            FabricLoader.getInstance()
                    .getConfigDir()
                    .resolve(UtilityCommands.MOD_ID);

    private static final Path STORAGE_FILE =
            STORAGE_DIRECTORY.resolve("deaths.json");

    private static Map<String, DeathLocationData> deaths =
            new HashMap<>();

    public static void saveDeath(UUID playerUuid, DeathLocationData deathLocation) {
        deaths.put(playerUuid.toString(), deathLocation);
        save();
    }

    public static Optional<DeathLocationData> getLastDeath(UUID playerUuid) {
        return Optional.ofNullable(
                deaths.get(playerUuid.toString()));
    }

    public static void load() {
        try {
            Files.createDirectories(STORAGE_DIRECTORY);

            if (!Files.exists(STORAGE_FILE)) {
                UtilityCommands.LOGGER.info("Brak pliku deaths.json — zostanie utworzony przy pierwszej śmierci.");
                return;
            }

            try (Reader reader = Files.newBufferedReader(STORAGE_FILE)) {
                Map<String, DeathLocationData> loadedDeaths =
                        GSON.fromJson(reader, STORAGE_TYPE);

                if (loadedDeaths != null) {
                    deaths = new HashMap<>(loadedDeaths);
                }
            }

            UtilityCommands.LOGGER.info("Wczytano {} zapisanych miejsc śmierci.", deaths.size());
        } catch (IOException exception) {
            UtilityCommands.LOGGER.error("Nie udało się wczytać miejsc śmierci.", exception);
        }
    }

    private static void save() {
        try {
            Files.createDirectories(STORAGE_DIRECTORY);

            try (Writer writer = Files.newBufferedWriter(STORAGE_FILE)) {
                GSON.toJson(deaths, STORAGE_TYPE, writer);
            }
        } catch (IOException exception) {
            UtilityCommands.LOGGER.error("Nie udało się zapisać miejsc śmierci.", exception);
        }
    }
}
