package net.kyle.jukeboxplus.registry;

import net.kyle.jukeboxplus.JukeboxPlus;
import net.kyle.jukeboxplus.platform.PlatformRegistry;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;

public class ModItemGroups {
    //? if >=1.20 {
    public static final ItemGroup JUKEBOX_PLUS_GROUP = Registry.register(Registries.ITEM_GROUP,
        JukeboxPlus.id("jukebox_plus"),
        PlatformRegistry.itemGroupBuilder(JukeboxPlus.id("jukebox_plus"))
            .displayName(Text.translatable("itemgroup.jukebox_plus"))
            .icon(() -> new ItemStack(ModBlocks.JUKEBOX_PLUS))
            .entries((displayContext, entries) -> {
                entries.add(ModBlocks.JUKEBOX_PLUS);
            })
            .build());
    //?} else {
    /*public static final ItemGroup JUKEBOX_PLUS_GROUP =
        PlatformRegistry.itemGroupBuilder(JukeboxPlus.id("jukebox_plus"))
            .displayName(Text.translatable("itemgroup.jukebox_plus"))
            .icon(() -> new ItemStack(ModBlocks.JUKEBOX_PLUS))
            .entries((displayContext, entries) -> {
                entries.add(ModBlocks.JUKEBOX_PLUS);
            })
            .build();
    *///?}

    public static void registerItemGroups() {
        JukeboxPlus.LOGGER.info("Registering Item Groups for " + JukeboxPlus.MOD_ID);
    }
}
