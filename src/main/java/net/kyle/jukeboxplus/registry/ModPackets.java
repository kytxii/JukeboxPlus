package net.kyle.jukeboxplus.registry;

import net.kyle.jukeboxplus.block.entity.JukeboxPlusBlockEntity;
import net.kyle.jukeboxplus.platform.PlatformNetworking;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;

/**
 * Networking hub. The loader-specific wire format lives in PlatformNetworking; this
 * class owns the action ids and what each action does on the server.
 */
public class ModPackets {
    public static final int PLAY = 0, STOP = 1, NEXT = 2, PREV = 3, LOOP = 4;

    /** Server-side: register the C2S receiver(s). Called from JukeboxPlus.init. */
    public static void registerReceivers() {
        PlatformNetworking.registerServerReceiver(ModPackets::dispatch);
    }

    /** Shared: apply an action to the jukebox at pos. Runs on the server thread. */
    private static void dispatch(ServerPlayerEntity player, int action, BlockPos pos, int duration) {
        if (player.getWorld().getBlockEntity(pos) instanceof JukeboxPlusBlockEntity j) {
            switch (action) {
                case PLAY -> j.play(duration);
                case STOP -> j.stopPlayback();
                case NEXT -> j.next(duration);
                case PREV -> j.prev(duration);
                case LOOP -> j.toggleLoop();
            }
        }
    }
}
