package com.besson.manors_bounty.init;

import com.besson.manors_bounty.procedures.BlueberryNameCheckProcedure;
import com.besson.manors_bounty.procedures.TextureNumberCheck4Procedure;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

/**
 * 物品注册总入口。
 * 具体物品按类别分散在 ItemsBlock / ItemsPlain / ItemsFood / ItemsTool / ItemsOther 中，
 * 本类只保留注册表句柄、方块物品辅助方法与客户端属性绑定。
 */
public class ManorsBountyModItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create((IForgeRegistry) ForgeRegistries.ITEMS, (String) "manors_bounty");

    static {

        ItemsBlock.init();
        ItemsPlain.init();
        ItemsFood.init();
        ItemsTool.init();
        ItemsOther.init();
    }

    public static RegistryObject<Item> block(RegistryObject<Block> block) {
        return REGISTRY.register(block.getId().getPath(), () -> new BlockItem((Block) block.get(), new Item.Properties()));
    }

    public static RegistryObject<Item> doubleBlock(RegistryObject<Block> block) {
        return REGISTRY.register(block.getId().getPath(), () -> new DoubleHighBlockItem((Block) block.get(), new Item.Properties()));
    }

    @SubscribeEvent
    public static void clientLoad(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register((Item)((Item)ItemsPlain.BLUEBERRY.get()), (ResourceLocation)ResourceLocation.parse("manors_bounty:blueberry_name_blueberry_electric"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float)BlueberryNameCheckProcedure.execute(entity, itemStackToRender));
            ItemProperties.register((Item)((Item)ItemsFood.RAINBOW_CHOCOLATE_CANDIES.get()), (ResourceLocation)ResourceLocation.parse("manors_bounty:rainbow_chocolate_candies_texture_number"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float)TextureNumberCheck4Procedure.execute(itemStackToRender));
            ItemProperties.register((Item)((Item)ItemsFood.EYEBALL_JELLY.get()), (ResourceLocation)ResourceLocation.parse("manors_bounty:eyeball_jelly_texture_number"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float)TextureNumberCheck4Procedure.execute(itemStackToRender));
            ItemProperties.register((Item)((Item)ItemsFood.WRAPPED_CANDY.get()), (ResourceLocation)ResourceLocation.parse("manors_bounty:wrapped_candy_texture_number"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float)TextureNumberCheck4Procedure.execute(itemStackToRender));
        });
    }
}
