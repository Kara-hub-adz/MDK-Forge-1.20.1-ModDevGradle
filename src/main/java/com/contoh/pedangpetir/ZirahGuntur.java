package com.contoh.pedangpetir;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

public class ZirahGuntur extends ArmorItem {
    private static final ArmorMaterial BAHAN = new ArmorMaterial() {
        public int getDurabilityForType(Type type) { return 500; }
        public int getDefenseForType(Type type) { return type == Type.CHESTPLATE ? 8 : type == Type.LEGGINGS ? 6 : 3; }
        public int getEnchantmentValue() { return 0; }
        public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_NETHERITE; }
        public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
        public String getName() { return "pedangpetir:guntur"; }
        public float getToughness() { return 2.0F; }
        public float getKnockbackResistance() { return 0.1F; }
    };

    public ZirahGuntur(Type type) {
        super(BAHAN, type, new Item.Properties());
    }

    // Zirah lenyap saat waktu perubahan habis, jadi tidak bisa ditimbun
    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (!level.isClientSide() && entity instanceof Player p
                && level.getGameTime() >= p.getPersistentData().getLong("gunturSampai")) {
            stack.setCount(0);
        }
    }
}
