//? if neoforge {
/*package net.kyle.jukeboxplus.platform.neoforge;

import net.kyle.jukeboxplus.JukeboxPlus;
import net.kyle.jukeboxplus.JukeboxPlusClient;
import net.minecraft.registry.RegistryKeys;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(JukeboxPlus.MOD_ID)
public class JukeboxPlusNeoForge {
    // The mod event bus; platform shims add their NeoForge event listeners to it.
    public static IEventBus MOD_BUS;

    public JukeboxPlusNeoForge(IEventBus modBus) {
        MOD_BUS = modBus;
        // NeoForge only accepts registrations while RegisterEvent is firing (every vanilla
        // registry is open for the whole pass), so run common init on the first one: blocks.
        // Client init goes right after, once the registry objects it hands out exist; its
        // listeners (screens, renderers) fire later in loading.
        modBus.addListener((RegisterEvent event) -> {
            if (!event.getRegistryKey().equals(RegistryKeys.BLOCK)) return;
            JukeboxPlus.init();
            if (FMLEnvironment.dist.isClient()) JukeboxPlusClient.init();
        });
    }
}
*///?}
