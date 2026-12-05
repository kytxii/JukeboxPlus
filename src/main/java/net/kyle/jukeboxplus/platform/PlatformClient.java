package net.kyle.jukeboxplus.platform;

import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.block.Block;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.math.BlockPos;
//? if <1.20.5 {
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.network.PacketByteBuf;
//?}

/** Loader-specific client hooks. Only call from client code. */
public class PlatformClient {

    /** Sends a jukebox action to the server (see PlatformNetworking for the wire format). */
    public static void sendToServer(int action, BlockPos pos, int duration) {
        //? if >=1.20.5 {
        /*ClientPlayNetworking.send(new PlatformNetworking.JukeboxActionPayload(action, pos, duration));
        *///?} else {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeBlockPos(pos);
        buf.writeInt(duration);
        ClientPlayNetworking.send(PlatformNetworking.idFor(action), buf);
        //?}
    }

    /** Renders the blocks with the cutout layer (transparent pixels stay see-through). */
    public static void setCutout(Block... blocks) {
        for (Block block : blocks) {
            BlockRenderLayerMap.INSTANCE.putBlock(block, RenderLayer.getCutout());
        }
    }
}
