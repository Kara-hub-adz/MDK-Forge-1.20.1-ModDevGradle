package com.contoh.pedangpetir;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SabukGunturItem extends Item {
    public SabukGunturItem() {
        super(new Item.Properties().stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel server) {
            int durasi = 20 * 60; // 60 detik
            player.getPersistentData().putLong("gunturSampai", level.getGameTime() + durasi);
            pakai(player, EquipmentSlot.HEAD, PedangPetirMod.HELM.get());
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, durasi, 1));
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, durasi, 1));
            player.addEffect(new MobEffectInstance(MobEffects.JUMP, durasi, 2));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, durasi, 1));
            player.addEffect(new MobEffectInstance(MobEffects.GLOWING, durasi, 0));
            server.sendParticles(ParticleTypes.DRAGON_BREATH,
                    player.getX(), player.getY() + 1, player.getZ(), 120, 0.6, 1.0, 0.6, 0.2);
            server.playSound(null, player.blockPosition(), SoundEvents.BEACON_ACTIVATE,
                    SoundSource.PLAYERS, 1.0F, 1.5F);
            player.displayClientMessage(Component.literal("BERUBAH! Volta!"), true);
        }
        player.getCooldowns().addCooldown(this, 20 * 90); // 90 detik
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    // Hanya mengisi slot kosong, zirah aslimu tidak ditimpa
    private static void pakai(Player player, EquipmentSlot slot, Item item) {
        if (player.getItemBySlot(slot).isEmpty()) {
            player.setItemSlot(slot, new ItemStack(item));
        }
    }
}
