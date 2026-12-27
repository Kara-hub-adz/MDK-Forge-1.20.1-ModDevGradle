package com.contoh.pedangpetir;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class KristalCahayaItem extends Item {
    public KristalCahayaItem() {
        super(new Item.Properties().stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel server) {
            if (player.isShiftKeyDown()) {
                int durasi = 20 * 60;
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, durasi, 2));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, durasi, 2));
                player.addEffect(new MobEffectInstance(MobEffects.JUMP, durasi, 4));
                player.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, durasi, 0));
                server.sendParticles(ParticleTypes.END_ROD,
                        player.getX(), player.getY() + 1, player.getZ(), 150, 0.5, 1.2, 0.5, 0.1);
                server.playSound(null, player.blockPosition(), SoundEvents.BEACON_ACTIVATE,
                        SoundSource.PLAYERS, 1.0F, 1.0F);
            } else {
                tembak(server, player);
            }
        }
        player.getCooldowns().addCooldown(this, 100); // 5 detik
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    private void tembak(ServerLevel level, Player player) {
        Vec3 mata = player.getEyePosition();
        Vec3 arah = player.getLookAngle();
        double jarak = player.pick(32.0D, 0.0F, false).getLocation().distanceTo(mata);
        Set<LivingEntity> kena = new HashSet<>();
        for (double d = 1.0D; d <= jarak; d += 0.5D) {
            Vec3 p = mata.add(arah.scale(d));
            level.sendParticles(ParticleTypes.END_ROD, p.x, p.y - 0.2, p.z, 2, 0.05, 0.05, 0.05, 0.0);
            kena.addAll(level.getEntitiesOfClass(LivingEntity.class,
                    new AABB(p, p).inflate(0.6), e -> e != player));
        }
        for (LivingEntity e : kena) {
            e.hurt(level.damageSources().indirectMagic(player, player), 14.0F);
        }
        level.playSound(null, player.blockPosition(), SoundEvents.BEACON_POWER_SELECT,
                SoundSource.PLAYERS, 1.0F, 1.8F);
    }
}
