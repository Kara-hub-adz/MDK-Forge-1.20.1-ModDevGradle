package com.contoh.pedangpetir;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ArmorItem;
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

    private static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ID);

    public static final RegistryObject<EntityType<PenjagaHampa>> PENJAGA =
            ENTITIES.register("penjaga_hampa", () -> EntityType.Builder
                    .<PenjagaHampa>of(PenjagaHampa::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .build("penjaga_hampa"));

    public static final RegistryObject<Item> TELUR = ITEMS.register("telur_penjaga_hampa",
            () -> new ForgeSpawnEggItem(PENJAGA, 0x140A20, 0xD75AFF, new Item.Properties()));

    public static final RegistryObject<EntityType<TitanHampa>> TITAN =
            ENTITIES.register("titan_hampa", () -> EntityType.Builder
                    .<TitanHampa>of(TitanHampa::new, MobCategory.MONSTER)
                    .sized(3.0F, 7.5F)
                    .clientTrackingRange(10)
                    .build("titan_hampa"));

    public static final RegistryObject<Item> TELUR_TITAN = ITEMS.register("telur_titan_hampa",
            () -> new ForgeSpawnEggItem(TITAN, 0x08040E, 0x7B2FBE, new Item.Properties()));

    public static final RegistryObject<Item> HELM = ITEMS.register("helm_guntur",
            () -> new ZirahGuntur(ArmorItem.Type.HELMET));

    public PedangPetirMod() {
        MinecraftForge.EVENT_BUS.addListener(Kiamat::tick);
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        ENTITIES.register(bus);
        bus.addListener(this::atribut);
        bus.addListener(this::addToTab);
    }

    private void atribut(EntityAttributeCreationEvent event) {
        event.put(TITAN.get(), Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 300.0D)
                .add(Attributes.ATTACK_DAMAGE, 12.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.FOLLOW_RANGE, 48.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .build());
        event.put(PENJAGA.get(), Zombie.createAttributes()
                .add(Attributes.MAX_HEALTH, 40.0D)
                .add(Attributes.ATTACK_DAMAGE, 6.0D)
                .build());
    }

    private void addToTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(PEDANG.get());
            event.accept(TELUR.get());
            event.accept(TELUR_TITAN.get());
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
