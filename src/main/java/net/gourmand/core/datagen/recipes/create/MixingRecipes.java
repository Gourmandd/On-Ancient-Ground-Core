package net.gourmand.core.datagen.recipes.create;

import com.eerussianguy.firmalife.common.FLTags;
import com.eerussianguy.firmalife.common.blocks.FLFluids;
import com.eerussianguy.firmalife.common.items.FLFood;
import com.eerussianguy.firmalife.common.items.FLItems;
import com.eerussianguy.firmalife.common.items.Spice;
import com.eerussianguy.firmalife.common.util.ExtraFluid;
import com.google.common.collect.ImmutableMap;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.content.decoration.palettes.AllPaletteStoneTypes;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.soil.SoilBlockType;
import net.dries007.tfc.common.fluids.SimpleFluid;
import net.dries007.tfc.common.fluids.TFCFluids;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreFluids;
import net.gourmand.core.registry.category.CategoryUtil;
import net.gourmand.core.registry.category.CoreSimpleFluids;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.Tags;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class MixingRecipes extends MixingRecipeGen
{
    private static final Map<Food, Food> FLOUR_TO_DOUGH = ImmutableMap.<Food, Food>builder()
        .put(Food.BARLEY_FLOUR, Food.BARLEY_DOUGH)
        .put(Food.MAIZE_FLOUR, Food.MAIZE_DOUGH)
        .put(Food.WHEAT_FLOUR, Food.WHEAT_DOUGH)
        .put(Food.RYE_FLOUR, Food.RYE_DOUGH)
        .put(Food.RICE_FLOUR, Food.RICE_DOUGH)
        .put(Food.OAT_FLOUR, Food.OAT_DOUGH)
        .build();

    private static final Map<Food, FLFood> FLOUR_TO_FL_DOUGH = ImmutableMap.<Food, FLFood>builder()
        .put(Food.BARLEY_FLOUR, FLFood.BARLEY_DOUGH)
        .put(Food.MAIZE_FLOUR, FLFood.MAIZE_DOUGH)
        .put(Food.WHEAT_FLOUR, FLFood.WHEAT_DOUGH)
        .put(Food.RYE_FLOUR, FLFood.RYE_DOUGH)
        .put(Food.RICE_FLOUR, FLFood.RICE_DOUGH)
        .put(Food.OAT_FLOUR, FLFood.OAT_DOUGH)
        .build();

    public MixingRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries, AncientGroundCore.MOD_ID);
        mixingRecipes();
    }

    public void mixingRecipes()
    {
        //region Modpack
        create("shale_clay_slurry", b -> b
                .require(SpectrumBlocks.SHALE_CLAY)
                .require(Fluids.WATER, 1000)
                .output(0.5f, TFCBlocks.ROCK_BLOCKS.get(Rock.SHALE).get(Rock.BlockType.LOOSE))
                .output(CoreFluids.SIMPLE_FLUIDS.get(CoreSimpleFluids.SHALE_CLAY_SLURRY).getSource(), 1000)
        );

        create("filtered_shale_clay_slurry", b -> b
                .require(TFCItems.JUTE_NET)
                .require(CoreFluids.SIMPLE_FLUIDS.get(CoreSimpleFluids.SHALE_CLAY_SLURRY).getSource(), 1000)
                .output(TFCItems.DIRTY_JUTE_NET)
                .output(CoreFluids.SIMPLE_FLUIDS.get(CoreSimpleFluids.FILTERED_SHALE_CLAY_SLURRY).getSource(), 1000)
        );

        create("heating_filtered_shale_clay_slurry", b -> b
                .require(CoreFluids.SIMPLE_FLUIDS.get(CoreSimpleFluids.FILTERED_SHALE_CLAY_SLURRY).getSource(), 1000)
                .output(0.2f, TFCItems.POWDERS.get(Powder.KAOLINITE))
                .output(0.1f, TFCItems.POWDERS.get(Powder.KAOLINITE))
                .output(0.2f, TFCItems.POWDERS.get(Powder.FLUX))
                .output(0.2f, TFCItems.ORE_POWDERS.get(Ore.MALACHITE))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("asurine", b -> b
                .require(AllItems.CRUSHED_ZINC)
                .require(Tags.Items.COBBLESTONES_NORMAL)
                .output(AllPaletteStoneTypes.ASURINE.baseBlock.get())
                .requiresHeat(HeatCondition.HEATED)
        );

        create("veridium", b -> b
                .require(AllItems.CRUSHED_COPPER)
                .require(Tags.Items.COBBLESTONES_NORMAL)
                .output(AllPaletteStoneTypes.VERIDIUM.baseBlock.get())
                .requiresHeat(HeatCondition.HEATED)
        );

        create("crimsite", b -> b
                .require(AllItems.CRUSHED_IRON)
                .require(Tags.Items.COBBLESTONES_NORMAL)
                .output(AllPaletteStoneTypes.CRIMSITE.baseBlock.get())
                .requiresHeat(HeatCondition.HEATED)
        );
        //endregion

        //region TFC
        create("soda_ash_seaweed", b -> b
                .require(TFCItems.FOOD.get(Food.DRIED_SEAWEED))
                .output(TFCItems.POWDERS.get(Powder.SODA_ASH), 3)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("soda_ash_kelp", b -> b
                .require(TFCItems.FOOD.get(Food.DRIED_KELP))
                .output(TFCItems.POWDERS.get(Powder.SODA_ASH), 3)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("mortar", b -> b
                .require(ItemTags.SAND)
                .require(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.LIMEWATER).getSource(), 100)
                .output(TFCItems.MORTAR, 16)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("lye", b -> b
                .require(TFCItems.POWDERS.get(Powder.WOOD_ASH))
                .require(Fluids.WATER, 200)
                .output(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.LYE).getSource(), 200)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("limewater_lime", b -> b
                .require(TFCItems.POWDERS.get(Powder.LIME))
                .require(Fluids.WATER, 500)
                .output(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.LIMEWATER).getSource(), 500)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("limewater_flux", b -> b
                .require(TFCItems.POWDERS.get(Powder.FLUX))
                .require(Fluids.WATER, 500)
                .output(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.LIMEWATER).getSource(), 500)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("lime", b -> b
                .require(TFCItems.POWDERS.get(Powder.FLUX))
                .output(TFCItems.POWDERS.get(Powder.LIME))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("kaolinite", b -> b
                .require(TFCItems.KAOLIN_CLAY)
                .output(0.5f, TFCItems.POWDERS.get(Powder.KAOLINITE))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("glue", b -> b
                .require(Items.BONE_MEAL)
                .require(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.LIMEWATER).getSource(), 500)
                .output(TFCItems.GLUE)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("tallow", b -> b
                .require(TFCItems.BLUBBER)
                .require(Fluids.WATER, 200)
                .output(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.TALLOW).getSource(), 200)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("salt_water", b -> b
                .require(TFCItems.POWDERS.get(Powder.SALT))
                .require(Fluids.WATER, 100)
                .output(TFCFluids.SALT_WATER.getSource(), 100)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("rice", b -> b
                .require(TFCItems.FOOD.get(Food.RICE_GRAIN))
                .require(Fluids.WATER, 100)
                .output(TFCItems.FOOD.get(Food.COOKED_RICE))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("olive_oil_water", b -> b
                .require(TFCItems.OLIVE_PASTE)
                .require(Fluids.WATER, 200)
                .output(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.OLIVE_OIL_WATER).getSource(), 200)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("egg", b -> b
                .require(Items.EGG)
                .require(Fluids.WATER, 100)
                .output(TFCItems.FOOD.get(Food.BOILED_EGG))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("sugar_from_beets", b -> b
                .require(TFCItems.FOOD.get(Food.BEET))
                .require(TFCItems.FOOD.get(Food.BEET))
                .require(Fluids.WATER, 1000)
                .output(Items.SUGAR)
                .requiresHeat(HeatCondition.HEATED)
        );

        for (DyeColor dyeColor : DyeColor.values())
        {
            create("dye/" + dyeColor.getSerializedName(), b -> b
                .require(Fluids.WATER, 1000)
                .require(CategoryUtil.Color.TO_DYE.get(dyeColor))
                .output(TFCFluids.COLORED_FLUIDS.get(dyeColor).getSource(), 1000)
                .requiresHeat(HeatCondition.HEATED)
            );
        }

        for (SoilBlockType.Variant soilType : SoilBlockType.Variant.values())
        {
            create("mud/" + soilType.name().toLowerCase(Locale.ROOT), b -> b
                .require(Fluids.WATER, 1000)
                .require(soilType.getBlock(SoilBlockType.DIRT).get())
                .output(soilType.getBlock(SoilBlockType.MUD).get())
            );
        }

        for (Food foodType : FLOUR_TO_DOUGH.keySet())
        {
            create("dough/flatbread/" + foodType.getSerializedName().replace("_flour", ""), b -> b
                .require(Fluids.WATER, 100)
                .require(TFCItems.FOOD.get(foodType))
                .output(TFCItems.FOOD.get(FLOUR_TO_DOUGH.get(foodType)))
            );
        }
        //endregion

        //region FirmaLife

        for (Food foodType : FLOUR_TO_FL_DOUGH.keySet())
        {
            create("dough/bread/" + foodType.getSerializedName().replace("_flour", ""), b -> b
                .require(FLFluids.EXTRA_FLUIDS.get(ExtraFluid.YEAST_STARTER).getSource(), 1000)
                .require(TFCTags.Items.SWEETENERS)
                .require(TFCItems.FOOD.get(foodType))
                .output(FLItems.FOODS.get(FLOUR_TO_FL_DOUGH.get(foodType)), 4)
            );
        }

        create("tomato_sauce_from_cube", b -> b
                .require(FLItems.FOODS.get(FLFood.TOMATO_SAUCE_MIX))
                .require(Fluids.WATER, 100)
                .output(FLItems.FOODS.get(FLFood.TOMATO_SAUCE))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("tomato_sauce", b -> b
                .require(TFCItems.POWDERS.get(Powder.SALT))
                .require(TFCItems.FOOD.get(Food.TOMATO))
                .require(TFCItems.FOOD.get(Food.GARLIC))
                .require(Fluids.WATER, 100)
                .output(FLItems.FOODS.get(FLFood.TOMATO_SAUCE), 5)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("soy_mixture", b -> b
                .require(TFCItems.POWDERS.get(Powder.SALT))
                .require(TFCItems.FOOD.get(Food.SOYBEAN))
                .require(Fluids.WATER, 100)
                .output(FLItems.FOODS.get(FLFood.SOY_MIXTURE), 2)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("cured_maize", b -> b
                .require(TFCItems.FOOD.get(Food.MAIZE_GRAIN))
                .require(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.LIMEWATER).getSource(), 100)
                .output(FLItems.FOODS.get(FLFood.CURED_MAIZE))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("cocoa_butter", b -> b
                .require(FLItems.FOODS.get(FLFood.ROASTED_COCOA_BEANS))
                .output(FLItems.FOODS.get(FLFood.COCOA_BUTTER), 2)
                .requiresHeat(HeatCondition.HEATED)
        );

        create("white_chocolate_blend", b -> b
                .require(TFCTags.Items.SWEETENERS)
                .require(CoreTags.Fluids.MILKS, 100)
                .require(FLItems.FOODS.get(FLFood.COCOA_BUTTER))
                .require(FLItems.FOODS.get(FLFood.COCOA_BUTTER))
                .output(FLItems.FOODS.get(FLFood.WHITE_CHOCOLATE_BLEND))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("milk_chocolate_blend", b -> b
                .require(TFCTags.Items.SWEETENERS)
                .require(CoreTags.Fluids.MILKS, 100)
                .require(FLItems.FOODS.get(FLFood.COCOA_BUTTER))
                .require(FLItems.FOODS.get(FLFood.COCOA_POWDER))
                .output(FLItems.FOODS.get(FLFood.MILK_CHOCOLATE_BLEND))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("dark_chocolate_blend", b -> b
                .require(TFCTags.Items.SWEETENERS)
                .require(CoreTags.Fluids.MILKS, 100)
                .require(FLItems.FOODS.get(FLFood.COCOA_POWDER))
                .require(FLItems.FOODS.get(FLFood.COCOA_POWDER))
                .output(FLItems.FOODS.get(FLFood.DARK_CHOCOLATE_BLEND))
                .requiresHeat(HeatCondition.HEATED)
        );

        create("vanilla_ice_cream", b -> b
                .require(TFCTags.Items.SWEETENERS)
                .require(FLFluids.EXTRA_FLUIDS.get(ExtraFluid.CREAM).getSource(), 1000)
                .require(FLItems.ICE_SHAVINGS)
                .require(FLItems.SPICES.get(Spice.VANILLA))
                .output(FLItems.FOODS.get(FLFood.VANILLA_ICE_CREAM))
        );

        create("strawberry_ice_cream", b -> b
                .require(FLItems.FOODS.get(FLFood.VANILLA_ICE_CREAM))
                .require(TFCItems.FOOD.get(Food.STRAWBERRY))
                .require(TFCItems.FOOD.get(Food.STRAWBERRY))
                .output(FLItems.FOODS.get(FLFood.STRAWBERRY_ICE_CREAM))
        );

        create("chocolate_ice_cream", b -> b
                .require(FLItems.FOODS.get(FLFood.VANILLA_ICE_CREAM))
                .require(FLFluids.EXTRA_FLUIDS.get(ExtraFluid.CHOCOLATE).getSource(), 1000)
                .output(FLItems.FOODS.get(FLFood.CHOCOLATE_ICE_CREAM))
        );

        create("pizza_dough", b -> b
                .require(TFCFluids.SIMPLE_FLUIDS.get(SimpleFluid.OLIVE_OIL).getSource(), 1000)
                .require(TFCItems.POWDERS.get(Powder.SALT))
                .require(FLItems.SPICES.get(Spice.BASIL_LEAVES))
                .require(CoreTags.Items.FOODS_DOUGH)
                .output(FLItems.FOODS.get(FLFood.PIZZA_DOUGH), 4)
        );

        create("pie_dough", b -> b
                .require(Fluids.WATER, 1000)
                .require(TFCTags.Items.SWEETENERS)
                .require(FLItems.FOODS.get(FLFood.BUTTER))
                .require(CoreTags.Items.FOODS_FLOUR)
                .output(FLItems.FOODS.get(FLFood.PIE_DOUGH), 4)
        );

        create("hardtack_dough", b -> b
                .require(Fluids.WATER, 1000)
                .require(TFCItems.POWDERS.get(Powder.SALT))
                .require(CoreTags.Items.FOODS_FLOUR)
                .output(FLItems.FOODS.get(FLFood.HARDTACK_DOUGH), 4)
        );

        create("cookie_dough", b -> b
                .require(Items.EGG)
                .require(FLItems.SPICES.get(Spice.VANILLA))
                .require(FLItems.FOODS.get(FLFood.BUTTER))
                .require(CoreTags.Items.FOODS_FLOUR)
                .require(TFCTags.Items.SWEETENERS)
                .output(FLItems.FOODS.get(FLFood.COOKIE_DOUGH), 4)
        );

        create("chocolate_chip_cookie_dough", b -> b
                .require(FLTags.Items.CHOCOLATE)
                .require(FLItems.FOODS.get(FLFood.COOKIE_DOUGH))
                .require(FLItems.FOODS.get(FLFood.COOKIE_DOUGH))
                .require(FLItems.FOODS.get(FLFood.COOKIE_DOUGH))
                .require(FLItems.FOODS.get(FLFood.COOKIE_DOUGH))
                .output(FLItems.FOODS.get(FLFood.CHOCOLATE_CHIP_COOKIE_DOUGH), 4)
        );

        create("butter", b -> b
                .require(FLFluids.EXTRA_FLUIDS.get(ExtraFluid.CREAM).getSource(), 1000)
                .require(TFCItems.POWDERS.get(Powder.SALT))
                .output(FLItems.FOODS.get(FLFood.BUTTER))
        );
        //endregion
    }
}
