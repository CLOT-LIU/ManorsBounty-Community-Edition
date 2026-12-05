package com.besson.manors_bounty.fluid;

import com.besson.manors_bounty.init.ManorsBountyModBlocks;
import com.besson.manors_bounty.init.ManorsBountyModFluidTypes;
import com.besson.manors_bounty.init.ManorsBountyModFluids;
import com.besson.manors_bounty.init.ManorsBountyModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import com.besson.manors_bounty.init.ItemsFood;
import com.besson.manors_bounty.init.BlocksPart1;

public abstract class StarfruitIceCreamFluidFluid
extends ForgeFlowingFluid {
    public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> (FluidType)ManorsBountyModFluidTypes.STARFRUIT_ICE_CREAM_FLUID_TYPE.get(), () -> (Fluid)ManorsBountyModFluids.STARFRUIT_ICE_CREAM_FLUID.get(), () -> (Fluid)ManorsBountyModFluids.FLOWING_STARFRUIT_ICE_CREAM_FLUID.get()).explosionResistance(100.0f).tickRate(30).levelDecreasePerBlock(2).slopeFindDistance(1).bucket(() -> (Item)ItemsFood.STARFRUIT_ICE_CREAM_FLUID_BUCKET.get()).block(() -> (LiquidBlock)BlocksPart1.STARFRUIT_ICE_CREAM_FLUID.get());

    private StarfruitIceCreamFluidFluid() {
        super(PROPERTIES);
    }

    public static class Flowing
    extends StarfruitIceCreamFluidFluid {
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(new Property[]{LEVEL});
        }

        public int getAmount(FluidState state) {
            return (Integer)state.getValue((Property)LEVEL);
        }

        public boolean isSource(FluidState state) {
            return false;
        }
    }

    public static class Source
    extends StarfruitIceCreamFluidFluid {
        public int getAmount(FluidState state) {
            return 8;
        }

        public boolean isSource(FluidState state) {
            return true;
        }
    }
}

