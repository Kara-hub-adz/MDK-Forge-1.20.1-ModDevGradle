package com.contoh.pedangpetir;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.level.Level;

public class PedangKiamatItem extends SwordItem {
    public PedangKiamatItem() {
        super(Tiers.NETHERITE, 8, -2.4F, new Item.Properties().fireResistant());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide() && player.getPersistentData().getInt("kiamat") == 0) {
            if (level.dimension() == Kiamat.HAMPA) {
                Kiamat.pulang(player);
            } else {
                player.getPersistentData().putInt("kiamat", 1);
            }
            player.getCooldowns().addCooldown(this, 200);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
