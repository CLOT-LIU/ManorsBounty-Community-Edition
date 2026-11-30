package com.besson.manors_bounty.lootmodifier;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.LootModifier;

public class FishLootModifierLootModifier
extends LootModifier {
    public static final Supplier<Codec<FishLootModifierLootModifier>> CODEC = Suppliers.memoize(() -> RecordCodecBuilder.create(inst -> FishLootModifierLootModifier.codecStart(inst).and(ResourceLocation.CODEC.fieldOf("table").forGetter((FishLootModifierLootModifier m) -> m.table)).apply(inst, FishLootModifierLootModifier::new)));
    private final ResourceLocation table;

    protected FishLootModifierLootModifier(LootItemCondition[] conditions, ResourceLocation table) {
        super(conditions);
        this.table = table;
    }

    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        LootTable extraTable = context.getLevel().getServer().getLootData().getLootTable(this.table);
        extraTable.getRandomItemsRaw(context, arg_0 -> generatedLoot.add(arg_0));
        return generatedLoot;
    }

    public Codec<FishLootModifierLootModifier> codec() {
        return CODEC.get();
    }
}

