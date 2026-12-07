package net.gourmand.core.util;

import net.dries007.tfc.common.recipes.ingredients.AndIngredient;
import net.dries007.tfc.common.recipes.ingredients.NotRottenIngredient;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public class CoreHelpers
{
    public static Holder.Reference<Block> getBlockReference(String name, String path)
    {
        return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(name, path)).builtInRegistryHolder();
    }

    public static Holder.Reference<Item> getItemReference(String name, String path)
    {
        return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(name, path)).builtInRegistryHolder();
    }

    public static Holder.Reference<Fluid> getFluidReference(String name, String path)
    {
        return BuiltInRegistries.FLUID.get(ResourceLocation.fromNamespaceAndPath(name, path)).builtInRegistryHolder();
    }

    public static Ingredient notRotten(Ingredient ingredient)
    {
        return AndIngredient.of(ingredient, NotRottenIngredient.INSTANCE);
    }
}
