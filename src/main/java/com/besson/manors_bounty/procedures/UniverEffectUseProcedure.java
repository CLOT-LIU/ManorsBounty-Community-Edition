package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class UniverEffectUseProcedure {
    @SubscribeEvent
    public static void onUseItemFinish(LivingEntityUseItemEvent.Finish event) {
        if (event != null && event.getEntity() != null) {
            UniverEffectUseProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), (Entity)event.getEntity(), event.getItem());
        }
    }

    public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
        UniverEffectUseProcedure.execute(null, world, entity, itemstack);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, ItemStack itemstack) {
        LivingEntity _entity;
        LivingEntity _entity2;
        if (entity == null) {
            return;
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:glass_of_wine_effect")))) {
            LivingEntity _livEnt2;
            if (entity instanceof LivingEntity && (_livEnt2 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.TIPSY.get())) {
                if (entity instanceof LivingEntity) {
                    _entity2 = (LivingEntity)entity;
                    _entity2.removeEffect((MobEffect)ManorsBountyModMobEffects.TIPSY.get());
                }
                if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).level().isClientSide()) {
                    _entity2.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 1800, 1, false, true));
                }
            } else if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).level().isClientSide()) {
                _entity2.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.TIPSY.get(), 1800, 1, false, true));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:wine")))) {
            LivingEntity _livEnt8;
            if (entity instanceof LivingEntity && (_livEnt8 = (LivingEntity)entity).hasEffect((MobEffect)ManorsBountyModMobEffects.TIPSY.get())) {
                if (entity instanceof LivingEntity) {
                    _entity2 = (LivingEntity)entity;
                    _entity2.removeEffect((MobEffect)ManorsBountyModMobEffects.TIPSY.get());
                }
                if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).level().isClientSide()) {
                    _entity2.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 1800, 1, false, true));
                }
            } else if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).level().isClientSide()) {
                _entity2.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 1800, 1, false, true));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:coffee_effect")))) {
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:weak_coffee")))) {
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.INNER_FOCUS.get(), 4800, 1, false, true));
                }
                entity.hurt(new DamageSource((Holder)world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL)), 0.1f);
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:strong_coffee")))) {
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.INNER_FOCUS.get(), 9600, 5, false, true));
                }
                entity.hurt(new DamageSource((Holder)world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL)), 0.1f);
            } else {
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.INNER_FOCUS.get(), 7200, 3, false, true));
                }
                entity.hurt(new DamageSource((Holder)world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.GENERIC_KILL)), 0.1f);
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:paleteria_effect"))) && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ICE_BARRIER.get(), 7200, 3, false, true));
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:ice_cream_effect"))) && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.SNOW_VEIL.get(), 7200, 3, false, true));
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:tea_effect")))) {
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:milk_tea")))) {
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.PURITY.get(), 1, 1, false, true));
                }
            } else if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.FRAGRANT.get(), 1, 1, false, true));
            }
        }
        if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_effect")))) {
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_6")))) {
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.WALLNUT_FIRST_AID.get(), 7200, 5, false, true));
                }
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_5")))) {
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.WALLNUT_FIRST_AID.get(), 7200, 4, false, true));
                }
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_4")))) {
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.WALLNUT_FIRST_AID.get(), 7200, 3, false, true));
                }
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_3")))) {
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.WALLNUT_FIRST_AID.get(), 7200, 2, false, true));
                }
            } else if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:nut_level_2")))) {
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.WALLNUT_FIRST_AID.get(), 7200, 1, false, true));
                }
            } else if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.WALLNUT_FIRST_AID.get(), 7200, 0, false, true));
            }
        }
    }
}

