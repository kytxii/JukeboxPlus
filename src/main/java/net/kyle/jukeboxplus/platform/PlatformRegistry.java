package net.kyle.jukeboxplus.platform;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.registry.Registry;
import java.util.function.Consumer;
//? if >=1.20 {
import net.minecraft.registry.Registries;
//?}
//? if fabric {
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
//?}
//? if neoforge {
/*import net.kyle.jukeboxplus.platform.neoforge.JukeboxPlusNeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
*///?}
//? if forge {
/*import net.kyle.jukeboxplus.platform.forge.JukeboxPlusForge;
*///?}
//? if forge && >=1.20 {
/*import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
*///?}
//? if forge && <1.20 {
/*import net.minecraftforge.event.CreativeModeTabEvent;
*///?}

/** Loader-specific registration helpers. */
public class PlatformRegistry {

    public interface BlockEntityFactory<T extends BlockEntity> {
        T create(BlockPos pos, BlockState state);
    }

    /** Registers value under id. Forge only accepts entries during that registry's RegisterEvent, so it queues them. */
    public static <V, T extends V> T register(Registry<V> registry, Identifier id, T value) {
        //? if forge {
        /*JukeboxPlusForge.register(registry.getKey(), id, value);
        return value;
        *///?} else {
        return Registry.register(registry, id, value);
        //?}
    }

    public static <T extends BlockEntity> BlockEntityType<T> blockEntityType(BlockEntityFactory<T> factory, Block... blocks) {
        //? if fabric {
        return FabricBlockEntityTypeBuilder.create(factory::create, blocks).build();
        //?} else if >=1.21.2 {
        /*return new BlockEntityType<>(factory::create, blocks);
        *///?} else {
        /*return BlockEntityType.Builder.create(factory::create, blocks).build(null);
        *///?}
    }

    /** Registers a creative tab under id; config sets its name, icon and entries. */
    public static void registerItemGroup(Identifier id, Consumer<ItemGroup.Builder> config) {
        //? if fabric && >=1.20 {
        ItemGroup.Builder builder = FabricItemGroup.builder();
        config.accept(builder);
        Registry.register(Registries.ITEM_GROUP, id, builder.build());
        //?} else if fabric {
        /*ItemGroup.Builder builder = FabricItemGroup.builder(id); // 1.19.4: the id registers the tab
        config.accept(builder);
        builder.build();
        *///?} else if forge && <1.20 {
        /*JukeboxPlusForge.MOD_BUS.addListener((CreativeModeTabEvent.Register event) -> event.registerCreativeModeTab(id, config));
        *///?} else {
        /*ItemGroup.Builder builder = ItemGroup.builder();
        config.accept(builder);
        register(Registries.ITEM_GROUP, id, builder.build());
        *///?}
    }

    /** Appends item to the vanilla Functional Blocks creative tab. */
    public static void addToFunctionalGroup(ItemConvertible item) {
        //? if fabric {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> entries.add(item));
        //?} else if neoforge {
        /*JukeboxPlusNeoForge.MOD_BUS.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == ItemGroups.FUNCTIONAL) event.add(item);
        });
        *///?} else if forge && >=1.20 {
        /*JukeboxPlusForge.MOD_BUS.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == ItemGroups.FUNCTIONAL) event.accept(() -> item);
        });
        *///?} else if forge {
        /*JukeboxPlusForge.MOD_BUS.addListener((CreativeModeTabEvent.BuildContents event) -> {
            if (event.getTab() == ItemGroups.FUNCTIONAL) event.accept(() -> item);
        });
        *///?}
    }
}
