package net.gourmand.core.datagen.recipes.spectrum;

import architectspalette.core.registry.APBlocks;
import com.simibubi.create.AllItems;
import de.dafuqs.spectrum.SpectrumCommon;
import de.dafuqs.spectrum.api.item.GemstoneColor;
import de.dafuqs.spectrum.api.recipe.IngredientStack;
import de.dafuqs.spectrum.blocks.pedestal.BuiltinGemstoneColor;
import de.dafuqs.spectrum.recipe.pedestal.PedestalRecipe;
import de.dafuqs.spectrum.recipe.pedestal.PedestalRecipeTier;
import de.dafuqs.spectrum.recipe.pedestal.RawShapedPedestalRecipe;
import de.dafuqs.spectrum.recipe.pedestal.ShapedPedestalRecipe;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.dries007.tfc.common.blocks.crop.Crop;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CoreCrops;
import net.gourmand.core.registry.category.CoreMetals;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;
import org.violetmoon.quark.addons.oddities.module.BackpackModule;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@SuppressWarnings("SameParameterValue")
public interface PedestalRecipes extends Recipes
{
    default void pedestalRecipes()
    {
        generateTier1();
        generateTier2();
        generateTier3();
        generateTier4();
    }

    private void generateTier1()
    {
        simpleShaped(
            "copper_bulb",
            SpectrumCommon.locate("unlocks/blocks/shimmerstone_lights"),
            PedestalRecipeTier.BASIC,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'S', IngredientStack.ofItems(TFCItems.METAL_ITEMS.get(Metal.COPPER).get(Metal.ItemType.DOUBLE_SHEET).asItem()),
                    'B', IngredientStack.ofItems(SpectrumBlocks.SHIMMERSTONE_BLOCK.asItem())
                ),
                List.of(" S ", "SBS", " S ")
            ),
            Map.of(BuiltinGemstoneColor.YELLOW, 6),
            new ItemStack(Items.COPPER_BULB, 8),
            0.5f,
            80
        );

        simpleShaped(
            "lead_bulb",
            SpectrumCommon.locate("unlocks/blocks/shimmerstone_lights"),
            PedestalRecipeTier.BASIC,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'S', IngredientStack.ofItems(CoreItems.METAL_ITEMS.get(CoreMetals.MetalType.LEAD).get(Metal.ItemType.DOUBLE_SHEET).get()),
                    'B', IngredientStack.ofItems(SpectrumBlocks.SHIMMERSTONE_BLOCK.asItem())
                ),
                List.of(" S ", "SBS", " S ")
            ),
            Map.of(BuiltinGemstoneColor.YELLOW, 6),
            new ItemStack(CoreBlocks.LEAD_BULB_BLOCK.get(), 8),
            0.5f,
            80
        );

        simpleShaped(
            SpectrumCommon.locate("unlocks/blocks/shimmerstone_lights"),
            PedestalRecipeTier.BASIC,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'R', IngredientStack.ofItems(Items.REDSTONE),
                    'B', IngredientStack.ofItems(SpectrumBlocks.SHIMMERSTONE_BLOCK.asItem()),
                    'G', IngredientStack.ofTag(CoreTags.Items.GLASS_PANES_CHEAP)
                ),
                List.of("GRG", "RBR", "GRG")
            ),
            Map.of(BuiltinGemstoneColor.YELLOW, 8),
            new ItemStack(Items.REDSTONE_LAMP, 2),
            1f,
            80
        );

        simpleShaped(
            SpectrumCommon.locate("unlocks/blocks/ender_glass"),
            PedestalRecipeTier.BASIC,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'E', IngredientStack.ofItems(SpectrumBlocks.RADIATING_ENDER.asItem()),
                    'G', IngredientStack.ofItems(Items.OBSIDIAN)
                ),
                List.of("GGG", "GEG", "GGG")
            ),
            Map.of(BuiltinGemstoneColor.MAGENTA, 4),
            new ItemStack(Items.ENDER_CHEST, 1),
            0.5f,
            80
        );

        simpleShaped(
            SpectrumCommon.locate("collect_vegetal"),
            PedestalRecipeTier.BASIC,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'B', IngredientStack.ofItems(Items.BONE_MEAL),
                    'V', IngredientStack.ofItems(SpectrumItems.VEGETAL.asItem()),
                    'F', IngredientStack.ofTag(ItemTags.FLOWERS)
                ),
                List.of("VBV", "BFB", "VBV")
            ),
            Map.of(
                BuiltinGemstoneColor.CYAN, 4,
                BuiltinGemstoneColor.MAGENTA, 4
            ),
            new ItemStack(AllItems.TREE_FERTILIZER.asItem(), 6),
            1f,
            120
        );

        simpleShaped(
            SpectrumCommon.locate("collect_vegetal"),
            PedestalRecipeTier.BASIC,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'G', IngredientStack.ofItems(TFCItems.METAL_ITEMS.get(Metal.ROSE_GOLD).get(Metal.ItemType.INGOT).asItem()),
                    'M', IngredientStack.ofItems(TFCItems.CROP_SEEDS.get(Crop.GARLIC).asItem()),
                    'V', IngredientStack.ofItems(SpectrumItems.VEGETAL.asItem())
                ),
                List.of("VGV", "GMG", "VGV")
            ),
            Map.of(
                BuiltinGemstoneColor.YELLOW, 4,
                BuiltinGemstoneColor.MAGENTA, 4
            ),
            new ItemStack(CoreItems.CROP_SEEDS.get(CoreCrops.WART)),
            5f,
            200
        );
    }

    private void generateTier2()
    {
        simpleShaped(
            SpectrumCommon.locate("build_basic_pedestal_structure"),
            PedestalRecipeTier.SIMPLE,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'G', IngredientStack.ofItems(TFCItems.METAL_ITEMS.get(Metal.GOLD).get(Metal.ItemType.INGOT).asItem()),
                    'A', IngredientStack.ofTag(CoreTags.Items.FOODS_FRUIT_APPLES)
                ),
                List.of("GGG", "GAG", "GGG")
            ),
            Map.of(
                BuiltinGemstoneColor.YELLOW, 8
            ),
            new ItemStack(Items.GOLDEN_APPLE),
            2f,
            240
        );

        simpleShaped(
            SpectrumCommon.locate("build_basic_pedestal_structure"),
            PedestalRecipeTier.SIMPLE,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'G', IngredientStack.ofItems(TFCItems.METAL_ITEMS.get(Metal.GOLD).get(Metal.ItemType.INGOT).asItem()),
                    'C', IngredientStack.ofItems(TFCItems.FOOD.get(Food.CARROT).get())
                ),
                List.of("GGG", "GCG", "GGG")
            ),
            Map.of(
                BuiltinGemstoneColor.YELLOW, 8
            ),
            new ItemStack(Items.GOLDEN_CARROT),
            2f,
            240
        );
    }

    private void generateTier3()
    {
        simpleShaped(
            SpectrumCommon.locate("midgame/collect_azurite"),
            PedestalRecipeTier.ADVANCED,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'A', IngredientStack.ofItems(SpectrumItems.RAW_AZURITE.asItem()),
                    'C', IngredientStack.ofItems(SpectrumItems.VEGETAL.asItem())
                ),
                List.of("CAC", "ACA", "CAC")
            ),
            Map.of(
                BuiltinGemstoneColor.CYAN, 4,
                BuiltinGemstoneColor.YELLOW, 4
            ),
            new ItemStack(Items.SPONGE),
            1f,
            480
        );

        simpleShaped(
            SpectrumCommon.locate("midgame/collect_midnight_chip"),
            PedestalRecipeTier.ADVANCED,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'V', IngredientStack.ofItems(SpectrumItems.VEGETAL.asItem()),
                    'N', IngredientStack.ofItems(SpectrumItems.BOTTLE_OF_FAILING.asItem()),
                    'G', IngredientStack.ofItems(TFCItems.METAL_ITEMS.get(Metal.ROSE_GOLD).get(Metal.ItemType.INGOT).asItem()),
                    'E', IngredientStack.ofItems(TFCItems.GEMS.get(Ore.EMERALD).asItem()),
                    'C', IngredientStack.ofItems(SpectrumItems.MIDNIGHT_CHIP.asItem())
                ),
                List.of("VGV", "ENE", "GCG")
            ),
            Map.of(
                BuiltinGemstoneColor.CYAN, 4,
                BuiltinGemstoneColor.YELLOW, 4,
                BuiltinGemstoneColor.BLACK, 4
            ),
            new ItemStack(Items.TOTEM_OF_UNDYING),
            2f,
            1200
        );
    }

    private void generateTier4()
    {
        simpleShaped(
            SpectrumCommon.locate("hidden/collect_paltaeria_gem"),
            PedestalRecipeTier.COMPLEX,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'R', IngredientStack.ofItems(TFCItems.METAL_ITEMS.get(Metal.RED_STEEL).get(Metal.ItemType.DOUBLE_SHEET).asItem()),
                    'B', IngredientStack.ofItems(TFCItems.METAL_ITEMS.get(Metal.BLUE_STEEL).get(Metal.ItemType.DOUBLE_SHEET).asItem()),
                    'P', IngredientStack.ofItems(SpectrumItems.PALTAERIA_GEM.asItem()),
                    'L', IngredientStack.ofItems(Items.LEATHER)
                ),
                List.of("LPL", "RPR", "BLB")
            ),
            Map.of(
                BuiltinGemstoneColor.CYAN, 16,
                BuiltinGemstoneColor.MAGENTA, 16,
                BuiltinGemstoneColor.YELLOW, 16,
                BuiltinGemstoneColor.BLACK, 16,
                BuiltinGemstoneColor.WHITE, 16
            ),
            new ItemStack(BackpackModule.backpack),
            20f,
            2400
        );

        simpleShaped(
            SpectrumCommon.locate("hidden/collect_paltaeria_gem"),
            PedestalRecipeTier.COMPLEX,
            RawShapedPedestalRecipe.create(
                Map.of(
                    'P', IngredientStack.ofItems(SpectrumItems.PALTAERIA_GEM.asItem()),
                    'B', IngredientStack.ofItems(TFCItems.BRICKS.get(Rock.BASALT).asItem()),
                    'S', IngredientStack.ofItems(SpectrumItems.SHIMMERSTONE_GEM.asItem())
                ),
                List.of("BSB", "SPS", "BSB")
            ),
            Map.of(
                BuiltinGemstoneColor.YELLOW, 4,
                BuiltinGemstoneColor.WHITE, 6
            ),
            new ItemStack(APBlocks.SUNSTONE.get(), 32),
            1f,
            400
        );
    }

    private void simpleShaped
    (
        ResourceLocation requiredAdvancement,
        PedestalRecipeTier tier,
        RawShapedPedestalRecipe rawShapedRecipe,
        Map<GemstoneColor, Integer> gemstonePowderInputs,
        ItemStack output,
        float experience,
        int craftingTime
    )
    {
        shaped(
            "tier" + (tier.ordinal() + 1) + "/" + nameOf(output.getItem()),
            requiredAdvancement,
            null,
            List.of(),
            tier,
            rawShapedRecipe,
            gemstonePowderInputs,
            output,
            experience,
            craftingTime,
            true,
            true
        );
    }

    private void simpleShaped
    (
        String name,
        ResourceLocation requiredAdvancement,
        PedestalRecipeTier tier,
        RawShapedPedestalRecipe rawShapedRecipe,
        Map<GemstoneColor, Integer> gemstonePowderInputs,
        ItemStack output,
        float experience,
        int craftingTime
    )
    {
        shaped(
            "tier" + (tier.ordinal() + 1) + "/" + name,
            requiredAdvancement,
            null,
            List.of(),
            tier,
            rawShapedRecipe,
            gemstonePowderInputs,
            output,
            experience,
            craftingTime,
            true,
            true
        );
    }

    private void shaped
    (
        String name,
        @Nullable ResourceLocation requiredAdvancement,
        @Nullable ResourceLocation revealSecretAdvancement,
        List<ItemStack> additionalResults,
        PedestalRecipeTier tier,
        RawShapedPedestalRecipe rawShapedRecipe,
        Map<GemstoneColor, Integer> gemstonePowderInputs,
        ItemStack output,
        float experience,
        int craftingTime,
        boolean skipRecipeRemainders,
        boolean noBenefitsFromYieldUpgrades
    )
    {
        final PedestalRecipe recipe = new ShapedPedestalRecipe(
            "",
            Optional.ofNullable(requiredAdvancement),
            Optional.ofNullable(revealSecretAdvancement),
            additionalResults,
            tier,
            rawShapedRecipe,
            gemstonePowderInputs,
            output,
            experience,
            craftingTime,
            skipRecipeRemainders,
            noBenefitsFromYieldUpgrades
        );
        add(name, recipe);
    }
}
