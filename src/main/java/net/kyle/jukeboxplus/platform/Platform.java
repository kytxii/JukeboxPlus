package net.kyle.jukeboxplus.platform;

import net.fabricmc.loader.api.FabricLoader;

/** Loader queries. */
public class Platform {

    public static boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}
