package net.kyle.jukeboxplus;

  import net.kyle.jukeboxplus.registry.ModBlockEntities;
  import net.kyle.jukeboxplus.screen.JukeboxPlusScreen;
  import net.kyle.jukeboxplus.registry.ModScreenHandlers;
  import net.minecraft.client.gui.screen.ingame.HandledScreens;
  import net.kyle.jukeboxplus.platform.PlatformClient;
  import net.kyle.jukeboxplus.registry.ModBlocks;
  import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
  import net.kyle.jukeboxplus.renderer.JukeboxPlusBlockEntityRenderer;

/** Common client setup, called by each loader's client entrypoint. */
public class JukeboxPlusClient {
      public static void init() {
          HandledScreens.register(ModScreenHandlers.JUKEBOX_PLUS, JukeboxPlusScreen::new);
          BlockEntityRendererFactories.register(ModBlockEntities.JUKEBOX_PLUS_BLOCK_ENTITY, JukeboxPlusBlockEntityRenderer::new);
          PlatformClient.setCutout(ModBlocks.JUKEBOX_PLUS, ModBlocks.JUKEBOX_PLUS_TOP);
      }
  }