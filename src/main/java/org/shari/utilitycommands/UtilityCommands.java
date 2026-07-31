package org.shari.utilitycommands;

import net.fabricmc.api.ModInitializer;
import org.shari.utilitycommands.command.CurrentLocationCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.shari.utilitycommands.command.LastDeathCommand;
import org.shari.utilitycommands.events.DeathEvents;
import org.shari.utilitycommands.storage.DeathStorage;

public final class UtilityCommands implements ModInitializer {

    public static final String MOD_ID = "deathlocator";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        DeathStorage.load();
        DeathEvents.register();
        CurrentLocationCommand.register();
        LastDeathCommand.register();

        LOGGER.info("Death Locator został uruchomiony.");
    }
}
