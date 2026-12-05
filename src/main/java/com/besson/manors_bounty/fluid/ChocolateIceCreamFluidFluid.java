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

public abstract class ChocolateIceCreamFluidFluid
extends ForgeFlowingFluid {
    public static final ForgeFlowingFluid.Properties PROPERTIES = new ForgeFlowingFluid.Properties(() -> (FluidType)ManorsBountyModFluidTypes.CHOCOLATE_ICE_CREAM_FLUID_TYPE.get(), () -> (Fluid)ManorsBountyModFluids.CHOCOLATE_ICE_CREAM_FLUID.get(), () -> (Fluid)ManorsBountyModFluids.FLOWING_CHOCOLATE_ICE_CREAM_FLUID.get()).explosionResistance(100.0f).tickRate(30).levelDecreasePerBlock(2).slopeFindDistance(1).bucket(() -> (Item)ItemsFood.CHOCOLATE_ICE_CREAM_FLUID_BUCKET.get()).block(() -> (LiquidBlock)BlocksPart1.CHOCOLATE_ICE_CREAM_FLUID.get());

    private ChocolateIceCreamFluidFluid() {
        super(PROPERTIES);
    }

    public static class Flowing
    extends ChocolateIceCreamFluidFluid {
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
    extends ChocolateIceCreamFluidFluid {
        public int getAmount(FluidState state) {
            return 8;
        }

        public boolean isSource(FluidState state) {
            return true;
        }
    }
}

