package net.zhaiji.manorsbountymachine.datagen;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.zhaiji.manorsbountymachine.ManorsBountyMachine;
import net.zhaiji.manorsbountymachine.register.InitItem;

/**
 * 已停用：功能已并入 {@link com.besson.manors_bounty.datagen.MainItemModelProvider}
 * （同一个 modid 下不允许注册两个 ItemModelProvider）。
 * 保留此文件仅作历史参考，不再注册到 DataGenHandler。
 */
public class ItemModelProvider extends net.minecraftforge.client.model.generators.ItemModelProvider {
    public ItemModelProvider(PackOutput output,ExistingFileHelper existingFileHelper) {
        super(output, ManorsBountyMachine.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        InitItem.ITEM.getEntries().stream().map(RegistryObject::get).forEach(this::basicItem);
    }
}
