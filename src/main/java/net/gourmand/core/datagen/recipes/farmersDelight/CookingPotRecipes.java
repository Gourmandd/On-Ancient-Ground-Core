package net.gourmand.core.datagen.recipes.farmersDelight;

import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.util.modData.CauponaData;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.crafting.CookingPotRecipe;

@SuppressWarnings("SameParameterValue")
public interface CookingPotRecipes extends Recipes
{
    default void cookingPotRecipes()
    {
        generateFood();
    }

    private void generateFood()
    {
        for (CauponaData.Meals meal : CauponaData.Meals.values())
        {
            meal(meal);
        }
    }

    private void meal(CauponaData.MealType mealType)
    {
        NonNullList<Ingredient> nonNullList = NonNullList.copyOf(mealType.getIngredients());

        add(mealType.getSerializedName(),
            new CookingPotRecipe(
                "",
                CookingPotRecipeBookTab.MEALS,
                nonNullList,
                new ItemStack(mealType.getResultItem().value()),
                new ItemStack(mealType.getContainer().get()),
                mealType.getCookingExperience(),
                mealType.getCookingTime()
            )
        );
    }

    private void cooking(String name, NonNullList<Ingredient> inputItems, ItemStack output, ItemStack container, float experience, int cookTime)
    {
        add(name, new CookingPotRecipe("", null, inputItems, output, container, experience, cookTime));
    }
}
