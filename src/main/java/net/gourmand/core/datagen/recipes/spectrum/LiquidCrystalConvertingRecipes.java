package net.gourmand.core.datagen.recipes.spectrum;

import com.simibubi.create.AllItems;
import de.dafuqs.spectrum.recipe.fluid_converting.LiquidCrystalConvertingRecipe;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.datagen.recipes.Recipes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.Optional;

@SuppressWarnings("SameParameterValue")
public interface LiquidCrystalConvertingRecipes extends Recipes
{
    default void liquidCrystalConvertingRecipes()
    {
        simple("purify_crushed_bismuth", AllItems.CRUSHED_URANIUM, Items.GLOWSTONE_DUST);
        simple("purify_crushed_nickel", AllItems.CRUSHED_NICKEL, TFCItems.ORE_POWDERS.get(Ore.GRAPHITE));
        simple("purify_crushed_chromium", AllItems.CRUSHED_BAUXITE, TFCItems.ORE_POWDERS.get(Ore.SULFUR));
        simple("purify_crushed_silver", AllItems.CRUSHED_SILVER, TFCItems.ORE_POWDERS.get(Ore.MALACHITE));
        simple("purify_crushed_tin", AllItems.CRUSHED_TIN, TFCItems.ORE_POWDERS.get(Ore.NATIVE_GOLD));
    }

    private void simple(String name, TagKey<Item> inputIngredient, ItemLike outputItemStack)
    {
        recipe(name,
            LiquidCrystalConvertingRecipe.UNLOCK_IDENTIFIER,
            null,
            List.of(),
            Ingredient.of(inputIngredient),
            new ItemStack(outputItemStack)
        );
    }

    private void simple(String name, ItemLike inputIngredient, ItemLike outputItemStack)
    {
        recipe(name,
            LiquidCrystalConvertingRecipe.UNLOCK_IDENTIFIER,
            null,
            List.of(),
            Ingredient.of(inputIngredient),
            new ItemStack(outputItemStack)
        );
    }

    private void recipe
    (
        String name,
        ResourceLocation requiredAdvancement,
        ResourceLocation revealSecretAdvancement,
        List<ItemStack> additionalResults,
        Ingredient inputIngredient,
        ItemStack outputItemStack
    )
    {
        final LiquidCrystalConvertingRecipe recipe = new LiquidCrystalConvertingRecipe(
            "",
            Optional.ofNullable(requiredAdvancement),
            Optional.ofNullable(revealSecretAdvancement),
            additionalResults,
            inputIngredient,
            outputItemStack
        );
        add(name, recipe);
    }
}
