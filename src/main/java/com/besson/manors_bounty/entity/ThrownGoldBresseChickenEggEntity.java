package com.besson.manors_bounty.entity;

import com.besson.manors_bounty.init.ManorsBountyModEntities;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import com.besson.manors_bounty.procedures.ThrownGoldBresseChickenEggHittingProcedure;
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
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages;
import net.minecraftforge.registries.ForgeRegistries;
import com.besson.manors_bounty.init.ItemsPlain;

@OnlyIn(value=Dist.CLIENT, _interface=ItemSupplier.class)
public class ThrownGoldBresseChickenEggEntity
extends AbstractArrow
implements ItemSupplier {
    public static final ItemStack PROJECTILE_ITEM = new ItemStack((ItemLike)ItemsPlain.GOLD_BRESSE_CHICKEN_EGG.get());

    public ThrownGoldBresseChickenEggEntity(PlayMessages.SpawnEntity packet, Level world) {
        super((EntityType)ManorsBountyModEntities.THROWN_GOLD_BRESSE_CHICKEN_EGG.get(), world);
    }

    public ThrownGoldBresseChickenEggEntity(EntityType<ThrownGoldBresseChickenEggEntity> type, Level world) {
        super(type, world);
    }

    public ThrownGoldBresseChickenEggEntity(EntityType<ThrownGoldBresseChickenEggEntity> type, double x, double y, double z, Level world) {
        super(type, x, y, z, world);
    }

    public ThrownGoldBresseChickenEggEntity(EntityType<ThrownGoldBresseChickenEggEntity> type, LivingEntity entity, Level world) {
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

    public void onHitEntity(EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        ThrownGoldBresseChickenEggHittingProcedure.execute((LevelAccessor)this.level(), (Entity)this);
        this.discard();
    }

    public void onHitBlock(BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        ThrownGoldBresseChickenEggHittingProcedure.execute((LevelAccessor)this.level(), (Entity)this);
        this.discard();
    }

    public void tick() {
        super.tick();
        if (this.inGround) {
            this.discard();
        }
    }

    public static ThrownGoldBresseChickenEggEntity shoot(Level world, LivingEntity entity, RandomSource source) {
        return ThrownGoldBresseChickenEggEntity.shoot(world, entity, source, 1.0f, 2.0, 0);
    }

    public static ThrownGoldBresseChickenEggEntity shoot(Level world, LivingEntity entity, RandomSource source, float pullingPower) {
        return ThrownGoldBresseChickenEggEntity.shoot(world, entity, source, pullingPower * 1.0f, 2.0, 0);
    }

    public static ThrownGoldBresseChickenEggEntity shoot(Level world, LivingEntity entity, RandomSource random, float power, double damage, int knockback) {
        ThrownGoldBresseChickenEggEntity entityarrow = new ThrownGoldBresseChickenEggEntity((EntityType<ThrownGoldBresseChickenEggEntity>)((EntityType)ManorsBountyModEntities.THROWN_GOLD_BRESSE_CHICKEN_EGG.get()), entity, world);
        entityarrow.shoot(entity.getViewVector((float)1.0f).x, entity.getViewVector((float)1.0f).y, entity.getViewVector((float)1.0f).z, power * 2.0f, 0.0f);
        entityarrow.setSilent(true);
        entityarrow.setCritArrow(false);
        entityarrow.setBaseDamage(damage);
        entityarrow.setKnockback(knockback);
        world.addFreshEntity(entityarrow);
        world.playSound(null, entity.getX(), entity.getY(), entity.getZ(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.egg.throw")), SoundSource.PLAYERS, 1.0f, 1.0f / (random.nextFloat() * 0.5f + 1.0f) + power / 2.0f);
        return entityarrow;
    }

    public static ThrownGoldBresseChickenEggEntity shoot(LivingEntity entity, LivingEntity target) {
        ThrownGoldBresseChickenEggEntity entityarrow = new ThrownGoldBresseChickenEggEntity((EntityType<ThrownGoldBresseChickenEggEntity>)((EntityType)ManorsBountyModEntities.THROWN_GOLD_BRESSE_CHICKEN_EGG.get()), entity, entity.level());
        double dx = target.getX() - entity.getX();
        double dy = target.getY() + (double)target.getEyeHeight() - 1.1;
        double dz = target.getZ() - entity.getZ();
        entityarrow.shoot(dx, dy - entityarrow.getY() + Math.hypot(dx, dz) * (double)0.2f, dz, 2.0f, 12.0f);
        entityarrow.setSilent(true);
        entityarrow.setBaseDamage(2.0);
        entityarrow.setKnockback(0);
        entityarrow.setCritArrow(false);
        entity.level().addFreshEntity(entityarrow);
        entity.level().playSound(null, entity.getX(), entity.getY(), entity.getZ(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.egg.throw")), SoundSource.PLAYERS, 1.0f, 1.0f / (RandomSource.create().nextFloat() * 0.5f + 1.0f));
        return entityarrow;
    }
}

