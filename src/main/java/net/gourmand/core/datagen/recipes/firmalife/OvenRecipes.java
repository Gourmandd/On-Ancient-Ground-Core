package net.gourmand.core.datagen.recipes.firmalife;

import com.eerussianguy.firmalife.common.recipes.OvenRecipe;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.category.CoreFoods;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

public interface OvenRecipes extends Recipes
{
    default void ovenRecipes()
    {
        generateFood();
    }

    private void generateFood()
    {
        for (CoreFoods.Spectrum foodType : CoreFoods.Spectrum.values())
        {
            if (foodType.isBakedGood())
            {
                bakedGood(foodType);
            }
        }

        for (CoreFoods.General foodType : CoreFoods.General.values())
        {
            if (foodType.isBakedGood())
            {
                bakedGood(foodType);
            }
        }
    }

    private void bakedGood(CoreFoods.BakedGood good)
    {
        add(nameOf(good.getBakedGood().getItem()), new OvenRecipe(notRotten(good.getRawGood().getItem()), ItemStackProvider.of(good.getBakedGood().getItem()), 400, 1000));
    }

    private void cook(Ingredient input, ItemLike output, int temperature, int time)
    {
        add(nameOf(output), new OvenRecipe(input, ItemStackProvider.of(output), temperature, time));
    }
}
