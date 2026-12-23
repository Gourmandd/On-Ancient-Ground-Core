package net.gourmand.core.datagen.recipes.spectrum;

import com.simibubi.create.AllItems;
import de.dafuqs.spectrum.api.recipe.IngredientStack;
import de.dafuqs.spectrum.recipe.titration_barrel.FermentationData;
import de.dafuqs.spectrum.recipe.titration_barrel.TitrationBarrelRecipe;
import net.dries007.tfc.common.TFCTags;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.util.modData.CauponaData;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

@SuppressWarnings("SameParameterValue")
public interface TitrationBarrelRecipes extends Recipes
{
    default void titrationBarrelRecipes()
    {
        simple(
        "builders_tea_cold",
            null,
            List.of(
                IngredientStack.ofTag(TFCTags.Items.SWEETENERS, 4),
                IngredientStack.ofTag(CoreTags.Items.SWEET_SPICES, 4)
            ),
            FluidIngredient.of(CauponaData.References.Fluids.SCALDED_MILK.value()),
            new ItemStack(AllItems.BUILDERS_TEA.asItem(), 12),
            Items.GLASS_BOTTLE,
            1
        );
    }

    private void simple
    (
        String name,
        @Nullable ResourceLocation requiredAdvancement,
        List<IngredientStack> inputStacks,
        FluidIngredient fluid,
        ItemStack outputItemStack,
        Item tappingItem,
        int minFermentationTimeHours
    )
    {
        recipe(
            name,
            requiredAdvancement,
            null,
            List.of(),
            inputStacks,
            fluid,
            outputItemStack,
            tappingItem,
            minFermentationTimeHours,
            null
        );
    }



    private void recipe
    (
        String name,
        @Nullable ResourceLocation requiredAdvancement,
        @Nullable ResourceLocation revealSecretAdvancement,
        List<ItemStack> additionalResults,
        List<IngredientStack> inputStacks,
        FluidIngredient fluid,
        ItemStack outputItemStack,
        Item tappingItem,
        int minFermentationTimeHours,
        @Nullable FermentationData fermentationData
    )
    {
        final TitrationBarrelRecipe recipe = new TitrationBarrelRecipe(
            "",
            Optional.ofNullable(requiredAdvancement),
            Optional.ofNullable(revealSecretAdvancement),
            additionalResults,
            inputStacks,
            fluid,
            outputItemStack,
            tappingItem,
            minFermentationTimeHours,
            Optional.ofNullable(fermentationData)
        );
        add(name, recipe);
    }
}
