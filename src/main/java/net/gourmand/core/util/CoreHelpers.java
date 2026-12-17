package net.gourmand.core.util;

import net.dries007.tfc.common.recipes.ingredients.AndIngredient;
import net.dries007.tfc.common.recipes.ingredients.NotRottenIngredient;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;


public class CoreHelpers
{
    // No replacement exists, and it only can be removed in future versions of the game itself,
    // which is a non-factor, requiring every mod in the pack magically porting to said future version (we are speaking easily 1-2 years).
    @SuppressWarnings("deprecation")
    public static Holder.Reference<Block> getBlockReference(String name, String path)
    {
        return BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(name, path)).builtInRegistryHolder();
    }

    @SuppressWarnings("deprecation")
    public static Holder.Reference<Item> getItemReference(String name, String path)
    {
        return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(name, path)).builtInRegistryHolder();
    }

    @SuppressWarnings("deprecation")
    public static Holder.Reference<Fluid> getFluidReference(String name, String path)
    {
        return BuiltInRegistries.FLUID.get(ResourceLocation.fromNamespaceAndPath(name, path)).builtInRegistryHolder();
    }

    @SuppressWarnings("deprecation")
    public static ResourceKey<Fluid> getFluidKey(Fluid fluid)
    {
        return fluid.builtInRegistryHolder().getKey();
    }

    @SuppressWarnings("deprecation")
    public static ResourceKey<Item> getItemKey(Item item)
    {
        return item.builtInRegistryHolder().getKey();
    }

    @SuppressWarnings("deprecation")
    public static ResourceKey<Block> getBlockKey(Block block)
    {
        return block.builtInRegistryHolder().getKey();
    }

    public static Ingredient notRotten(Ingredient ingredient)
    {
        return AndIngredient.of(ingredient, NotRottenIngredient.INSTANCE);
    }
}
