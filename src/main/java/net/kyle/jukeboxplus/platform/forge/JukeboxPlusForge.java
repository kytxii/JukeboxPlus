//? if forge {
/*package net.kyle.jukeboxplus.platform.forge;

import net.kyle.jukeboxplus.JukeboxPlus;
import net.kyle.jukeboxplus.JukeboxPlusClient;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.RegisterEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

@Mod(JukeboxPlus.MOD_ID)
public class JukeboxPlusForge {
    // The mod event bus; platform shims add their Forge event listeners to it.
    public static IEventBus MOD_BUS;
    // Forge locks every registry except the one whose RegisterEvent is firing, so
    // PlatformRegistry.register queues entries here for their own registry's event.
    private static final List<Consumer<RegisterEvent>> PENDING = new ArrayList<>();

    public JukeboxPlusForge() {
        MOD_BUS = FMLJavaModLoadingContext.get().getModEventBus();
        // Run common (then client) init on the first RegisterEvent, blocks, so objects are
        // built while registries are unfrozen. Each event then registers its queued entries.
        MOD_BUS.addListener((RegisterEvent event) -> {
            if (event.getRegistryKey().equals(RegistryKeys.BLOCK)) {
                JukeboxPlus.init();
                if (FMLEnvironment.dist.isClient()) JukeboxPlusClient.init();
            }
            PENDING.forEach(entry -> entry.accept(event));
        });
    }

    public static <T> void register(RegistryKey<? extends Registry<T>> key, Identifier id, T value) {
        PENDING.add(event -> event.register(key, id, () -> value));
    }
}
*///?}
