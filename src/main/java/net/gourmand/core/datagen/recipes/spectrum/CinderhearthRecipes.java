package net.gourmand.core.datagen.recipes.spectrum;

import de.dafuqs.spectrum.api.recipe.IngredientStack;
import de.dafuqs.spectrum.recipe.StackWithChance;
import de.dafuqs.spectrum.recipe.cinderhearth.CinderhearthRecipe;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.datagen.recipes.Recipes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Optional;

@SuppressWarnings("SameParameterValue")
public interface CinderhearthRecipes extends Recipes
{
    default void cinderhearthRecipes()
    {
        simple(
        "volcanic_glass",
            List.of(withChance(Blocks.BLUE_STAINED_GLASS)),
            IngredientStack.of(TFCItems.VOLCANIC_GLASS_BATCH.asItem().getDefaultInstance()),
            100,
            0.2f
        );

        simple(
            "olivine_glass",
            List.of(withChance(Blocks.GREEN_STAINED_GLASS)),
            IngredientStack.of(TFCItems.OLIVINE_GLASS_BATCH.asItem().getDefaultInstance()),
            100,
            0.2f
        );

        simple(
            "hematitic_glass",
            List.of(withChance(Blocks.ORANGE_STAINED_GLASS)),
            IngredientStack.of(TFCItems.HEMATITIC_GLASS_BATCH.asItem().getDefaultInstance()),
            100,
            0.2f
        );

        simple(
            "silica_glass",
            List.of(withChance(Blocks.GLASS)),
            IngredientStack.of(TFCItems.SILICA_GLASS_BATCH.asItem().getDefaultInstance()),
            100,
            0.2f
        );
    }

    private static StackWithChance withChance(ItemLike item)
    {
        return withChance(item, 1, 1);
    }

    private static StackWithChance withChance(ItemLike item, int count, float chance)
    {
        return new StackWithChance(new ItemStack(item, count), chance);
    }

    private void simple(String name, List<StackWithChance> results, IngredientStack ingredient, int time, float experience)
    {
        noConditions(name, List.of(), ingredient, time, experience, results);
    }

    private void noConditions(String name, List<ItemStack> additionalResults, IngredientStack ingredient, int time, float experience, List<StackWithChance> resultsWithChance)
    {
        recipe(name, null, null, additionalResults, ingredient, time, experience, resultsWithChance);
    }

    private void recipe
    (
        String name,
        ResourceLocation requiredAdvancement,
        ResourceLocation revealSecretAdvancement,
        List<ItemStack> additionalResults,
        IngredientStack ingredient,
        int time,
        float experience,
        List<StackWithChance> resultsWithChance
    )
    {
        final CinderhearthRecipe recipe = new CinderhearthRecipe(
            "",
            Optional.ofNullable(requiredAdvancement),
            Optional.ofNullable(revealSecretAdvancement),
            additionalResults,
            ingredient,
            time,
            experience,
            resultsWithChance
        );
        add(name, recipe);
    }
}
