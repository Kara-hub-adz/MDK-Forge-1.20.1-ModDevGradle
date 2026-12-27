package com.contoh.pedangpetir;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(PedangPetirMod.ID)
public class PedangPetirMod {
    public static final String ID = "pedangpetir";

    private static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ID);

    public static final RegistryObject<Item> PEDANG =
            ITEMS.register("pedang_petir", PedangPetirItem::new);

    public static final RegistryObject<Item> SABUK =
            ITEMS.register("sabuk_guntur", SabukGunturItem::new);

    public static final RegistryObject<Item> KRISTAL =
            ITEMS.register("kristal_cahaya", KristalCahayaItem::new);

    public static final RegistryObject<Item> CINCIN =
            ITEMS.register("cincin_cahaya", CincinCahayaItem::new);
    public static final RegistryObject<Item> KARTU_API =
            ITEMS.register("kartu_api", () -> new KartuItem("Api", MobEffects.FIRE_RESISTANCE));
    public static final RegistryObject<Item> KARTU_AIR =
            ITEMS.register("kartu_air", () -> new KartuItem("Air", MobEffects.WATER_BREATHING));
    public static final RegistryObject<Item> KARTU_ANGIN =
            ITEMS.register("kartu_angin", () -> new KartuItem("Angin", MobEffects.MOVEMENT_SPEED));
    public static final RegistryObject<Item> KARTU_TANAH =
            ITEMS.register("kartu_tanah", () -> new KartuItem("Tanah", MobEffects.DAMAGE_RESISTANCE));

    public static final RegistryObject<Item> KIAMAT =
            ITEMS.register("pedang_kiamat", PedangKiamatItem::new);

    public PedangPetirMod() {
        MinecraftForge.EVENT_BUS.addListener(Kiamat::tick);
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        bus.addListener(this::addToTab);
    }

    private void addToTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(PEDANG.get());
            event.accept(KIAMAT.get());
            event.accept(SABUK.get());
            event.accept(KRISTAL.get());
            event.accept(CINCIN.get());
            event.accept(KARTU_API.get());
            event.accept(KARTU_AIR.get());
            event.accept(KARTU_ANGIN.get());
            event.accept(KARTU_TANAH.get());
        }
    }
}
