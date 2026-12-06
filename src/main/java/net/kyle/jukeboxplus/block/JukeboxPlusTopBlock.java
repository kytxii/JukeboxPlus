package net.kyle.jukeboxplus.block;

import net.kyle.jukeboxplus.platform.PlatformMenus;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.kyle.jukeboxplus.block.entity.JukeboxPlusBlockEntity;
import net.kyle.jukeboxplus.registry.ModBlocks;
import net.kyle.jukeboxplus.util.DiscCompat;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.BlockView;
import net.minecraft.item.ItemStack;
//? if >=1.20.2 {
/*import net.minecraft.world.WorldView;
*///?}

public class JukeboxPlusTopBlock extends Block {
    private static final VoxelShape SHAPE = Block.createCuboidShape(0, 0, 0, 16, 15, 16);

    public JukeboxPlusTopBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState()
            .with(Properties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.UPPER)
            .with(Properties.HORIZONTAL_FACING, Direction.NORTH));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(Properties.DOUBLE_BLOCK_HALF, Properties.HORIZONTAL_FACING);
    }

    @Override
    //? if >=1.20.3 {
    /*public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
    *///?} else {
    public void onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
    //?}
        if (!world.isClient()) {
            BlockPos bottomPos = pos.down();
            BlockState bottomState = world.getBlockState(bottomPos);
            if (bottomState.isOf(ModBlocks.JUKEBOX_PLUS)) {
                DiscCompat.stop(world, bottomPos);
                BlockEntity be = world.getBlockEntity(bottomPos);
                if (be instanceof JukeboxPlusBlockEntity jukeboxEntity) {
                    ItemScatterer.spawn(world, bottomPos, jukeboxEntity);
                    jukeboxEntity.clear();
                }
                if (!player.isCreative()) {
                    Block.dropStacks(bottomState, world, bottomPos, null, player, player.getMainHandStack());
                }
                world.setBlockState(bottomPos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL | Block.SKIP_DROPS);
            }
        }
        //? if >=1.20.3 {
        /*return super.onBreak(world, pos, state, player);
        *///?} else {
        super.onBreak(world, pos, state, player);
        //?}
    }

    @Override
    //? if >=1.20.5 {
    /*public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
    *///?} else {
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand,
    BlockHitResult hit) {
    //?}
        BlockPos bottomPos = pos.down();
        BlockState bottomState = world.getBlockState(bottomPos);
        if (!bottomState.isOf(ModBlocks.JUKEBOX_PLUS)) {
            return ActionResult.PASS;
        }
        if (!world.isClient()) {
            BlockEntity blockEntity = world.getBlockEntity(bottomPos);
            if (blockEntity instanceof JukeboxPlusBlockEntity jukeboxEntity) {
                PlatformMenus.open(player, jukeboxEntity, jukeboxEntity.getPos());
            }
        }
        return ActionResult.SUCCESS;
    }

    // The top half has no item, so pick-block (and hover tooltips) use the Jukebox+ item.
    @Override
    //? if >=1.21.2 {
    /*protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
    *///?} else if >=1.20.2 {
    /*public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state) {
    *///?} else {
    public ItemStack getPickStack(BlockView world, BlockPos pos, BlockState state) {
    //?}
        return new ItemStack(ModBlocks.JUKEBOX_PLUS);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }
}
