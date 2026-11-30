package com.besson.manors_bounty.procedures;

import java.util.List;
import java.util.function.Supplier;
import com.besson.manors_bounty.init.ManorsBountyModMobEffects;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class AInsaneCocktailGiveProcedure {
    private static final List<Supplier<MobEffect>> REQUIRED_EFFECTS = List.of(new Supplier[]{ManorsBountyModMobEffects.ROSA_HEDGE, ManorsBountyModMobEffects.RUTIN_LEMONENE, ManorsBountyModMobEffects.BURSTING_BERRY, ManorsBountyModMobEffects.CHERRY_BLOSSOMS_WEEPING, ManorsBountyModMobEffects.MOMENTARY_METEOR, ManorsBountyModMobEffects.SUMMER_HEATWAVE, ManorsBountyModMobEffects.ORIGINAL_EVOLUTION, ManorsBountyModMobEffects.MELON_GRAVITY, ManorsBountyModMobEffects.SEA_TOUCH, ManorsBountyModMobEffects.HACKED_THORNS, ManorsBountyModMobEffects.KIWING_WHEREABOUTS, ManorsBountyModMobEffects.LURKING_DANGER, ManorsBountyModMobEffects.GEM_EXCAVATION, ManorsBountyModMobEffects.POISON_HEAL_MEDICINE, ManorsBountyModMobEffects.HAPPY_AURA, ManorsBountyModMobEffects.DARK_WRATH});

    @SubscribeEvent
    public static void onMobEffectEvent(MobEffectEvent.Added event) {
        LivingEntity entity = event.getEntity();
        if (entity instanceof LivingEntity) {
            LivingEntity livingEntity = entity;
            AInsaneCocktailGiveProcedure.execute(entity);
        }
    }

    public static void execute(Entity entity) {
        AdvancementProgress progress;
        Advancement advancement;
        LivingEntity livingEntity;
        block5: {
            block4: {
                if (!(entity instanceof LivingEntity)) break block4;
                livingEntity = (LivingEntity)entity;
                if (entity instanceof ServerPlayer) break block5;
            }
            return;
        }
        ServerPlayer player = (ServerPlayer)entity;
        boolean hasAllEffects = REQUIRED_EFFECTS.stream().map(Supplier::get).allMatch(effect -> effect != null && livingEntity.hasEffect(effect));
        if (hasAllEffects && (advancement = player.server.getAdvancements().getAdvancement(ResourceLocation.parse("manors_bounty:a_insane_cocktail"))) != null && !(progress = player.getAdvancements().getOrStartProgress(advancement)).isDone()) {
            progress.getRemainingCriteria().forEach(criteria -> player.getAdvancements().award(advancement, criteria));
        }
    }
}

