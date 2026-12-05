package net.kyle.jukeboxplus.platform;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
//? if <1.20.5 {
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
//?}

/**
 * Menus that carry a BlockPos from server to client when they open, so the client
 * screen knows which jukebox it is controlling.
 */
public class PlatformMenus {

    /** Builds the client-side screen handler from the BlockPos sent on open. */
    public interface PosMenuFactory<T extends ScreenHandler> {
        T create(int syncId, PlayerInventory playerInventory, BlockPos pos);
    }

    public static <T extends ScreenHandler> ScreenHandlerType<T> createType(PosMenuFactory<T> factory) {
        //? if >=1.20.5 {
        /*return new ExtendedScreenHandlerType<>(factory::create, BlockPos.PACKET_CODEC);
        *///?} else {
        return new ExtendedScreenHandlerType<>((syncId, inv, buf) -> factory.create(syncId, inv, buf.readBlockPos()));
        //?}
    }

    /** Opens menu for player, sending pos along to the client. Call on the server. */
    public static void open(PlayerEntity player, NamedScreenHandlerFactory menu, BlockPos pos) {
        //? if >=1.20.5 {
        /*player.openHandledScreen(new ExtendedScreenHandlerFactory<BlockPos>() {
            @Override public BlockPos getScreenOpeningData(net.minecraft.server.network.ServerPlayerEntity p) { return pos; }
        *///?} else {
        player.openHandledScreen(new ExtendedScreenHandlerFactory() {
            @Override public void writeScreenOpeningData(ServerPlayerEntity p, PacketByteBuf buf) { buf.writeBlockPos(pos); }
        //?}
            @Override public Text getDisplayName() { return menu.getDisplayName(); }
            @Override public ScreenHandler createMenu(int syncId, PlayerInventory inv, PlayerEntity p) {
                return menu.createMenu(syncId, inv, p);
            }
        });
    }
}
