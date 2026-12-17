package net.gourmand.core.datagen.providers.tags;

import de.dafuqs.spectrum.registries.SpectrumBiomeKeys;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("SameParameterValue")
public class BuiltinBiomeTags extends TagsProvider<Biome>
{

    public BuiltinBiomeTags(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup)
    {
        super(event.getGenerator().getPackOutput(), Registries.BIOME, lookup, AncientGroundCore.MOD_ID, event.getExistingFileHelper());
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider)
    {
        tag(CoreTags.Biomes.IN_DEEPER_DOWN)
                .add(SpectrumBiomeKeys.BLACK_LANGAST)
                .add(SpectrumBiomeKeys.CRYSTAL_GARDENS)
                .add(SpectrumBiomeKeys.DEEP_BARRENS)
                .add(SpectrumBiomeKeys.DRAGONROT_SWAMP)
                .add(SpectrumBiomeKeys.DEEP_DRIPSTONE_CAVES)
                .add(SpectrumBiomeKeys.HOWLING_SPIRES)
                .add(SpectrumBiomeKeys.NOXSHROOM_FOREST)
                .add(SpectrumBiomeKeys.RAZOR_EDGE);
    }
}
