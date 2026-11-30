package com.besson.manors_bounty.compat;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import com.besson.manors_bounty.configuration.CommonConfigConfiguration;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.FeatureSorter;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class BiomeConfigHandler {
    private static final ResourceKey<Biome> VIOLET_BLUE_PLAINS = ResourceKey.create((ResourceKey)Registries.BIOME, (ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "violet_blue_plains"));
    private static final ResourceKey<Biome> MEDITERRANEAN_PLAIN = ResourceKey.create((ResourceKey)Registries.BIOME, (ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "mediterranean_plain"));

    @SubscribeEvent(priority=EventPriority.LOW)
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        MinecraftServer server = event.getServer();
        Registry<Biome> biomeRegistry = server.registryAccess().registryOrThrow(Registries.BIOME);
        Registry<LevelStem> levelStemRegistry = server.registryAccess().registryOrThrow(Registries.LEVEL_STEM);
        ArrayList<ResourceKey<Biome>> biomesToRemove = new ArrayList<ResourceKey<Biome>>();
        if (!((Boolean)CommonConfigConfiguration.VIOLET_BLUE_PLAINS.get()).booleanValue()) {
            biomesToRemove.add(VIOLET_BLUE_PLAINS);
        }
        if (!((Boolean)CommonConfigConfiguration.MEDITERRANEAN_PLAIN.get()).booleanValue()) {
            biomesToRemove.add(MEDITERRANEAN_PLAIN);
        }
        if (biomesToRemove.isEmpty()) {
            return;
        }
        for (LevelStem levelStem : levelStemRegistry.stream().toList()) {
            ChunkGenerator chunkGenerator;
            BiomeSource biomeSource;
            if (!levelStem.type().is(BuiltinDimensionTypes.OVERWORLD) || !((biomeSource = (chunkGenerator = levelStem.generator()).getBiomeSource()) instanceof MultiNoiseBiomeSource)) continue;
            MultiNoiseBiomeSource noiseSource = (MultiNoiseBiomeSource)biomeSource;
            ArrayList<Pair<Climate.ParameterPoint, Holder<Biome>>> filtered = new ArrayList<Pair<Climate.ParameterPoint, Holder<Biome>>>();
            for (Pair<Climate.ParameterPoint, Holder<Biome>> entry : noiseSource.parameters().values()) {
                boolean shouldRemove = false;
                for (ResourceKey<Biome> resourceKey : biomesToRemove) {
                    if (!((Holder<Biome>)entry.getSecond()).is(resourceKey)) continue;
                    shouldRemove = true;
                    break;
                }
                if (shouldRemove) continue;
                filtered.add(entry);
            }
            chunkGenerator.biomeSource = MultiNoiseBiomeSource.createFromList((Climate.ParameterList)new Climate.ParameterList(filtered));
            chunkGenerator.featuresPerStep = Suppliers.memoize(() -> FeatureSorter.buildFeaturesPerStep(List.copyOf(chunkGenerator.biomeSource.possibleBiomes()), biome -> ((BiomeGenerationSettings)chunkGenerator.generationSettingsGetter.apply(biome)).features(), true));
        }
    }
}

