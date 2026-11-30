package com.besson.manors_bounty.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public class ManorsBountyModSounds {
    public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create((IForgeRegistry)ForgeRegistries.SOUND_EVENTS, (String)"manors_bounty");
    public static final RegistryObject<SoundEvent> GIFT_PUMPKIN_OPEN = REGISTRY.register("gift_pumpkin_open", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "gift_pumpkin_open")));
    public static final RegistryObject<SoundEvent> FALL_INTO_WATER = REGISTRY.register("fall_into_water", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "fall_into_water")));
    public static final RegistryObject<SoundEvent> HALLOWEEN_OF_THE_PUMPKINS_1940 = REGISTRY.register("halloween_of_the_pumpkins_1940", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "halloween_of_the_pumpkins_1940")));
    public static final RegistryObject<SoundEvent> MUSK_SPRAYING = REGISTRY.register("musk_spraying", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "musk_spraying")));
    public static final RegistryObject<SoundEvent> ENTITY_DUCK_AMBIENT = REGISTRY.register("entity.duck.ambient", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "entity.duck.ambient")));
    public static final RegistryObject<SoundEvent> ENTITY_DUCK_HURT = REGISTRY.register("entity.duck.hurt", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "entity.duck.hurt")));
    public static final RegistryObject<SoundEvent> ENTITY_DUCK_STEP = REGISTRY.register("entity.duck.step", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "entity.duck.step")));
    public static final RegistryObject<SoundEvent> ENTITY_DUCK_DEATH = REGISTRY.register("entity.duck.death", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "entity.duck.death")));
    public static final RegistryObject<SoundEvent> ENTITY_TURKEY_AMBIENT = REGISTRY.register("entity.turkey.ambient", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "entity.turkey.ambient")));
    public static final RegistryObject<SoundEvent> ENTITY_TURKEY_HURT = REGISTRY.register("entity.turkey.hurt", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "entity.turkey.hurt")));
    public static final RegistryObject<SoundEvent> ENTITY_TURKEY_DEATH = REGISTRY.register("entity.turkey.death", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "entity.turkey.death")));
    public static final RegistryObject<SoundEvent> ENTITY_TURKEY_STEP = REGISTRY.register("entity.turkey.step", () -> SoundEvent.createVariableRangeEvent((ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "entity.turkey.step")));
}

