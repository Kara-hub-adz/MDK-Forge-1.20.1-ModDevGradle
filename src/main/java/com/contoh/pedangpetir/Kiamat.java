package com.contoh.pedangpetir;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.TickEvent;

public class Kiamat {
    public static final ResourceKey<Level> HAMPA = ResourceKey.create(
            Registries.DIMENSION, new ResourceLocation(PedangPetirMod.ID, "hampa"));

    public static void tick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END
                || !(event.player instanceof ServerPlayer p)) return;
        int t = p.getPersistentData().getInt("kiamat");
        if (t == 0) return;
        p.getPersistentData().putInt("kiamat", t + 1);
        ServerLevel level = p.serverLevel();

        if (t == 1) {
            judul(p, "Langit mulai retak...");
            p.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 140, 0));
        }
        // Gelombang ledakan makin lama makin ramai (hanya visual, blok tidak rusak)
        if (t % 5 == 0) {
            for (int i = 0; i < t / 10 + 2; i++) {
                double x = p.getX() + (p.getRandom().nextDouble() - 0.5) * 40;
                double y = p.getY() + (p.getRandom().nextDouble() - 0.5) * 16;
                double z = p.getZ() + (p.getRandom().nextDouble() - 0.5) * 40;
                level.sendParticles(p, ParticleTypes.EXPLOSION_EMITTER, true, x, y, z, 1, 0, 0, 0, 0);
            }
            level.playSound(null, p.blockPosition(), SoundEvents.GENERIC_EXPLODE,
                    SoundSource.MASTER, 1.0F, 0.5F + p.getRandom().nextFloat() * 0.5F);
        }
        if (t == 60) judul(p, "DUNIA HANCUR!");
        if (t == 110) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0));
        if (t >= 140) {
            p.getPersistentData().putInt("kiamat", 0);
            keHampa(p);
        }
    }

    private static void keHampa(ServerPlayer p) {
        ServerLevel hampa = p.server.getLevel(HAMPA);
        if (hampa == null) return;
        CompoundTag data = p.getPersistentData();
        data.putString("asalDim", p.level().dimension().location().toString());
        data.putLong("asalPos", p.blockPosition().asLong());
        for (int x = -10; x <= 10; x++) {
            for (int z = -10; z <= 10; z++) {
                hampa.setBlockAndUpdate(new BlockPos(x, 63, z), Blocks.CRYING_OBSIDIAN.defaultBlockState());
            }
        }
        p.removeEffect(MobEffects.LEVITATION);
        p.teleportTo(hampa, 0.5, 64, 0.5, 0, 0);
        judul(p, "Ruang Hampa");
    }

    // Klik kanan di Ruang Hampa untuk kembali
    public static void pulang(Player player) {
        ServerPlayer p = (ServerPlayer) player;
        CompoundTag data = p.getPersistentData();
        ServerLevel asal = data.contains("asalDim")
                ? p.server.getLevel(ResourceKey.create(Registries.DIMENSION,
                        new ResourceLocation(data.getString("asalDim"))))
                : null;
        BlockPos pos = BlockPos.of(data.getLong("asalPos"));
        if (asal == null) {
            asal = p.server.overworld();
            pos = asal.getSharedSpawnPos();
        }
        p.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 200, 0));
        p.teleportTo(asal, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0, 0);
        judul(p, "Dunia dipulihkan");
    }

    private static void judul(ServerPlayer p, String teks) {
        p.connection.send(new ClientboundSetTitleTextPacket(Component.literal(teks)));
    }
}
