package com.besson.manors_bounty.init;

import com.besson.manors_bounty.entity.BresseChickenEntity;
import com.besson.manors_bounty.entity.LoveSpectrumBlueEntity;
import com.besson.manors_bounty.entity.LoveSpectrumRedEntity;
import com.besson.manors_bounty.entity.LoveSpectrumYellowEntity;
import com.besson.manors_bounty.entity.MallardDuckEntity;
import com.besson.manors_bounty.entity.ThrownBresseChickenEggEntity;
import com.besson.manors_bounty.entity.ThrownGoldBresseChickenEggEntity;
import com.besson.manors_bounty.entity.ThrownMallardDuckEggEntity;
import com.besson.manors_bounty.entity.ThrownTurkeyEggEntity;
import com.besson.manors_bounty.entity.TurkeyEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class ManorsBountyModEntities {
    public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ENTITY_TYPES, (String)"manors_bounty");
    public static final RegistryObject<EntityType<LoveSpectrumRedEntity>> LOVE_SPECTRUM_RED = ManorsBountyModEntities.register("love_spectrum_red", EntityType.Builder.<LoveSpectrumRedEntity>of((type, level) -> new LoveSpectrumRedEntity(type, level), (MobCategory)MobCategory.MISC).setCustomClientFactory((packet, level) -> new LoveSpectrumRedEntity(packet, level)).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
    public static final RegistryObject<EntityType<LoveSpectrumYellowEntity>> LOVE_SPECTRUM_YELLOW = ManorsBountyModEntities.register("love_spectrum_yellow", EntityType.Builder.<LoveSpectrumYellowEntity>of((type, level) -> new LoveSpectrumYellowEntity(type, level), (MobCategory)MobCategory.MISC).setCustomClientFactory((packet, level) -> new LoveSpectrumYellowEntity(packet, level)).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
    public static final RegistryObject<EntityType<LoveSpectrumBlueEntity>> LOVE_SPECTRUM_BLUE = ManorsBountyModEntities.register("love_spectrum_blue", EntityType.Builder.<LoveSpectrumBlueEntity>of((type, level) -> new LoveSpectrumBlueEntity(type, level), (MobCategory)MobCategory.MISC).setCustomClientFactory((packet, level) -> new LoveSpectrumBlueEntity(packet, level)).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
    public static final RegistryObject<EntityType<MallardDuckEntity>> MALLARD_DUCK = ManorsBountyModEntities.register("mallard_duck", EntityType.Builder.<MallardDuckEntity>of(MallardDuckEntity::new, (MobCategory)MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(MallardDuckEntity::new).sized(0.5f, 0.938f));
    public static final RegistryObject<EntityType<BresseChickenEntity>> BRESSE_CHICKEN = ManorsBountyModEntities.register("bresse_chicken", EntityType.Builder.<BresseChickenEntity>of(BresseChickenEntity::new, (MobCategory)MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(BresseChickenEntity::new).sized(0.5f, 0.781f));
    public static final RegistryObject<EntityType<TurkeyEntity>> TURKEY = ManorsBountyModEntities.register("turkey", EntityType.Builder.<TurkeyEntity>of(TurkeyEntity::new, (MobCategory)MobCategory.CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(TurkeyEntity::new).sized(0.75f, 1.1f));
    public static final RegistryObject<EntityType<ThrownBresseChickenEggEntity>> THROWN_BRESSE_CHICKEN_EGG = ManorsBountyModEntities.register("thrown_bresse_chicken_egg", EntityType.Builder.<ThrownBresseChickenEggEntity>of((type, level) -> new ThrownBresseChickenEggEntity(type, level), (MobCategory)MobCategory.MISC).setCustomClientFactory((packet, level) -> new ThrownBresseChickenEggEntity(packet, level)).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.25f, 0.25f));
    public static final RegistryObject<EntityType<ThrownMallardDuckEggEntity>> THROWN_MALLARD_DUCK_EGG = ManorsBountyModEntities.register("thrown_mallard_duck_egg", EntityType.Builder.<ThrownMallardDuckEggEntity>of((type, level) -> new ThrownMallardDuckEggEntity(type, level), (MobCategory)MobCategory.MISC).setCustomClientFactory((packet, level) -> new ThrownMallardDuckEggEntity(packet, level)).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.25f, 0.25f));
    public static final RegistryObject<EntityType<ThrownTurkeyEggEntity>> THROWN_TURKEY_EGG = ManorsBountyModEntities.register("thrown_turkey_egg", EntityType.Builder.<ThrownTurkeyEggEntity>of((type, level) -> new ThrownTurkeyEggEntity(type, level), (MobCategory)MobCategory.MISC).setCustomClientFactory((packet, level) -> new ThrownTurkeyEggEntity(packet, level)).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.25f, 0.25f));
    public static final RegistryObject<EntityType<ThrownGoldBresseChickenEggEntity>> THROWN_GOLD_BRESSE_CHICKEN_EGG = ManorsBountyModEntities.register("thrown_gold_bresse_chicken_egg", EntityType.Builder.<ThrownGoldBresseChickenEggEntity>of((type, level) -> new ThrownGoldBresseChickenEggEntity(type, level), (MobCategory)MobCategory.MISC).setCustomClientFactory((packet, level) -> new ThrownGoldBresseChickenEggEntity(packet, level)).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.25f, 0.25f));

    private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
        return REGISTRY.register(registryname, () -> entityTypeBuilder.build(registryname));
    }

    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            MallardDuckEntity.init();
            BresseChickenEntity.init();
            TurkeyEntity.init();
        });
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put((EntityType)MALLARD_DUCK.get(), MallardDuckEntity.createAttributes().build());
        event.put((EntityType)BRESSE_CHICKEN.get(), BresseChickenEntity.createAttributes().build());
        event.put((EntityType)TURKEY.get(), TurkeyEntity.createAttributes().build());
    }
}

