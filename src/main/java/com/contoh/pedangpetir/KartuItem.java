package com.contoh.pedangpetir;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;

public class KartuItem extends Item {
    public final String elemen;
    public final MobEffect efek;

    public KartuItem(String elemen, MobEffect efek) {
        super(new Item.Properties().stacksTo(1));
        this.elemen = elemen;
        this.efek = efek;
    }
}
