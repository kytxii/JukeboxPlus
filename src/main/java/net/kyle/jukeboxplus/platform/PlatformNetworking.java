package net.kyle.jukeboxplus.platform;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.kyle.jukeboxplus.JukeboxPlus;
import net.kyle.jukeboxplus.registry.ModPackets;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
//? if >=1.20.5 {
/*import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
*///?} else {
import net.minecraft.util.Identifier;
//?}

/**
 * Loader-specific networking (server side; the client send lives in PlatformClient).
 *
 * Wire format is uniform across actions: an action id + a BlockPos + an int duration.
 * STOP and LOOP ignore the duration, but sending it keeps one packet shape everywhere.
 */
public class PlatformNetworking {

    /** Applies a jukebox action. Called on the server thread. */
    public interface ActionHandler {
        void handle(ServerPlayerEntity player, int action, BlockPos pos, int duration);
    }

    //? if >=1.20.5 {
    /*// 1.20.5+: a typed payload record carrying (action, pos, duration).
    public record JukeboxActionPayload(int action, BlockPos pos, int duration) implements CustomPayload {
        public static final CustomPayload.Id<JukeboxActionPayload> ID =
            new CustomPayload.Id<>(JukeboxPlus.id("jukebox_action"));
        public static final PacketCodec<RegistryByteBuf, JukeboxActionPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.VAR_INT, JukeboxActionPayload::action,
            BlockPos.PACKET_CODEC, JukeboxActionPayload::pos,
            PacketCodecs.VAR_INT, JukeboxActionPayload::duration,
            JukeboxActionPayload::new);
        @Override public CustomPayload.Id<JukeboxActionPayload> getId() { return ID; }
    }
    *///?} else {
    // Pre-1.20.5: one Identifier per action.
    public static final Identifier PLAY_ID = JukeboxPlus.id("play");
    public static final Identifier STOP_ID = JukeboxPlus.id("stop");
    public static final Identifier NEXT_ID = JukeboxPlus.id("next");
    public static final Identifier PREV_ID = JukeboxPlus.id("prev");
    public static final Identifier LOOP_ID = JukeboxPlus.id("loop_toggle");

    public static Identifier idFor(int action) {
        return switch (action) {
            case ModPackets.PLAY -> PLAY_ID;
            case ModPackets.STOP -> STOP_ID;
            case ModPackets.NEXT -> NEXT_ID;
            case ModPackets.PREV -> PREV_ID;
            default              -> LOOP_ID;
        };
    }
    //?}

    /** Registers the C2S receiver(s); every action is handed to handler on the server thread. */
    public static void registerServerReceiver(ActionHandler handler) {
        //? if >=1.20.5 {
        /*PayloadTypeRegistry.playC2S().register(JukeboxActionPayload.ID, JukeboxActionPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(JukeboxActionPayload.ID, (payload, context) -> {
            ServerPlayerEntity player = context.player();
            int action = payload.action();
            BlockPos pos = payload.pos();
            int duration = payload.duration();
            context.server().execute(() -> handler.handle(player, action, pos, duration));
        });
        *///?} else {
        for (int action : new int[] { ModPackets.PLAY, ModPackets.STOP, ModPackets.NEXT, ModPackets.PREV, ModPackets.LOOP }) {
            ServerPlayNetworking.registerGlobalReceiver(idFor(action), (server, player, netHandler, buf, responseSender) -> {
                BlockPos pos = buf.readBlockPos();
                int duration = buf.readInt();
                server.execute(() -> handler.handle(player, action, pos, duration));
            });
        }
        //?}
    }

    /** Sends packet to every player tracking the block entity's chunk. */
    public static void sendToTracking(BlockEntity blockEntity, Packet<?> packet) {
        PlayerLookup.tracking(blockEntity).forEach(p -> p.networkHandler.sendPacket(packet));
    }

    /** Sends packet to every player in world within radius of pos. */
    public static void sendToAround(ServerWorld world, BlockPos pos, double radius, Packet<?> packet) {
        PlayerLookup.around(world, pos, radius).forEach(p -> p.networkHandler.sendPacket(packet));
    }
}
