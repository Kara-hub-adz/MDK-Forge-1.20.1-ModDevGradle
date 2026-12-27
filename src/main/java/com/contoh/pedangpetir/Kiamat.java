package com.contoh.pedangpetir;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.world.phys.AABB;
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

        double cx = p.getX(), cy = p.getY(), cz = p.getZ();
        var r = p.getRandom();

        // Babak 1: langit retak
        if (t == 1) {
            judul(p, "Langit mulai retak...");
            p.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 300, 0));
            suara(level, p, SoundEvents.WITHER_SPAWN, 0.6F);
        }
        if (t < 120 && t % 4 == 0) {
            double x = cx + r.nextInt(30) - 15, y = cy + 14, z = cz + r.nextInt(30) - 15;
            for (int i = 0; i < 24; i++) {
                x += r.nextDouble() - 0.5;
                z += r.nextDouble() - 0.5;
                y -= 0.3;
                titik(level, p, ParticleTypes.DRAGON_BREATH, x, y, z);
            }
        }

        // Cincin gelombang kejut yang melebar
        if (t > 40 && t < 240) {
            double radius = (t % 30) * 1.2 + 2;
            for (int i = 0; i < 60; i++) {
                double s = Math.PI * 2 * i / 60;
                titik(level, p, ParticleTypes.SOUL_FIRE_FLAME,
                        cx + Math.cos(s) * radius, cy, cz + Math.sin(s) * radius);
            }
            if (t % 30 == 0) suara(level, p, SoundEvents.GENERIC_EXPLODE, 0.5F);
        }

        // Babak 2: petir, ledakan, dan serpihan tanah (tanpa merusak blok)
        if (t == 80) {
            judul(p, "Bumi terbelah!");
            p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
            suara(level, p, SoundEvents.ENDER_DRAGON_GROWL, 0.7F);
        }
        if (t > 80 && t < 240 && t % 8 == 0) {
            LightningBolt petir = EntityType.LIGHTNING_BOLT.create(level);
            if (petir != null) {
                petir.moveTo(cx + r.nextInt(30) - 15, cy - 6, cz + r.nextInt(30) - 15);
                petir.setVisualOnly(true);
                level.addFreshEntity(petir);
            }
            for (int i = 0; i < 6; i++) {
                double x = cx + r.nextInt(32) - 16, z = cz + r.nextInt(32) - 16;
                titik(level, p, ParticleTypes.EXPLOSION_EMITTER, x, cy + r.nextInt(10) - 6, z);
                level.sendParticles(p, new BlockParticleOption(ParticleTypes.BLOCK,
                        Blocks.DIRT.defaultBlockState()), true, x, cy, z, 40, 1, 2, 1, 0.3);
            }
        }

        // Babak 3: pusaran lubang hitam menelan segalanya
        if (t == 160) {
            judul(p, "DUNIA HANCUR!");
            suara(level, p, SoundEvents.END_PORTAL_SPAWN, 0.6F);
        }
        if (t > 160) {
            double radius = Math.max(1.0, 14 - (t - 160) * 0.09);
            for (int i = 0; i < 80; i++) {
                double s = i * 0.4 + t * 0.3;
                double jari = radius * i / 80;
                titik(level, p, ParticleTypes.REVERSE_PORTAL,
                        cx + Math.cos(s) * jari, cy + 1 + i * 0.05, cz + Math.sin(s) * jari);
            }
        }
        if (t == 260) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0));
        if (t == 285) titik(level, p, ParticleTypes.FLASH, cx, cy + 1, cz);
        if (t >= 300) {
            p.getPersistentData().putInt("kiamat", 0);
            p.removeEffect(MobEffects.CONFUSION);
            keHampa(p);
        }
    }

    private static <T extends ParticleOptions> void titik(ServerLevel level, ServerPlayer p,
            T jenis, double x, double y, double z) {
        level.sendParticles(p, jenis, true, x, y, z, 1, 0, 0, 0, 0);
    }

    private static void suara(ServerLevel level, ServerPlayer p, SoundEvent bunyi, float nada) {
        level.playSound(null, p.blockPosition(), bunyi, SoundSource.MASTER, 1.0F, nada);
    }

    private static void keHampa(ServerPlayer p) {
        ServerLevel hampa = p.server.getLevel(HAMPA);
        if (hampa == null) return;
        CompoundTag data = p.getPersistentData();
        data.putString("asalDim", p.level().dimension().location().toString());
        data.putLong("asalPos", p.blockPosition().asLong());
        // Lantai barrier 129 x 129, cukup dibuat sekali
        if (!hampa.getBlockState(new BlockPos(64, 63, 64)).is(Blocks.BARRIER)) {
            for (int x = -64; x <= 64; x++) {
                for (int z = -64; z <= 64; z++) {
                    hampa.setBlock(new BlockPos(x, 63, z), Blocks.BARRIER.defaultBlockState(), 2);
                }
            }
        }
        p.removeEffect(MobEffects.LEVITATION);
        // Munculkan 4 penjaga kalau belum ada
        if (hampa.getEntitiesOfClass(PenjagaHampa.class,
                new AABB(new BlockPos(0, 64, 0)).inflate(32)).isEmpty()) {
            for (int[] s : new int[][] {{8, 8}, {-8, 8}, {8, -8}, {-8, -8}}) {
                PenjagaHampa m = PedangPetirMod.PENJAGA.get().create(hampa);
                if (m != null) {
                    m.moveTo(s[0] + 0.5, 64, s[1] + 0.5, 0, 0);
                    m.setPersistenceRequired();
                    hampa.addFreshEntity(m);
                }
            }
        }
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
