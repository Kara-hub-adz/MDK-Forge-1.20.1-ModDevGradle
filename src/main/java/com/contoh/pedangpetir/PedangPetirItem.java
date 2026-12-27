package com.contoh.pedangpetir;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class PedangPetirItem extends SwordItem {
    public PedangPetirItem() {
        super(Tiers.DIAMOND, 3, -2.4F, new Item.Properties());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        HitResult hit = player.pick(48.0D, 0.0F, false);

        // Harus membidik blok, dan tidak terlalu dekat agar tidak tersambar sendiri
        if (hit.getType() != HitResult.Type.BLOCK
                || hit.getLocation().distanceTo(player.position()) < 5.0D) {
            return InteractionResultHolder.pass(stack);
        }

        if (level instanceof ServerLevel server) {
            LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(server);
            if (bolt != null) {
                bolt.moveTo(hit.getLocation());
                if (player instanceof ServerPlayer sp) bolt.setCause(sp);
                server.addFreshEntity(bolt);
                stack.hurtAndBreak(2, player, p -> p.broadcastBreakEvent(hand));
            }
        }
        player.getCooldowns().addCooldown(this, 60); // 3 detik
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
