package net.gourmand.core.datagen.recipes.tfc;

import net.dries007.tfc.common.recipes.LoomRecipe;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.registry.ModItems;

@SuppressWarnings("SameParameterValue")
public interface LoomRecipes extends Recipes
{

    default void loomRecipes()
    {
        add(SizedIngredient.of(CoreTags.Items.STRAW, 6), ModItems.CANVAS.get(), 12, ResourceLocation.fromNamespaceAndPath(FarmersDelight.MODID, "block/canvas_rug"));
    }

    private void add(SizedIngredient input, Item output, int steps, ResourceLocation texture)
    {
        add(new LoomRecipe(input, ItemStackProvider.of(output), steps, texture));
    }
}
