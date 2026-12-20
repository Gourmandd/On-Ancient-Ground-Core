package net.gourmand.core.datagen;

import com.klikli_dev.modonomicon.api.datagen.LanguageProviderCache;
import com.klikli_dev.modonomicon.api.datagen.NeoBookProvider;
import net.dries007.tfc.TerraFirmaCraft;
import net.dries007.tfc.world.settings.RockSettings;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.datagen.book.CoreMultiblockProvider;
import net.gourmand.core.datagen.book.guide.GuideBook;
import net.gourmand.core.datagen.providers.*;
import net.gourmand.core.datagen.providers.tags.*;
import net.gourmand.core.datagen.providers.tfcData.*;
import net.gourmand.core.datagen.recipes.create.*;
import net.gourmand.core.datagen.recipes.createAddition.ChargingRecipes;
import net.gourmand.core.datagen.recipes.createAddition.RollingRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

@SuppressWarnings("SameParameterValue")
public final class DataEntryPoint
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event)
    {
        final PackOutput output = event.getGenerator().getPackOutput();

        RegistrySetBuilder registrySetBuilder = new RegistrySetBuilder()
                .add(Registries.CONFIGURED_FEATURE, BuiltinConfiguredFeatures::bootstrap)
                .add(Registries.PLACED_FEATURE, BuiltinPlacedFeatures::bootstrap)
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, BuiltinBiomeModifiers::bootstrap)
                .add(RockSettings.KEY, BuiltinRockSettings::bootstrap);

        final var lookup = add(event, new DatapackBuiltinEntriesProvider(
                event.getGenerator().getPackOutput(),
                event.getLookupProvider(),
                registrySetBuilder,
                Set.of(AncientGroundCore.MOD_ID, "minecraft", TerraFirmaCraft.MOD_ID)
        )).getRegistryProvider();

        add(event, new BuiltinClimateRanges(output, lookup));
        add(event, new BuiltinDepositData(output, lookup));
        add(event, new BuiltinFoodData(output, lookup));
        add(event, new BuiltinBlockTags(event, lookup));
        add(event, new BuiltinFluidTags(event, lookup));
        add(event, new BuiltinItemTags(event, lookup));
        add(event, new BuiltinPlacedFeatureTags(event, lookup));
        add(event, new BuiltinBiomeTags(event, lookup));

        add(event, new BuiltinSupports(output, lookup));
        add(event, new BuiltinItemSizes(output, lookup));
        add(event, new BuiltinBlockStates(output, event.getExistingFileHelper()));
        add(event, new BuiltinItemModels(output, event.getExistingFileHelper()));

        final var fluidHeat = add(event, new BuiltinFluidHeats(output, lookup)).output();
        final var itemHeat = add(event, new BuiltinItemHeats(output, lookup));

        final var knappingTypes = add(event, new BuiltInKnappingTypes(output, lookup)).output();

        //Create
        add(event, new MixingRecipes(output, lookup));
        add(event, new CuttingRecipes(output, lookup));
        add(event, new FillingRecipes(output, lookup));
        add(event, new MillingRecipes(output, lookup));
        add(event, new PressingRecipes(output, lookup));
        add(event, new HauntingRecipes(output, lookup));
        add(event, new CrushingRecipes(output, lookup));
        add(event, new DeployingRecipes(output, lookup));
        add(event, new SplashingRecipes(output, lookup));
        add(event, new CompactingRecipes(output, lookup));
        add(event, new ItemApplicationRecipes(output, lookup));
        add(event, new SequencedAssemblyRecipes(output, lookup));

        //create additions
        add(event, new RollingRecipes(output, lookup));
        add(event, new ChargingRecipes(output, lookup));

        add(event, new BuiltinRecipes(output, lookup, CompletableFuture.allOf(fluidHeat, knappingTypes), itemHeat));

        addLoot(lookup, output, event, BuiltinBlockLootTables::new, LootContextParamSets.BLOCK);

        add(event, new FoundryConversionProvider(output, lookup));

        // book and lang.
        var enUsCache = new LanguageProviderCache("en_us");

        add(event, new CoreMultiblockProvider(output));
        add(event, NeoBookProvider.of(event, new GuideBook(enUsCache)));
        add(event, new CoreLanguageProvider(output, enUsCache));
    }

    private static <T extends DataProvider> T add(GatherDataEvent event, T provider)
    {
        return event.getGenerator().addProvider(true, provider);
    }

    private static void addLoot
    (
        CompletableFuture<HolderLookup.Provider> lookup,
        PackOutput output,
        GatherDataEvent event,
        Function<HolderLookup.Provider, LootTableSubProvider> provider,
        LootContextParamSet set
    )
    {
        add(event,
                new LootTableProvider(
                        output,
                        Collections.emptySet(),
                        List.of(
                                new LootTableProvider.SubProviderEntry(provider, set),
                                new LootTableProvider.SubProviderEntry(BuiltinDepositLootTables::new, LootContextParamSets.EMPTY)
                        ),
                        lookup
                )
        );
    }
}