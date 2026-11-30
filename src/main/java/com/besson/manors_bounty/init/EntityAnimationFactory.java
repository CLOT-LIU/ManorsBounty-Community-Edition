package com.besson.manors_bounty.init;

import com.besson.manors_bounty.entity.BresseChickenEntity;
import com.besson.manors_bounty.entity.MallardDuckEntity;
import com.besson.manors_bounty.entity.TurkeyEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class EntityAnimationFactory {
    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        if (event != null && event.getEntity() != null) {
            LivingEntity livingEntity = event.getEntity();
            if (livingEntity instanceof MallardDuckEntity) {
                MallardDuckEntity duck = (MallardDuckEntity)livingEntity;
                String animation = duck.getSyncedAnimation();
                if (!animation.equals("undefined")) {
                    duck.setAnimation("undefined");
                    duck.animationprocedure = animation;
                }
            }
            if (livingEntity instanceof BresseChickenEntity) {
                BresseChickenEntity chicken = (BresseChickenEntity)livingEntity;
                String animation = chicken.getSyncedAnimation();
                if (!animation.equals("undefined")) {
                    chicken.setAnimation("undefined");
                    chicken.animationprocedure = animation;
                }
            }
            if (livingEntity instanceof TurkeyEntity) {
                TurkeyEntity turkey = (TurkeyEntity)livingEntity;
                String animation = turkey.getSyncedAnimation();
                if (!animation.equals("undefined")) {
                    turkey.setAnimation("undefined");
                    turkey.animationprocedure = animation;
                }
            }
        }
    }
}

