package net.gourmand.core.datagen.providers.tfcData;

import net.dries007.tfc.common.component.food.FoodCapability;
import net.dries007.tfc.common.component.food.FoodData;
import net.dries007.tfc.common.component.food.FoodDefinition;
import net.gourmand.core.datagen.Accessors;
import net.gourmand.core.datagen.providers.DataManagerProvider;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CoreFoods;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("SameParameterValue")
public class BuiltinFoodData extends DataManagerProvider<FoodDefinition> implements Accessors
{

    public BuiltinFoodData(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup)
    {
        super(FoodCapability.MANAGER, output, lookup);
    }

    @Override
    protected void addData(HolderLookup.Provider provider)
    {
        add(CoreTags.Items.BASIC_FOODS, FoodData.ofFood(0, 0f, 0f, 1f));

        add(CoreItems.FOODS.get(CoreFoods.General.AMARANTH_FLOUR).get(), FoodData.ofFood(4, 0f, 0f, 0.5f));
        add(CoreItems.FOODS.get(CoreFoods.General.BRIE).get(), FoodData.ofFood(2, 1f, 0f, 1f).dairy(1f));
        add(CoreItems.FOODS.get(CoreFoods.General.RAW_PASTA_DOUGH).get(), FoodData.ofFood(1, 0f, 0f, 0.5f)
                .dairy(0.1f)
                .grain(0.1f)
        );
        add(CoreTags.Items.FOODS_CAKE_BASE, FoodData.ofFood(4, 0f, 0f, 3f));
        add(CoreTags.Items.FOODS_COOKIE_DOUGH, FoodData.ofFood(4, 0f, 0f, 3f));
    }

    private void add(ItemLike item, FoodData food)
    {
        add(item, food, true);
    }

    private void add(ItemLike item, FoodData food, boolean edible)
    {
        add(nameOf(item).replace("food/", ""), new FoodDefinition(Ingredient.of(item), food, edible));
    }

    private void add(TagKey<Item> tag, FoodData food)
    {
        add(tag, food, true);
    }

    private void add(TagKey<Item> tag, FoodData food, boolean edible)
    {
        add(tag.location().getPath().replace("foods/", ""), new FoodDefinition(Ingredient.of(tag), food, edible));
    }
}
