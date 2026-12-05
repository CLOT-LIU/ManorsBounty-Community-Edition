package com.besson.manors_bounty.entity;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModEntities;
import com.besson.manors_bounty.procedures.BresseChickenTickProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PlayMessages;
import net.minecraftforge.registries.ForgeRegistries;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;
import com.besson.manors_bounty.init.BlocksPart5;

public class BresseChickenEntity
extends Animal
implements GeoEntity {
    public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.defineId(BresseChickenEntity.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.defineId(BresseChickenEntity.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.defineId(BresseChickenEntity.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    public static final EntityDataAccessor<Integer> DATA_EggLayTime = SynchedEntityData.defineId(BresseChickenEntity.class, (EntityDataSerializer)EntityDataSerializers.INT);
    public static final EntityDataAccessor<String> DATA_origin_texture = SynchedEntityData.defineId(BresseChickenEntity.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    public static final EntityDataAccessor<String> DATA_new_texture = SynchedEntityData.defineId(BresseChickenEntity.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache((GeoAnimatable)this);
    private boolean swinging;
    private boolean lastloop;
    private long lastSwing;
    public String animationprocedure = "empty";
    private int nestSearchTimer = 0;
    private boolean isSearchingForNest = false;
    private static final int MAX_EGG_LAY_TIME = 9000;
    private static final int SEARCH_START_THRESHOLD = 2700;
    private static final int SEARCH_INTERVAL = 60;
    String prevAnim = "empty";

    public BresseChickenEntity(PlayMessages.SpawnEntity packet, Level world) {
        this((EntityType<BresseChickenEntity>)((EntityType)ManorsBountyModEntities.BRESSE_CHICKEN.get()), world);
    }

    public BresseChickenEntity(EntityType<BresseChickenEntity> type, Level world) {
        super(type, world);
        this.xpReward = 2;
        this.setNoAi(false);
        this.setMaxUpStep(0.6f);
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(SHOOT, false);
        this.entityData.define(ANIMATION, "undefined");
        this.entityData.define(TEXTURE, "bresse_chicken");
        this.entityData.define(DATA_EggLayTime, 9000);
        this.entityData.define(DATA_origin_texture, "bresse_chicken");
        this.entityData.define(DATA_new_texture, "bresse_chicken");
    }

    public void setTexture(String texture) {
        this.entityData.set(TEXTURE, texture);
    }

    public String getTexture() {
        return (String)this.entityData.get(TEXTURE);
    }

    protected float getStandingEyeHeight(Pose poseIn, EntityDimensions sizeIn) {
        return this.isBaby() ? 0.438f : 0.687f;
    }

    public void tick() {
        super.tick();
        if (!this.onGround() && this.getDeltaMovement().y < 0.0) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(1.0, 0.6, 1.0));
        }
        if (!this.level().isClientSide) {
            boolean shouldSearch;
            int eggTime = (Integer)this.entityData.get(DATA_EggLayTime);
            boolean bl = shouldSearch = eggTime > 0 && eggTime <= 2700 && !this.isBaby();
            if (shouldSearch && !this.isSearchingForNest) {
                this.isSearchingForNest = true;
                this.nestSearchTimer = 0;
            } else if (!shouldSearch) {
                this.isSearchingForNest = false;
            }
        }
    }

    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket((Entity)this);
    }

    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, (Goal)new FloatGoal((Mob)this));
        this.goalSelector.addGoal(1, (Goal)new PanicGoal((PathfinderMob)this, 1.2));
        this.goalSelector.addGoal(2, (Goal)new BreedGoal((Animal)this, 1.0));
        this.goalSelector.addGoal(3, (Goal)new TemptGoal((PathfinderMob)this, 1.0, Ingredient.of((TagKey)ItemTags.create((ResourceLocation)ResourceLocation.fromNamespaceAndPath("forge", "seeds"))), false));
        this.goalSelector.addGoal(4, (Goal)new FollowParentGoal((Animal)this, 0.8));
        this.goalSelector.addGoal(5, (Goal)new FindNearestNestGoal(this, 1.2));
        this.goalSelector.addGoal(6, (Goal)new RandomStrollGoal((PathfinderMob)this, 0.8));
        this.goalSelector.addGoal(7, (Goal)new RandomSwimmingGoal((PathfinderMob)this, 1.0, 40));
        this.goalSelector.addGoal(8, (Goal)new RandomLookAroundGoal((Mob)this));
    }

    public MobType getMobType() {
        return MobType.UNDEFINED;
    }

    public double getPassengersRidingOffset() {
        return super.getPassengersRidingOffset() + 0.469;
    }

    public SoundEvent getAmbientSound() {
        return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.chicken.ambient"));
    }

    public void playStepSound(BlockPos pos, BlockState blockIn) {
        this.playSound((SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.chicken.step")), 0.15f, 1.0f);
    }

    public SoundEvent getHurtSound(DamageSource ds) {
        return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.chicken.hurt"));
    }

    public SoundEvent getDeathSound() {
        return (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.chicken.death"));
    }

    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.FALL)) {
            return false;
        }
        return super.hurt(source, amount);
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putString("Texture", this.getTexture());
        compound.putString("OriginTexture", (String)this.entityData.get(DATA_origin_texture));
        compound.putInt("DataEggLayTime", ((Integer)this.entityData.get(DATA_EggLayTime)).intValue());
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("Texture")) {
            this.setTexture(compound.getString("Texture"));
        }
        if (compound.contains("OriginTexture")) {
            String origin = compound.getString("OriginTexture");
            this.entityData.set(DATA_origin_texture, origin);
            this.setTexture(origin);
        }
        if (compound.contains("DataEggLayTime")) {
            this.entityData.set(DATA_EggLayTime, compound.getInt("DataEggLayTime"));
        }
    }

    public void baseTick() {
        super.baseTick();
        BresseChickenTickProcedure.execute((LevelAccessor)this.level(), this.getX(), this.getY(), this.getZ(), (Entity)this);
    }

    public AgeableMob getBreedOffspring(ServerLevel serverWorld, AgeableMob ageable) {
        BresseChickenEntity retval = (BresseChickenEntity)((EntityType)ManorsBountyModEntities.BRESSE_CHICKEN.get()).create((Level)serverWorld);
        if (retval != null) {
            retval.finalizeSpawn((ServerLevelAccessor)serverWorld, serverWorld.getCurrentDifficultyAt(retval.blockPosition()), MobSpawnType.BREEDING, null, null);
        }
        return retval;
    }

    public boolean isFood(ItemStack stack) {
        return stack.is(ItemTags.create((ResourceLocation)ResourceLocation.fromNamespaceAndPath("forge", "seeds")));
    }

    public void aiStep() {
        super.aiStep();
        this.updateSwingTime();
    }

    public static void init() {
        SpawnPlacements.register((EntityType)((EntityType)ManorsBountyModEntities.BRESSE_CHICKEN.get()), (SpawnPlacements.Type)SpawnPlacements.Type.ON_GROUND, (Heightmap.Types)Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, world, reason, pos, random) -> world.getBlockState(pos.below()).is(BlockTags.ANIMALS_SPAWNABLE_ON) && world.getRawBrightness(pos, 0) > 8);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.MAX_HEALTH, 6.0).add(Attributes.ARMOR, 0.0).add(Attributes.ATTACK_DAMAGE, 0.0).add(Attributes.FOLLOW_RANGE, 16.0);
    }

    private PlayState movementPredicate(AnimationState event) {
        if (this.animationprocedure.equals("empty")) {
            if ((event.isMoving() || !(event.getLimbSwingAmount() > -0.15f) || !(event.getLimbSwingAmount() < 0.15f)) && this.onGround()) {
                return event.setAndContinue(RawAnimation.begin().thenLoop("animation.bresse_chicken.ground_walk"));
            }
            if (!this.onGround()) {
                return event.setAndContinue(RawAnimation.begin().thenLoop("animation.bresse_chicken.air_flying"));
            }
            return event.setAndContinue(RawAnimation.begin().thenLoop("animation.bresse_chicken.ground_idle"));
        }
        return PlayState.STOP;
    }

    private PlayState procedurePredicate(AnimationState event) {
        if (!this.animationprocedure.equals("empty") && event.getController().getAnimationState() == AnimationController.State.STOPPED || !this.animationprocedure.equals(this.prevAnim) && !this.animationprocedure.equals("empty")) {
            if (!this.animationprocedure.equals(this.prevAnim)) {
                event.getController().forceAnimationReset();
            }
            event.getController().setAnimation(RawAnimation.begin().thenPlay(this.animationprocedure));
            if (event.getController().getAnimationState() == AnimationController.State.STOPPED) {
                this.animationprocedure = "empty";
                event.getController().forceAnimationReset();
            }
        } else if (this.animationprocedure.equals("empty")) {
            this.prevAnim = "empty";
            return PlayState.STOP;
        }
        this.prevAnim = this.animationprocedure;
        return PlayState.CONTINUE;
    }

    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime == 20) {
            this.remove(Entity.RemovalReason.KILLED);
            this.dropExperience();
        }
    }

    public String getSyncedAnimation() {
        return (String)this.entityData.get(ANIMATION);
    }

    public void setAnimation(String animation) {
        this.entityData.set(ANIMATION, animation);
    }

    public void registerControllers(AnimatableManager.ControllerRegistrar data) {
        data.add(new AnimationController[]{new AnimationController((GeoAnimatable)this, "movement", 4, this::movementPredicate)});
        data.add(new AnimationController[]{new AnimationController((GeoAnimatable)this, "procedure", 4, this::procedurePredicate)});
    }

    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public static class FindNearestNestGoal
    extends Goal {
        private final BresseChickenEntity chicken;
        private BlockPos targetNest;
        private final double speed;
        private int searchCooldown = 0;
        private static final int SEARCH_RANGE = 16;

        public FindNearestNestGoal(BresseChickenEntity chicken, double speed) {
            this.chicken = chicken;
            this.speed = speed;
        }

        public boolean canUse() {
            if (this.chicken.isBaby()) {
                return false;
            }
            int eggTime = (Integer)this.chicken.entityData.get(DATA_EggLayTime);
            if (eggTime > 2700 || eggTime <= 0) {
                return false;
            }
            if (this.chicken.nestSearchTimer > 0) {
                --this.chicken.nestSearchTimer;
                return false;
            }
            if (this.searchCooldown > 0) {
                --this.searchCooldown;
                return false;
            }
            BlockPos below = this.chicken.blockPosition().below();
            if (this.chicken.level().getBlockState(below).is((Block)BlocksPart5.HAY_NEST.get())) {
                return false;
            }
            this.targetNest = this.findNearestNest();
            if (this.targetNest != null) {
                this.searchCooldown = 20;
                this.chicken.nestSearchTimer = 60;
                return true;
            }
            return false;
        }

        public boolean canContinueToUse() {
            if (this.targetNest == null || (Integer)this.chicken.entityData.get(DATA_EggLayTime) <= 0) {
                return false;
            }
            if (!this.chicken.level().getBlockState(this.targetNest).is((Block)BlocksPart5.HAY_NEST.get())) {
                return false;
            }
            return !this.chicken.isBaby();
        }

        public void start() {
            this.moveToNest();
        }

        public void tick() {
            if ((Integer)this.chicken.entityData.get(DATA_EggLayTime) <= 0) {
                this.stop();
                return;
            }
            if (this.targetNest == null || !this.chicken.level().getBlockState(this.targetNest).is((Block)BlocksPart5.HAY_NEST.get())) {
                this.stop();
                return;
            }
            double dist = this.chicken.distanceToSqr((double)this.targetNest.getX() + 0.5, this.targetNest.getY(), (double)this.targetNest.getZ() + 0.5);
            if (dist < 1.0) {
                this.teleportAndForceLay();
                this.stop();
            } else {
                this.moveToNest();
            }
        }

        private void moveToNest() {
            this.chicken.getNavigation().moveTo((double)this.targetNest.getX() + 0.5, (double)this.targetNest.getY(), (double)this.targetNest.getZ() + 0.5, this.speed);
        }

        private void teleportAndForceLay() {
            double tx = (double)this.targetNest.getX() + 0.5;
            double ty = (double)this.targetNest.getY() + 0.25;
            double tz = (double)this.targetNest.getZ() + 0.5;
            this.chicken.teleportTo(tx, ty, tz);
            this.chicken.entityData.set(DATA_EggLayTime, 10);
            if (!this.chicken.level().isClientSide()) {
                Level world = this.chicken.level();
                BlockPos pos = this.targetNest;
                BlockEntity be = world.getBlockEntity(pos);
                BlockState state = world.getBlockState(pos);
                if (be != null) {
                    be.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(handler -> {
                        for (int i = 3; i <= 5; ++i) {
                            if (i >= handler.getSlots() || !handler.getStackInSlot(i).isEmpty() || !(handler instanceof IItemHandlerModifiable)) continue;
                            IItemHandlerModifiable modHandler = (IItemHandlerModifiable)handler;
                            modHandler.setStackInSlot(i, new ItemStack((ItemLike)Items.FEATHER));
                        }
                    });
                    BresseChickenTickProcedure.execute((LevelAccessor)world, this.chicken.getX(), this.chicken.getY(), this.chicken.getZ(), (Entity)this.chicken);
                    be.setChanged();
                    if (world instanceof ServerLevel) {
                        ServerLevel serverLevel = (ServerLevel)world;
                        serverLevel.sendBlockUpdated(pos, state, state, 3);
                    }
                }
            }
        }

        public void stop() {
            this.chicken.getNavigation().stop();
            this.targetNest = null;
        }

        private BlockPos findNearestNest() {
            BlockPos entityPos = this.chicken.blockPosition();
            BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
            BlockPos closest = null;
            double closestDist = Double.MAX_VALUE;
            for (int dx = -16; dx <= 16; ++dx) {
                for (int dz = -16; dz <= 16; ++dz) {
                    if ((double)(dx * dx + dz * dz) > closestDist) continue;
                    for (int dy = -4; dy <= 4; ++dy) {
                        double dist;
                        mutable.set(entityPos.getX() + dx, entityPos.getY() + dy, entityPos.getZ() + dz);
                        if (!this.chicken.level().getBlockState((BlockPos)mutable).is((Block)BlocksPart5.HAY_NEST.get()) || this.isNestFull(this.chicken.level(), (BlockPos)mutable) || !((dist = this.chicken.distanceToSqr((double)mutable.getX() + 0.5, mutable.getY() + 1, (double)mutable.getZ() + 0.5)) < closestDist)) continue;
                        closestDist = dist;
                        closest = mutable.immutable();
                        if (!(closestDist <= 4.0)) continue;
                        return closest;
                    }
                }
            }
            return closest;
        }

        private boolean isNestFull(Level world, BlockPos pos) {
            BlockEntity be = world.getBlockEntity(pos);
            if (be == null) {
                return true;
            }
            return be.getCapability(ForgeCapabilities.ITEM_HANDLER, null).map(handler -> {
                for (int i = 0; i < 3; ++i) {
                    if (!handler.getStackInSlot(i).isEmpty()) continue;
                    return false;
                }
                return true;
            }).orElse(true);
        }
    }
}

