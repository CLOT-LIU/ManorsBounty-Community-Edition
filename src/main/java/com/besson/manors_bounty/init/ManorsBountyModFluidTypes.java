package com.besson.manors_bounty.init;

import com.besson.manors_bounty.fluid.types.BlueberryIceCreamFluidFluidType;
import com.besson.manors_bounty.fluid.types.CakeLiquidFluidType;
import com.besson.manors_bounty.fluid.types.CherriesIceCreamFluidFluidType;
import com.besson.manors_bounty.fluid.types.ChocolateIceCreamFluidFluidType;
import com.besson.manors_bounty.fluid.types.HotSpringFluidType;
import com.besson.manors_bounty.fluid.types.JalapenoIceCreamFluidFluidType;
import com.besson.manors_bounty.fluid.types.OliveOilFluidType;
import com.besson.manors_bounty.fluid.types.StarfruitIceCreamFluidFluidType;
import com.besson.manors_bounty.fluid.types.VanillaIceCreamFluidFluidType;
import net.minecraft.resources.ResourceKey;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ManorsBountyModFluidTypes {
    public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create((ResourceKey)ForgeRegistries.Keys.FLUID_TYPES, (String)"manors_bounty");
    public static final RegistryObject<FluidType> VANILLA_ICE_CREAM_FLUID_TYPE = REGISTRY.register("vanilla_ice_cream_fluid", () -> new VanillaIceCreamFluidFluidType());
    public static final RegistryObject<FluidType> BLUEBERRY_ICE_CREAM_FLUID_TYPE = REGISTRY.register("blueberry_ice_cream_fluid", () -> new BlueberryIceCreamFluidFluidType());
    public static final RegistryObject<FluidType> CHERRIES_ICE_CREAM_FLUID_TYPE = REGISTRY.register("cherries_ice_cream_fluid", () -> new CherriesIceCreamFluidFluidType());
    public static final RegistryObject<FluidType> STARFRUIT_ICE_CREAM_FLUID_TYPE = REGISTRY.register("starfruit_ice_cream_fluid", () -> new StarfruitIceCreamFluidFluidType());
    public static final RegistryObject<FluidType> CHOCOLATE_ICE_CREAM_FLUID_TYPE = REGISTRY.register("chocolate_ice_cream_fluid", () -> new ChocolateIceCreamFluidFluidType());
    public static final RegistryObject<FluidType> JALAPENO_ICE_CREAM_FLUID_TYPE = REGISTRY.register("jalapeno_ice_cream_fluid", () -> new JalapenoIceCreamFluidFluidType());
    public static final RegistryObject<FluidType> OLIVE_OIL_TYPE = REGISTRY.register("olive_oil", () -> new OliveOilFluidType());
    public static final RegistryObject<FluidType> HOT_SPRING_TYPE = REGISTRY.register("hot_spring", () -> new HotSpringFluidType());
    public static final RegistryObject<FluidType> CAKE_LIQUID_TYPE = REGISTRY.register("cake_liquid", () -> new CakeLiquidFluidType());
}

