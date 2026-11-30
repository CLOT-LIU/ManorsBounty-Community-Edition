package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import com.besson.manors_bounty.network.ManorsBountyModVariables;
import com.besson.manors_bounty.procedures.DoFruitEffectEnableCheckProcedure;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber
public class FruitEffectUsingProcedure {
    @SubscribeEvent
    public static void onUseItemFinish(LivingEntityUseItemEvent.Finish event) {
        if (event != null && event.getEntity() != null) {
            FruitEffectUsingProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), (Entity)event.getEntity(), event.getItem());
        }
    }

    public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
        FruitEffectUsingProcedure.execute(null, world, entity, itemstack);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, ItemStack itemstack) {
        if (entity == null) {
            return;
        }
        double b_type_level = 0.0;
        double b_type_time = 0.0;
        double c_type_level = 0.0;
        double c_type_time = 0.0;
        double rare_b_type_time = 0.0;
        double rare_c_type_time = 0.0;
        double rare_b_type_level = 0.0;
        double rare_c_type_level = 0.0;
        if (DoFruitEffectEnableCheckProcedure.execute(world) && (ForgeRegistries.ITEMS.getKey(itemstack.getItem()).getNamespace().equals("manors_bounty") || itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:has_fruit_effect_foods")))) && !itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:a_type_foods")))) {
            LivingEntity _entity;
            b_type_level = 3.0;
            b_type_time = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).b_type_foods_effect_time;
            c_type_level = 7.0;
            c_type_time = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).c_type_foods_effect_time;
            rare_b_type_level = 5.0;
            rare_c_type_level = 9.0;
            rare_b_type_time = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_b_type_foods_effect_time;
            rare_c_type_time = ManorsBountyModVariables.MapVariables.get((LevelAccessor)world).rare_c_type_foods_effect_time;
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_rosa_hedge")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ROSA_HEDGE.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ROSA_HEDGE.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ROSA_HEDGE.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ROSA_HEDGE.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_rutin_lemonene")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.RUTIN_LEMONENE.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.RUTIN_LEMONENE.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.RUTIN_LEMONENE.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.RUTIN_LEMONENE.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_bursting_berry")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.BURSTING_BERRY.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.BURSTING_BERRY.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.BURSTING_BERRY.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.BURSTING_BERRY.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_cherry_blossoms_weeping")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.CHERRY_BLOSSOMS_WEEPING.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.CHERRY_BLOSSOMS_WEEPING.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.CHERRY_BLOSSOMS_WEEPING.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.CHERRY_BLOSSOMS_WEEPING.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_momentary_meteor")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.MOMENTARY_METEOR.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.MOMENTARY_METEOR.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.MOMENTARY_METEOR.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.MOMENTARY_METEOR.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_summer_heatwave")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.SUMMER_HEATWAVE.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.SUMMER_HEATWAVE.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.SUMMER_HEATWAVE.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.SUMMER_HEATWAVE.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_original_evolution")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.ORIGINAL_EVOLUTION.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_melon_gravity")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.MELON_GRAVITY.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.MELON_GRAVITY.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.MELON_GRAVITY.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.MELON_GRAVITY.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_sea_touch")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.SEA_TOUCH.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.SEA_TOUCH.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.SEA_TOUCH.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.SEA_TOUCH.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_hacked_thorns")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get(), (int)b_type_level, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.HACKED_THORNS.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_kiwing_whereabouts")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.KIWING_WHEREABOUTS.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_lurking_danger")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.LURKING_DANGER.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_gem_excavation")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.GEM_EXCAVATION.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.GEM_EXCAVATION.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.GEM_EXCAVATION.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.GEM_EXCAVATION.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_poison_heal_medicine")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.POISON_HEAL_MEDICINE.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_happy_aura")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.HAPPY_AURA.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.HAPPY_AURA.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.HAPPY_AURA.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.HAPPY_AURA.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
            if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:effect_dark_wrath")))) {
                if (itemstack.is(ItemTags.create((ResourceLocation)ResourceLocation.parse("manors_bounty:rare_type_foods")))) {
                    if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                            _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.DARK_WRATH.get(), (int)rare_b_type_time, (int)rare_b_type_level, false, true));
                        }
                    } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.DARK_WRATH.get(), (int)rare_c_type_time, (int)rare_c_type_level, false, true));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.DRINK) {
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                        _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.DARK_WRATH.get(), (int)b_type_time, (int)b_type_level, false, false));
                    }
                } else if (itemstack.getUseAnimation() == UseAnim.EAT && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance((MobEffect)ManorsBountyModMobEffects.DARK_WRATH.get(), (int)c_type_time, (int)c_type_level, false, false));
                }
            }
        }
    }
}

