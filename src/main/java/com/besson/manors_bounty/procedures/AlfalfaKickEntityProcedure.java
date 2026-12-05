package com.besson.manors_bounty.procedures;

import javax.annotation.Nullable;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import com.besson.manors_bounty.init.ItemsPlain;

@Mod.EventBusSubscriber
public class AlfalfaKickEntityProcedure {
    @SubscribeEvent
    public static void onRightClickEntity(PlayerInteractEvent.EntityInteract event) {
        if (event.getHand() != event.getEntity().getUsedItemHand()) {
            return;
        }
        AlfalfaKickEntityProcedure.execute((Event)event, event.getTarget(), (Entity)event.getEntity());
    }

    public static void execute(Entity entity, Entity sourceentity) {
        AlfalfaKickEntityProcedure.execute(null, entity, sourceentity);
    }

    private static void execute(@Nullable Event event, Entity entity, Entity sourceentity) {
        block16: {
            ItemStack itemStack;
            block19: {
                Player _player;
                Animal _animal;
                block17: {
                    ItemStack itemStack2;
                    block18: {
                        ItemStack itemStack3;
                        if (entity == null || sourceentity == null) {
                            return;
                        }
                        if (sourceentity instanceof LivingEntity) {
                            LivingEntity _livEnt = (LivingEntity)sourceentity;
                            itemStack3 = _livEnt.getMainHandItem();
                        } else {
                            itemStack3 = ItemStack.EMPTY;
                        }
                        if (itemStack3.getItem() != ItemsPlain.ALFALFA.get() || !(entity instanceof Animal)) break block16;
                        _animal = (Animal)entity;
                        if (!(sourceentity instanceof Player)) break block16;
                        _player = (Player)sourceentity;
                        int timesFed = _animal.getPersistentData().getInt("alfalfaUsed");
                        if (!_animal.isBaby()) break block17;
                        if (timesFed >= 3) break block16;
                        if (sourceentity instanceof LivingEntity) {
                            LivingEntity _entity = (LivingEntity)sourceentity;
                            _entity.swing(InteractionHand.MAIN_HAND, true);
                        }
                        _animal.setAge(_animal.getAge() + (int)((double)(-_animal.getAge()) / 2.0));
                        Entity _ent = entity;
                        if (!_ent.level().isClientSide() && _ent.getServer() != null) {
                            _ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel)_ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "particle minecraft:happy_villager ~ ~" + entity.getBbHeight() + " ~ 0.25 0.25 0.25 0.5 20");
                        }
                        _animal.getPersistentData().putInt("alfalfaUsed", timesFed + 1);
                        if (!(sourceentity instanceof Player)) break block18;
                        Player _plr = (Player)sourceentity;
                        if (_plr.getAbilities().instabuild) break block16;
                    }
                    if (sourceentity instanceof LivingEntity) {
                        LivingEntity _livEnt = (LivingEntity)sourceentity;
                        itemStack2 = _livEnt.getMainHandItem();
                    } else {
                        itemStack2 = ItemStack.EMPTY;
                    }
                    itemStack2.shrink(1);
                    break block16;
                }
                if (_animal.getLoveCause() != null || _animal.isInLove() || _animal.getAge() != 0) break block16;
                if (sourceentity instanceof LivingEntity) {
                    LivingEntity _entity = (LivingEntity)sourceentity;
                    _entity.swing(InteractionHand.MAIN_HAND, true);
                }
                _animal.setInLove(_player);
                if (!(sourceentity instanceof Player)) break block19;
                Player _plr = (Player)sourceentity;
                if (_plr.getAbilities().instabuild) break block16;
            }
            if (sourceentity instanceof LivingEntity) {
                LivingEntity _livEnt = (LivingEntity)sourceentity;
                itemStack = _livEnt.getMainHandItem();
            } else {
                itemStack = ItemStack.EMPTY;
            }
            itemStack.shrink(1);
        }
    }
}

