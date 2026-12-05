package net.kyle.jukeboxplus.platform;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

/** Loader-specific registration helpers. */
public class PlatformRegistry {

    public interface BlockEntityFactory<T extends BlockEntity> {
        T create(BlockPos pos, BlockState state);
    }

    public static <T extends BlockEntity> BlockEntityType<T> blockEntityType(BlockEntityFactory<T> factory, Block... blocks) {
        return FabricBlockEntityTypeBuilder.create(factory::create, blocks).build();
    }

    /** A creative tab builder. On 1.19.4 the id registers the tab; on 1.20+ the caller registers it. */
    public static ItemGroup.Builder itemGroupBuilder(Identifier id) {
        //? if >=1.20 {
        return FabricItemGroup.builder();
        //?} else {
        /*return FabricItemGroup.builder(id);
        *///?}
    }

    /** Appends item to the vanilla Functional Blocks creative tab. */
    public static void addToFunctionalGroup(ItemConvertible item) {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> entries.add(item));
    }
}
