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
//? if fabric {
/*import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
*///?}
//? if neoforge {
import net.kyle.jukeboxplus.platform.neoforge.JukeboxPlusNeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
//?}

/** Loader-specific registration helpers. */
public class PlatformRegistry {

    public interface BlockEntityFactory<T extends BlockEntity> {
        T create(BlockPos pos, BlockState state);
    }

    public static <T extends BlockEntity> BlockEntityType<T> blockEntityType(BlockEntityFactory<T> factory, Block... blocks) {
        //? if fabric {
        /*return FabricBlockEntityTypeBuilder.create(factory::create, blocks).build();
        *///?} else if neoforge && >=1.21.2 {
        /*return new BlockEntityType<>(factory::create, blocks);
        *///?} else if neoforge {
        return BlockEntityType.Builder.create(factory::create, blocks).build(null);
        //?}
    }

    /** A creative tab builder. On 1.19.4 the id registers the tab; on 1.20+ the caller registers it. */
    public static ItemGroup.Builder itemGroupBuilder(Identifier id) {
        //? if fabric && >=1.20 {
        /*return FabricItemGroup.builder();
        *///?} else if fabric {
        /*return FabricItemGroup.builder(id);
        *///?} else if neoforge {
        return ItemGroup.builder();
        //?}
    }

    /** Appends item to the vanilla Functional Blocks creative tab. */
    public static void addToFunctionalGroup(ItemConvertible item) {
        //? if fabric {
        /*ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> entries.add(item));
        *///?} else if neoforge {
        JukeboxPlusNeoForge.MOD_BUS.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == ItemGroups.FUNCTIONAL) event.add(item);
        });
        //?}
    }
}
