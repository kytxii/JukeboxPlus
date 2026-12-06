package net.kyle.jukeboxplus.registry;

import net.kyle.jukeboxplus.screen.JukeboxPlusScreenHandler;
import net.minecraft.registry.Registries;
import net.kyle.jukeboxplus.platform.PlatformRegistry;
import net.minecraft.screen.ScreenHandlerType;
import net.kyle.jukeboxplus.JukeboxPlus;
import net.kyle.jukeboxplus.platform.PlatformMenus;


  public class ModScreenHandlers {
      public static ScreenHandlerType<JukeboxPlusScreenHandler> JUKEBOX_PLUS;

      public static void register() {
          JUKEBOX_PLUS = PlatformRegistry.register(
              Registries.SCREEN_HANDLER,
              JukeboxPlus.id("jukebox_plus"),
              PlatformMenus.createType(JukeboxPlusScreenHandler::new)
          );
      }
  }