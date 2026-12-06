package net.kyle.jukeboxplus.platform;

import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.gui.screen.ingame.ScreenHandlerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.math.BlockPos;
//? if fabric {
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
//?}
//? if fabric && <1.20.5 {
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.network.PacketByteBuf;
//?}
//? if neoforge {
/*import net.kyle.jukeboxplus.platform.neoforge.JukeboxPlusNeoForge;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.network.PacketDistributor;
*///?}
//? if forge {
/*import net.kyle.jukeboxplus.platform.forge.JukeboxPlusForge;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
*///?}

/**
 * Loader-specific client hooks. Only call from client code.
 */
public class PlatformClient {

    /** Sends a jukebox action to the server (see PlatformNetworking for the wire format). */
    public static void sendToServer(int action, BlockPos pos, int duration) {
        //? if fabric && >=1.20.5 {
        /*ClientPlayNetworking.send(new PlatformNetworking.JukeboxActionPayload(action, pos, duration));
        *///?} else if fabric {
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeBlockPos(pos);
        buf.writeInt(duration);
        ClientPlayNetworking.send(PlatformNetworking.idFor(action), buf);
        //?} else if neoforge && >=1.20.5 {
        /*PacketDistributor.sendToServer(new PlatformNetworking.JukeboxActionPayload(action, pos, duration));
        *///?} else if neoforge {
        /*PacketDistributor.SERVER.noArg().send(new PlatformNetworking.JukeboxActionPayload(action, pos, duration));
        *///?} else if forge {
        /*PlatformNetworking.CHANNEL.sendToServer(new PlatformNetworking.JukeboxActionPayload(action, pos, duration));
        *///?}
    }

    /** Links a screen handler type to the screen that draws it. */
    public static <M extends ScreenHandler, U extends Screen & ScreenHandlerProvider<M>> void registerScreen(
            ScreenHandlerType<M> type, HandledScreens.Provider<M, U> screen) {
        //? if fabric {
        HandledScreens.register(type, screen);
        //?} else if neoforge {
        /*JukeboxPlusNeoForge.MOD_BUS.addListener((RegisterMenuScreensEvent event) -> event.register(type, screen));
        *///?} else if forge {
        /*JukeboxPlusForge.MOD_BUS.addListener((FMLClientSetupEvent event) ->
            event.enqueueWork(() -> HandledScreens.register(type, screen)));
        *///?}
    }

    public static <T extends BlockEntity> void registerBlockEntityRenderer(
            BlockEntityType<T> type, BlockEntityRendererFactory<T> renderer) {
        //? if fabric {
        BlockEntityRendererFactories.register(type, renderer);
        //?} else if neoforge {
        /*JukeboxPlusNeoForge.MOD_BUS.addListener((EntityRenderersEvent.RegisterRenderers event) ->
            event.registerBlockEntityRenderer(type, renderer));
        *///?} else if forge {
        /*JukeboxPlusForge.MOD_BUS.addListener((EntityRenderersEvent.RegisterRenderers event) ->
            event.registerBlockEntityRenderer(type, renderer));
        *///?}
    }

    /**
     * Renders the blocks with the cutout layer (transparent pixels stay see-through).
     * Forge and NeoForge read this from "render_type" in the block model JSONs instead.
     */
    public static void setCutout(Block... blocks) {
        //? if fabric {
        for (Block block : blocks) {
            BlockRenderLayerMap.INSTANCE.putBlock(block, RenderLayer.getCutout());
        }
        //?}
    }
}
