package net.kyle.jukeboxplus.registry;

import net.kyle.jukeboxplus.JukeboxPlus;
import net.kyle.jukeboxplus.platform.PlatformRegistry;

public class ModItems {

    public static void registerModItems() {
        JukeboxPlus.LOGGER.info("Registering ModItems for " + JukeboxPlus.MOD_ID);

        PlatformRegistry.addToFunctionalGroup(ModBlocks.JUKEBOX_PLUS);
    }
}
