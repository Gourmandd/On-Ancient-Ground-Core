package net.gourmand.core.datagen.providers;


import com.eerussianguy.firmalife.common.blocks.FLFluids;
import com.eerussianguy.firmalife.common.util.ExtraFluid;
import com.simibubi.create.AllFluids;
import de.dafuqs.spectrum.registries.SpectrumFluids;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.fluids.SimpleFluid;
import net.dries007.tfc.common.fluids.TFCFluids;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.datagen.Accessors;
import net.gourmand.core.registry.CoreFluids;
import net.gourmand.core.registry.category.CoreMetals;
import net.gourmand.core.registry.category.CoreSimpleFluids;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackType;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import rbasamoyai.createbigcannons.index.CBCFluids;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class BuiltinFluidTags extends TagsProvider<Fluid> implements Accessors
{
    private final ExistingFileHelper.IResourceType resourceType;

    public BuiltinFluidTags(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup)
    {
        super(event.getGenerator().getPackOutput(), Registries.FLUID, lookup, AncientGroundCore.MOD_ID, event.getExistingFileHelper());
        this.resourceType = new ExistingFileHelper.ResourceType(PackType.SERVER_DATA, ".json", Registries.tagsDirPath(registryKey));
    }

    @Override
    protected void addTags(HolderLookup.Provider provider)
    {
        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            tag(TFCTags.Fluids.MOLTEN_METALS).add(getKey(metalType.getFluid()));
        }

        for (DyeColor color : DyeColor.values())
        {
            tag(CoreTags.Fluids.GLASS_MOLD_ACCEPTABLE).add(CoreFluids.COLORED_GLASS.get(color).source().getKey());
        }
        tag(CoreTags.Fluids.GLASS_MOLD_ACCEPTABLE).add(CoreFluids.CLEAR_GLASS.source().getKey());

        tag(TFCTags.Fluids.INGREDIENTS).add(getKey(CoreFluids.SIMPLE_FLUIDS.get(CoreSimpleFluids.GARUM).getSource()));

        tag(TFCTags.Fluids.USABLE_IN_BLUE_STEEL_BUCKET)
                .add(SpectrumFluids.MIDNIGHT_SOLUTION.getKey())
                .add(SpectrumFluids.DRAGONROT.getKey())
                .add(SpectrumFluids.LIQUID_CRYSTAL.getKey());

        tag(TFCTags.Fluids.USABLE_IN_RED_STEEL_BUCKET)
                .add(SpectrumFluids.MIDNIGHT_SOLUTION.getKey())
                .add(SpectrumFluids.DRAGONROT.getKey())
                .add(SpectrumFluids.LIQUID_CRYSTAL.getKey());

        tag(CoreTags.Fluids.WROUGHT_IRON_BUCKET_ACCEPTABLE)
                .addTag(TFCTags.Fluids.INGREDIENTS)
                .add(SpectrumFluids.LIQUID_CRYSTAL.getKey())
                .add(SpectrumFluids.MIDNIGHT_SOLUTION.getKey());

        tag(TFCTags.Fluids.DRINKABLES)
                .addTag(CoreTags.Fluids.CAUPONA_STEWS)
                .add(getKey(AllFluids.TEA.getSource()))
                .add(getKey(AllFluids.CHOCOLATE.getSource()))
                .add(getKey(AllFluids.HONEY.getSource()));

        tag(CoreTags.Fluids.FIRE_TOOL_MOLD_ACCEPTABLE)
                .addTag(TFCTags.Fluids.USABLE_IN_TOOL_HEAD_MOLD)
                .add(TFCFluids.METALS.get(Metal.STEEL).source().getKey())
                .add(TFCFluids.METALS.get(Metal.BLACK_STEEL).source().getKey())
                .add(TFCFluids.METALS.get(Metal.BLUE_STEEL).source().getKey())
                .add(TFCFluids.METALS.get(Metal.RED_STEEL).source().getKey());

        tag(CoreTags.Fluids.ALCOHOLS).addTag(TFCTags.Fluids.ALCOHOLS);

        tag(CoreTags.Fluids.MOLTEN_STEEL).replace().add(CBCFluids.MOLTEN_STEEL.getKey());
        tag(CoreTags.Fluids.MOLTEN_CAST_IRON).replace().add(CBCFluids.MOLTEN_CAST_IRON.getKey());
        tag(CoreTags.Fluids.MOLTEN_BRONZE).replace().add(CBCFluids.MOLTEN_BRONZE.getKey());
        tag(CoreTags.Fluids.COOKING_OILS)
                .add(FLFluids.EXTRA_FLUIDS.get(ExtraFluid.SOYBEAN_OIL).source().getKey())
                .add(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.OLIVE_OIL).source().getKey())
                .add(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.CANOLA_OIL).source().getKey());

        tag(CoreTags.Fluids.MILKS)
                .add(FLFluids.EXTRA_FLUIDS.get(ExtraFluid.COCONUT_MILK).source().getKey());
    }

    protected void add(Map<?, DeferredHolder<Fluid, Fluid>> map, List<TagKey<Fluid>> tags)
    {
        for (DeferredHolder<Fluid, Fluid> fluid : map.values())
        {
            for (TagKey<Fluid> tag : tags)
            {
                this.tag(tag).add(fluid.getKey());
            }
        }
    }

    protected ResourceKey<Fluid> getKey(Fluid fluid)
    {
        return fluid.builtInRegistryHolder().getKey();
    }
}
