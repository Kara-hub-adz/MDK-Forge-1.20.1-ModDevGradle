package com.contoh.pedangpetir;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class TitanHampa extends Monster {
    private final ServerBossEvent bar = new ServerBossEvent(
            Component.literal("Titan Hampa"), BossEvent.BossBarColor.PURPLE,
            BossEvent.BossBarOverlay.PROGRESS);

    public TitanHampa(EntityType<? extends TitanHampa> type, Level level) {
        super(type, level);
        setPersistenceRequired();
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, true));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 32.0F));
        targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        bar.setProgress(getHealth() / getMaxHealth());
        LivingEntity korban = getTarget();
        // Aura gelap dan raungan saat ada mangsa di dekatnya
        if (korban != null && tickCount % 80 == 0 && distanceToSqr(korban) < 400) {
            korban.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0));
            playSound(SoundEvents.ENDER_DRAGON_GROWL, 3.0F, 0.5F);
        }
        LivingEntity target = getTarget();
        if (target != null && tickCount % 100 == 0 && distanceToSqr(target) > 64) {
            portal();
            if (randomTeleport(target.getX() + 4, target.getY(), target.getZ() + 4, false)) {
                playSound(SoundEvents.ENDERMAN_TELEPORT, 3.0F, 0.5F);
                portal();
            }
        }
    }

    private void portal() {
        ((ServerLevel) level()).sendParticles(ParticleTypes.PORTAL,
                getX(), getY() + 3, getZ(), 200, 1.5, 3, 1.5, 0.5);
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bar.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bar.removePlayer(player);
    }
}
