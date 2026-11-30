package com.besson.manors_bounty.init;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import com.besson.manors_bounty.init.ManorsBountyModBlocks;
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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class ManorsBountyModBiomes {
    @SubscribeEvent
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        MinecraftServer server = event.getServer();
        Registry<LevelStem> levelStemTypeRegistry = server.registryAccess().registryOrThrow(Registries.LEVEL_STEM);
        Registry<Biome> biomeRegistry = server.registryAccess().registryOrThrow(Registries.BIOME);
        for (LevelStem levelStem : levelStemTypeRegistry.stream().toList()) {
            Holder<DimensionType> dimensionType = levelStem.type();
            if (!dimensionType.is(BuiltinDimensionTypes.OVERWORLD)) continue;
            ChunkGenerator chunkGenerator = levelStem.generator();
            BiomeSource biomeSource = chunkGenerator.getBiomeSource();
            if (biomeSource instanceof MultiNoiseBiomeSource) {
                MultiNoiseBiomeSource noiseSource = (MultiNoiseBiomeSource)biomeSource;
                ArrayList<Pair<Climate.ParameterPoint, Holder<Biome>>> parameters = new ArrayList<Pair<Climate.ParameterPoint, Holder<Biome>>>(noiseSource.parameters().values());
                ManorsBountyModBiomes.addParameterPoint(parameters, new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span((float)-0.8f, (float)-0.1f), Climate.Parameter.span((float)0.15f, (float)0.25f), Climate.Parameter.span((float)-0.35f, (float)0.1f), Climate.Parameter.span((float)0.55f, (float)1.0f), Climate.Parameter.point((float)0.0f), Climate.Parameter.span((float)-0.5f, (float)-0.3f), 0L), (Holder<Biome>)biomeRegistry.getHolderOrThrow(ResourceKey.create((ResourceKey)Registries.BIOME, (ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "violet_blue_plains")))));
                ManorsBountyModBiomes.addParameterPoint(parameters, new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span((float)-0.8f, (float)-0.1f), Climate.Parameter.span((float)0.15f, (float)0.25f), Climate.Parameter.span((float)-0.35f, (float)0.1f), Climate.Parameter.span((float)0.55f, (float)1.0f), Climate.Parameter.point((float)1.0f), Climate.Parameter.span((float)-0.5f, (float)-0.3f), 0L), (Holder<Biome>)biomeRegistry.getHolderOrThrow(ResourceKey.create((ResourceKey)Registries.BIOME, (ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "violet_blue_plains")))));
                ManorsBountyModBiomes.addParameterPoint(parameters, new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span((float)-0.25f, (float)0.52f), Climate.Parameter.span((float)0.12f, (float)1.0f), Climate.Parameter.span((float)-0.37f, (float)0.5f), Climate.Parameter.span((float)-0.78f, (float)0.68f), Climate.Parameter.point((float)0.0f), Climate.Parameter.span((float)-0.68f, (float)0.35f), 0L), (Holder<Biome>)biomeRegistry.getHolderOrThrow(ResourceKey.create((ResourceKey)Registries.BIOME, (ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "mediterranean_plain")))));
                ManorsBountyModBiomes.addParameterPoint(parameters, new Pair<>(new Climate.ParameterPoint(Climate.Parameter.span((float)-0.25f, (float)0.52f), Climate.Parameter.span((float)0.12f, (float)1.0f), Climate.Parameter.span((float)-0.37f, (float)0.5f), Climate.Parameter.span((float)-0.78f, (float)0.68f), Climate.Parameter.point((float)1.0f), Climate.Parameter.span((float)-0.68f, (float)0.35f), 0L), (Holder<Biome>)biomeRegistry.getHolderOrThrow(ResourceKey.create((ResourceKey)Registries.BIOME, (ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "mediterranean_plain")))));
                chunkGenerator.biomeSource = MultiNoiseBiomeSource.createFromList((Climate.ParameterList)new Climate.ParameterList(parameters));
                chunkGenerator.featuresPerStep = Suppliers.memoize(() -> FeatureSorter.buildFeaturesPerStep(List.copyOf(chunkGenerator.biomeSource.possibleBiomes()), biome -> ((BiomeGenerationSettings)chunkGenerator.generationSettingsGetter.apply(biome)).features(), true));
            }
            if (!(chunkGenerator instanceof NoiseBasedChunkGenerator)) continue;
            NoiseBasedChunkGenerator noiseGenerator = (NoiseBasedChunkGenerator)chunkGenerator;
            ((ManorsBountyModNoiseGeneratorSettings)(Object)noiseGenerator.settings.value()).setmanors_bountyDimensionTypeReference(dimensionType);
        }
    }

    public static SurfaceRules.RuleSource adaptSurfaceRule(SurfaceRules.RuleSource currentRuleSource, Holder<DimensionType> dimensionType) {
        if (dimensionType.is(BuiltinDimensionTypes.OVERWORLD)) {
            return ManorsBountyModBiomes.injectOverworldSurfaceRules(currentRuleSource);
        }
        return currentRuleSource;
    }

    private static SurfaceRules.RuleSource injectOverworldSurfaceRules(SurfaceRules.RuleSource currentRuleSource) {
        ArrayList customSurfaceRules = new ArrayList();
        customSurfaceRules.add(ManorsBountyModBiomes.preliminarySurfaceRule((ResourceKey<Biome>)ResourceKey.create((ResourceKey)Registries.BIOME, (ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "violet_blue_plains")), ((Block)ManorsBountyModBlocks.SNOWY_BLACK_DIRT.get()).defaultBlockState(), ((Block)ManorsBountyModBlocks.BLACK_DIRT.get()).defaultBlockState(), Blocks.MUD.defaultBlockState()));
        customSurfaceRules.add(ManorsBountyModBiomes.preliminarySurfaceRule((ResourceKey<Biome>)ResourceKey.create((ResourceKey)Registries.BIOME, (ResourceLocation)ResourceLocation.fromNamespaceAndPath("manors_bounty", "mediterranean_plain")), Blocks.GRASS_BLOCK.defaultBlockState(), Blocks.DIRT.defaultBlockState(), Blocks.SAND.defaultBlockState()));
        if (currentRuleSource instanceof SurfaceRules.SequenceRuleSource) {
            SurfaceRules.SequenceRuleSource sequenceRuleSource = (SurfaceRules.SequenceRuleSource)currentRuleSource;
            customSurfaceRules.addAll(sequenceRuleSource.sequence());
            return SurfaceRules.sequence((SurfaceRules.RuleSource[])((SurfaceRules.RuleSource[])customSurfaceRules.toArray(SurfaceRules.RuleSource[]::new)));
        }
        customSurfaceRules.add(currentRuleSource);
        return SurfaceRules.sequence((SurfaceRules.RuleSource[])((SurfaceRules.RuleSource[])customSurfaceRules.toArray(SurfaceRules.RuleSource[]::new)));
    }

    private static SurfaceRules.RuleSource preliminarySurfaceRule(ResourceKey<Biome> biomeKey, BlockState groundBlock, BlockState undergroundBlock, BlockState underwaterBlock) {
        return SurfaceRules.ifTrue((SurfaceRules.ConditionSource)SurfaceRules.isBiome((ResourceKey[])new ResourceKey[]{biomeKey}), (SurfaceRules.RuleSource)SurfaceRules.ifTrue((SurfaceRules.ConditionSource)SurfaceRules.abovePreliminarySurface(), (SurfaceRules.RuleSource)SurfaceRules.sequence((SurfaceRules.RuleSource[])new SurfaceRules.RuleSource[]{SurfaceRules.ifTrue((SurfaceRules.ConditionSource)SurfaceRules.stoneDepthCheck((int)0, (boolean)false, (int)0, (CaveSurface)CaveSurface.FLOOR), (SurfaceRules.RuleSource)SurfaceRules.sequence((SurfaceRules.RuleSource[])new SurfaceRules.RuleSource[]{SurfaceRules.ifTrue((SurfaceRules.ConditionSource)SurfaceRules.waterBlockCheck((int)-1, (int)0), (SurfaceRules.RuleSource)SurfaceRules.state((BlockState)groundBlock)), SurfaceRules.state((BlockState)underwaterBlock)})), SurfaceRules.ifTrue((SurfaceRules.ConditionSource)SurfaceRules.stoneDepthCheck((int)0, (boolean)true, (int)0, (CaveSurface)CaveSurface.FLOOR), (SurfaceRules.RuleSource)SurfaceRules.state((BlockState)undergroundBlock))})));
    }

    private static void addParameterPoint(List<Pair<Climate.ParameterPoint, Holder<Biome>>> parameters, Pair<Climate.ParameterPoint, Holder<Biome>> point) {
        if (!parameters.contains(point)) {
            parameters.add(point);
        }
    }

    public static interface ManorsBountyModNoiseGeneratorSettings {
        public void setmanors_bountyDimensionTypeReference(Holder<DimensionType> var1);
    }
}

