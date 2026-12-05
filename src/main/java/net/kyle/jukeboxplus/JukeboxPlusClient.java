package net.kyle.jukeboxplus;

  import net.kyle.jukeboxplus.registry.ModBlockEntities;
  import net.kyle.jukeboxplus.screen.JukeboxPlusScreen;
  import net.kyle.jukeboxplus.registry.ModScreenHandlers;
  import net.kyle.jukeboxplus.platform.PlatformClient;
  import net.kyle.jukeboxplus.registry.ModBlocks;
  import net.kyle.jukeboxplus.renderer.JukeboxPlusBlockEntityRenderer;

/** Common client setup, called by each loader's client entrypoint. */
public class JukeboxPlusClient {
      public static void init() {
          PlatformClient.registerScreen(ModScreenHandlers.JUKEBOX_PLUS, JukeboxPlusScreen::new);
          PlatformClient.registerBlockEntityRenderer(ModBlockEntities.JUKEBOX_PLUS_BLOCK_ENTITY, JukeboxPlusBlockEntityRenderer::new);
          PlatformClient.setCutout(ModBlocks.JUKEBOX_PLUS, ModBlocks.JUKEBOX_PLUS_TOP);
      }
  }