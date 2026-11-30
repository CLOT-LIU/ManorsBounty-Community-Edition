package com.besson.manors_bounty.procedures;

import com.besson.manors_bounty.network.ManorsBountyModVariables;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.common.util.NonNullSupplier;
import net.minecraftforge.registries.ForgeRegistries;

public class TomatoEatProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        block12: {
            block11: {
                ServerPlayer _plr1;
                Level level;
                if (entity == null) {
                    return;
                }
                if (!((ManorsBountyModVariables.PlayerVariables)entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).orElseGet(ManorsBountyModVariables.PlayerVariables::new)).eat_tomato) {
                    entity.getCapability(ManorsBountyModVariables.PLAYER_VARIABLES).ifPresent(capability -> {
                        capability.eat_tomato = true;
                        capability.markSyncDirty();
                    });
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.levelup")), SoundSource.PLAYERS, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.levelup")), SoundSource.PLAYERS, 1.0f, 1.0f, false);
                        }
                    }
                }
                if (!(entity instanceof ServerPlayer) || !((level = (_plr1 = (ServerPlayer)entity).level()) instanceof ServerLevel)) break block11;
                ServerLevel _serverLevel1 = (ServerLevel)level;
                if (_plr1.getAdvancements().getOrStartProgress(_serverLevel1.getServer().getAdvancements().getAdvancement(ResourceLocation.parse("manors_bounty:lycopersicon"))).isDone()) break block12;
            }
            if (entity instanceof ServerPlayer) {
                ServerPlayer _player = (ServerPlayer)entity;
                Advancement _adv = _player.server.getAdvancements().getAdvancement(ResourceLocation.parse("manors_bounty:lycopersicon"));
                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                if (!_ap.isDone()) {
                    for (String criteria : _ap.getRemainingCriteria()) {
                        _player.getAdvancements().award(_adv, criteria);
                    }
                }
            }
        }
    }
}

