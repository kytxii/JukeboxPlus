package net.kyle.jukeboxplus.registry;

import net.kyle.jukeboxplus.JukeboxPlus;
import net.kyle.jukeboxplus.platform.PlatformRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public class ModItemGroups {

    public static void registerItemGroups() {
        JukeboxPlus.LOGGER.info("Registering Item Groups for " + JukeboxPlus.MOD_ID);

        PlatformRegistry.registerItemGroup(JukeboxPlus.id("jukebox_plus"), builder -> builder
            .displayName(Text.translatable("itemgroup.jukebox_plus"))
            .icon(() -> new ItemStack(ModBlocks.JUKEBOX_PLUS))
            .entries((displayContext, entries) -> {
                entries.add(ModBlocks.JUKEBOX_PLUS);
            }));
    }
}
