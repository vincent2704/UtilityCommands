package org.shari.deathlocator;

import net.fabricmc.api.ModInitializer;
import org.shari.deathlocator.command.CurrentLocationCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.shari.deathlocator.command.LastDeathCommand;
import org.shari.deathlocator.events.DeathEvents;
import org.shari.deathlocator.storage.DeathStorage;

public final class DeathLocatorMod implements ModInitializer {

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
