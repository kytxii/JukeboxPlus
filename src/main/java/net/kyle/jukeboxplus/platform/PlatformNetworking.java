package net.kyle.jukeboxplus.platform;

import net.kyle.jukeboxplus.JukeboxPlus;
import net.kyle.jukeboxplus.registry.ModPackets;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
//? if fabric {
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
//?}
//? if fabric && >=1.20.5 {
/*import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
*///?}
//? if neoforge {
/*import net.kyle.jukeboxplus.platform.neoforge.JukeboxPlusNeoForge;
*///?}
//? if !fabric {
/*import net.minecraft.util.math.ChunkPos;
*///?}
//? if neoforge && >=1.20.5 {
/*import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
*///?}
//? if neoforge && <1.20.5 {
/*import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.CustomPayload;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlerEvent;
*///?}
//? if forge {
/*import net.minecraft.network.PacketByteBuf;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
*///?}
//? if >=1.20.5 {
/*import net.minecraft.network.RegistryByteBuf;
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
    *///?} else if neoforge {
    /*// NeoForge 1.20.4: the same payload, written by hand.
    public record JukeboxActionPayload(int action, BlockPos pos, int duration) implements CustomPayload {
        public static final Identifier ID = JukeboxPlus.id("jukebox_action");
        public JukeboxActionPayload(PacketByteBuf buf) { this(buf.readVarInt(), buf.readBlockPos(), buf.readVarInt()); }
        @Override public void write(PacketByteBuf buf) { buf.writeVarInt(action); buf.writeBlockPos(pos); buf.writeVarInt(duration); }
        @Override public Identifier id() { return ID; }
    }
    *///?} else if forge {
    /*// Forge: the same payload, sent over a SimpleChannel.
    public record JukeboxActionPayload(int action, BlockPos pos, int duration) {
        public JukeboxActionPayload(PacketByteBuf buf) { this(buf.readVarInt(), buf.readBlockPos(), buf.readVarInt()); }
        public void write(PacketByteBuf buf) { buf.writeVarInt(action); buf.writeBlockPos(pos); buf.writeVarInt(duration); }
    }

    public static final SimpleChannel CHANNEL =
        NetworkRegistry.newSimpleChannel(JukeboxPlus.id("main"), () -> "1", "1"::equals, "1"::equals);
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
        //? if fabric && >=1.20.5 {
        /*PayloadTypeRegistry.playC2S().register(JukeboxActionPayload.ID, JukeboxActionPayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(JukeboxActionPayload.ID, (payload, context) -> {
            ServerPlayerEntity player = context.player();
            int action = payload.action();
            BlockPos pos = payload.pos();
            int duration = payload.duration();
            context.server().execute(() -> handler.handle(player, action, pos, duration));
        });
        *///?} else if fabric {
        for (int action : new int[] { ModPackets.PLAY, ModPackets.STOP, ModPackets.NEXT, ModPackets.PREV, ModPackets.LOOP }) {
            ServerPlayNetworking.registerGlobalReceiver(idFor(action), (server, player, netHandler, buf, responseSender) -> {
                BlockPos pos = buf.readBlockPos();
                int duration = buf.readInt();
                server.execute(() -> handler.handle(player, action, pos, duration));
            });
        }
        //?} else if neoforge && >=1.20.5 {
        /*JukeboxPlusNeoForge.MOD_BUS.addListener((RegisterPayloadHandlersEvent event) ->
            event.registrar("1").playToServer(JukeboxActionPayload.ID, JukeboxActionPayload.CODEC, (payload, context) ->
                context.enqueueWork(() -> handler.handle(
                    (ServerPlayerEntity) context.player(), payload.action(), payload.pos(), payload.duration()))));
        *///?} else if neoforge {
        /*JukeboxPlusNeoForge.MOD_BUS.addListener((RegisterPayloadHandlerEvent event) ->
            event.registrar(JukeboxPlus.MOD_ID).play(JukeboxActionPayload.ID, JukeboxActionPayload::new, builder ->
                builder.server((payload, context) -> context.workHandler().execute(() ->
                    context.player().ifPresent(player -> handler.handle(
                        (ServerPlayerEntity) player, payload.action(), payload.pos(), payload.duration()))))));
        *///?} else if forge {
        /*CHANNEL.registerMessage(0, JukeboxActionPayload.class, JukeboxActionPayload::write, JukeboxActionPayload::new, (payload, context) -> {
            context.get().enqueueWork(() -> handler.handle(
                context.get().getSender(), payload.action(), payload.pos(), payload.duration()));
            context.get().setPacketHandled(true);
        });
        *///?}
    }

    /** Sends packet to every player tracking the block entity's chunk. */
    public static void sendToTracking(BlockEntity blockEntity, Packet<?> packet) {
        //? if fabric {
        PlayerLookup.tracking(blockEntity).forEach(p -> p.networkHandler.sendPacket(packet));
        //?} else {
        /*if (!(blockEntity.getWorld() instanceof ServerWorld world)) return;
        ChunkPos chunkPos = new ChunkPos(blockEntity.getPos());
        //? if >=1.21 {
        /^var players = world.getChunkManager().chunkLoadingManager.getPlayersWatchingChunk(chunkPos, false);
        ^///?} else {
        var players = world.getChunkManager().threadedAnvilChunkStorage.getPlayersWatchingChunk(chunkPos, false);
        //?}
        //? if >=1.20.5 {
        /^players.forEach(p -> p.networkHandler.send(packet));
        ^///?} else {
        players.forEach(p -> p.networkHandler.sendPacket(packet));
        //?}
        *///?}
    }

    /** Sends packet to every player in world within radius of pos. */
    public static void sendToAround(ServerWorld world, BlockPos pos, double radius, Packet<?> packet) {
        //? if fabric {
        PlayerLookup.around(world, pos, radius).forEach(p -> p.networkHandler.sendPacket(packet));
        //?} else {
        /*world.getServer().getPlayerManager().sendToAround(null, pos.getX(), pos.getY(), pos.getZ(), radius, world.getRegistryKey(), packet);
        *///?}
    }
}
