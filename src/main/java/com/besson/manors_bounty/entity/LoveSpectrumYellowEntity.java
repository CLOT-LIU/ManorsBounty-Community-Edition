package com.besson.manors_bounty.entity;

import com.besson.manors_bounty.init.ManorsBountyModEntities;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.ItemsPlain;

@OnlyIn(value=Dist.CLIENT, _interface=ItemSupplier.class)
public class LoveSpectrumYellowEntity
extends AbstractArrow
implements ItemSupplier {
    public static final ItemStack PROJECTILE_ITEM = new ItemStack((ItemLike)ItemsPlain.LOVE_SPECTRUM_YELLOW_ITEM.get());

    public LoveSpectrumYellowEntity(PlayMessages.SpawnEntity packet, Level world) {
        super((EntityType)ManorsBountyModEntities.LOVE_SPECTRUM_YELLOW.get(), world);
    }

    public LoveSpectrumYellowEntity(EntityType<LoveSpectrumYellowEntity> type, Level world) {
        super(type, world);
    }

    public LoveSpectrumYellowEntity(EntityType<LoveSpectrumYellowEntity> type, double x, double y, double z, Level world) {
        super(type, x, y, z, world);
    }

    public LoveSpectrumYellowEntity(EntityType<LoveSpectrumYellowEntity> type, LivingEntity entity, Level world) {
        super(type, entity, world);
    }

    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket((Entity)this);
    }

    @OnlyIn(value=Dist.CLIENT)
    public ItemStack getItem() {
        return PROJECTILE_ITEM;
    }

    protected ItemStack getPickupItem() {
        return PROJECTILE_ITEM;
    }

    protected void doPostHurtEffects(LivingEntity entity) {
        super.doPostHurtEffects(entity);
        entity.setArrowCount(entity.getArrowCount() - 1);
    }

    public void tick() {
        super.tick();
        if (this.inGround) {
            this.discard();
        }
    }

    public static LoveSpectrumYellowEntity shoot(Level world, LivingEntity entity, RandomSource source) {
        return LoveSpectrumYellowEntity.shoot(world, entity, source, 0.8f, 0.0, 1);
    }

    public static LoveSpectrumYellowEntity shoot(Level world, LivingEntity entity, RandomSource source, float pullingPower) {
        return LoveSpectrumYellowEntity.shoot(world, entity, source, pullingPower * 0.8f, 0.0, 1);
    }

    public static LoveSpectrumYellowEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
        LoveSpectrumYellowEntity entityarrow = new LoveSpectrumYellowEntity((EntityType<LoveSpectrumYellowEntity>)((EntityType)ManorsBountyModEntities.LOVE_SPECTRUM_YELLOW.get()), entity, world);
        entityarrow.shoot(entity.getViewVector((float)1.0f).x, entity.getViewVector((float)1.0f).y, entity.getViewVector((float)1.0f).z, power * 2.0f, 0.0f);
        entityarrow.setSilent(true);
        entityarrow.setCritArrow(false);
        entityarrow.setBaseDamage(damage);
        entityarrow.setKnockback(knockback);
        world.addFreshEntity(entityarrow);
        world.playSound(null, entity.getX(), entity.getY(), entity.getZ(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.arrow.shoot")), SoundSource.PLAYERS, 1.0f, 1.0f / (random.nextFloat() * 0.5f + 1.0f) + power / 2.0f);
        return entityarrow;
    }

    public static LoveSpectrumYellowEntity shoot(LivingEntity entity, LivingEntity target) {
        LoveSpectrumYellowEntity entityarrow = new LoveSpectrumYellowEntity((EntityType<LoveSpectrumYellowEntity>)((EntityType)ManorsBountyModEntities.LOVE_SPECTRUM_YELLOW.get()), entity, entity.level());
        double dx = target.getX() - entity.getX();
        double dy = target.getY() + (double)target.getEyeHeight() - 1.1;
        double dz = target.getZ() - entity.getZ();
        entityarrow.shoot(dx, dy - entityarrow.getY() + Math.hypot(dx, dz) * (double)0.2f, dz, 1.6f, 12.0f);
        entityarrow.setSilent(true);
        entityarrow.setBaseDamage(0.0);
        entityarrow.setKnockback(1);
        entityarrow.setCritArrow(false);
        entity.level().addFreshEntity(entityarrow);
        entity.level().playSound(null, entity.getX(), entity.getY(), entity.getZ(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.arrow.shoot")), SoundSource.PLAYERS, 1.0f, 1.0f / (RandomSource.create().nextFloat() * 0.5f + 1.0f));
        return entityarrow;
    }
}

