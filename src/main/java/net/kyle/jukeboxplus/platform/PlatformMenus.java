package net.kyle.jukeboxplus.platform;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.math.BlockPos;
//? if fabric {
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.text.Text;
//?}
//? if fabric && <1.20.5 {
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
//?}
//? if neoforge {
/*import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
*///?}
//? if forge {
/*import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.network.NetworkHooks;
*///?}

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
        //? if fabric && >=1.20.5 {
        /*return new ExtendedScreenHandlerType<>(factory::create, BlockPos.PACKET_CODEC);
        *///?} else if fabric {
        return new ExtendedScreenHandlerType<>((syncId, inv, buf) -> factory.create(syncId, inv, buf.readBlockPos()));
        //?} else if neoforge {
        /*return IMenuTypeExtension.create((syncId, inv, buf) -> factory.create(syncId, inv, buf.readBlockPos()));
        *///?} else if forge {
        /*return IForgeMenuType.create((syncId, inv, buf) -> factory.create(syncId, inv, buf.readBlockPos()));
        *///?}
    }

    /** Opens menu for player, sending pos along to the client. Call on the server. */
    public static void open(PlayerEntity player, NamedScreenHandlerFactory menu, BlockPos pos) {
        //? if fabric && >=1.20.5 {
        /*player.openHandledScreen(new ExtendedScreenHandlerFactory<BlockPos>() {
            @Override public BlockPos getScreenOpeningData(net.minecraft.server.network.ServerPlayerEntity p) { return pos; }
            @Override public Text getDisplayName() { return menu.getDisplayName(); }
            @Override public ScreenHandler createMenu(int syncId, PlayerInventory inv, PlayerEntity p) {
                return menu.createMenu(syncId, inv, p);
            }
        });
        *///?} else if fabric {
        player.openHandledScreen(new ExtendedScreenHandlerFactory() {
            @Override public void writeScreenOpeningData(ServerPlayerEntity p, PacketByteBuf buf) { buf.writeBlockPos(pos); }
            @Override public Text getDisplayName() { return menu.getDisplayName(); }
            @Override public ScreenHandler createMenu(int syncId, PlayerInventory inv, PlayerEntity p) {
                return menu.createMenu(syncId, inv, p);
            }
        });
        //?} else if neoforge {
        /*player.openMenu(menu, pos);
        *///?} else if forge {
        /*NetworkHooks.openScreen((ServerPlayerEntity) player, menu, pos);
        *///?}
    }
}
