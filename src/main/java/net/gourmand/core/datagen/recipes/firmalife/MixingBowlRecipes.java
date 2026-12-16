package net.gourmand.core.datagen.recipes.firmalife;

import com.eerussianguy.firmalife.common.FLTags;
import com.eerussianguy.firmalife.common.items.FLFood;
import com.eerussianguy.firmalife.common.items.FLItems;
import com.eerussianguy.firmalife.common.recipes.MixingBowlRecipe;
import com.phantomwing.rusticdelight.item.ModItems;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllTags;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CoreClay;
import net.gourmand.core.registry.category.CoreFoods;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import org.jetbrains.annotations.Nullable;
import rbasamoyai.createbigcannons.index.CBCItems;

import java.util.List;
import java.util.Optional;

@SuppressWarnings("SameParameterValue")
public interface MixingBowlRecipes extends Recipes
{
    default void mixingBowlRecipes()
    {
        generateFood();
        generateMisc();
    }

    private void generateFood()
    {
        //region Cake Bases
        mixing(
                List.of(
                        notRotten(Ingredient.of(CoreTags.Items.FOODS_FLOUR)),
                        notRotten(Ingredient.of(CoreTags.Items.FOODS_FLOUR)),
                        notRotten(Ingredient.of(TFCTags.Items.SWEETENERS)),
                        notRotten(Ingredient.of(TFCTags.Items.SWEETENERS)),
                        notRotten(Items.EGG)
                ),
                SizedFluidIngredient.of(CoreTags.Fluids.MILKS, 1000),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.CAKE_BASE).get())
        );

        mixing(
                List.of(
                        notRotten(Ingredient.of(CoreTags.Items.FOODS_FLOUR)),
                        notRotten(Ingredient.of(CoreTags.Items.FOODS_FLOUR)),
                        notRotten(Ingredient.of(TFCTags.Items.SWEETENERS)),
                        notRotten(Ingredient.of(FLTags.Items.CHOCOLATE)),
                        notRotten(Items.EGG)
                ),
                SizedFluidIngredient.of(CoreTags.Fluids.MILKS, 1000),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.CHOCOLATE_CAKE_BASE).get())
        );

        mixing(
                List.of(
                        notRotten(Ingredient.of(CoreTags.Items.FOODS_FLOUR)),
                        notRotten(Ingredient.of(CoreTags.Items.FOODS_FLOUR)),
                        notRotten(Ingredient.of(TFCTags.Items.SWEETENERS)),
                        notRotten(Ingredient.of(FLItems.FOODS.get(FLFood.RAW_HONEY))),
                        notRotten(Items.EGG)
                ),
                SizedFluidIngredient.of(CoreTags.Fluids.MILKS, 1000),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.HONEY_CAKE_BASE).get())
        );
        //endregion

        //region Cookie Dough
        mixing(
                List.of(
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(TFCItems.FOOD.get(Food.CHERRY))
                ),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.CHERRY_BLOSSOM_COOKIE_DOUGH).get(), 4)
        );

        mixing(
                List.of(
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(ModItems.SYRUP)
                ),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.SYRUP_COOKIE_DOUGH).get(), 4)
        );

        mixing(
                List.of(
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(Ingredient.of(CoreTags.Items.FOODS_FRUIT_BERRIES))
                ),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.SWEET_BERRY_COOKIE_DOUGH).get(), 4)
        );

        mixing(
                List.of(
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(SpectrumItems.MYCEYLON)
                ),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.MYCEYLON_COOKIE_DOUGH).get(), 4)
        );

        mixing(
                List.of(
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.RAW_HONEY))
                ),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.HONEY_COOKIE_DOUGH).get(), 4)
        );

        mixing(
                List.of(
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(FLItems.FOODS.get(FLFood.COOKIE_DOUGH)),
                        notRotten(ModItems.ROASTED_COFFEE_BEANS)
                ),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.COFFEE_COOKIE_DOUGH).get(), 4)
        );
        //endregion

        mixing(
                List.of(

                        notRotten(Ingredient.of(CoreTags.Items.FOODS_FLOUR)),
                        notRotten(Items.EGG),
                        notRotten(TFCItems.POWDERS.get(Powder.SALT))
                ),
                SizedFluidIngredient.of(CoreTags.Fluids.MILKS, 1000),
                new ItemStack(CoreItems.FOODS.get(CoreFoods.General.RAW_PASTA_DOUGH).get(), 2)
        );
    }

    private void generateMisc()
    {
        mixing(
                List.of(
                        notRotten(Items.CLAY_BALL),
                        notRotten(Items.CLAY_BALL),
                        notRotten(TFCItems.POWDERS.get(Powder.KAOLINITE)),
                        notRotten(TFCItems.POWDERS.get(Powder.KAOLINITE)),
                        notRotten(Items.BONE_MEAL)
                ),
                SizedFluidIngredient.of(Fluids.WATER, 1000),
                new ItemStack(CoreItems.CERAMICS.get(CoreClay.PORCELAIN).get(CoreClay.ItemType.CLAY_BALL), 2),
                FluidStack.EMPTY,
                "porcelain"
        );

        //region Create
        mixing(
                List.of(
                        notRotten(AllItems.CINDER_FLOUR),
                        notRotten(AllItems.CINDER_FLOUR),
                        notRotten(Ingredient.of(TFCTags.Items.SWEETENERS)),
                        notRotten(Ingredient.of(TFCTags.Items.SWEETENERS)),
                        notRotten(Items.EGG)
                ),
                SizedFluidIngredient.of(CoreTags.Fluids.ALCOHOLS, 1000),
                new ItemStack(AllItems.BLAZE_CAKE_BASE.asItem())
        );

        mixing(
                List.of(
                        notRotten(Ingredient.of(AllTags.AllItemTags.PULPIFIABLE.tag)),
                        notRotten(Ingredient.of(AllTags.AllItemTags.PULPIFIABLE.tag)),
                        notRotten(Ingredient.of(AllTags.AllItemTags.PULPIFIABLE.tag)),
                        notRotten(Ingredient.of(AllTags.AllItemTags.PULPIFIABLE.tag))
                ),
                SizedFluidIngredient.of(Fluids.WATER, 250),
                new ItemStack(AllItems.PULP.asItem())
        );

        mixing(
                List.of(
                        notRotten(Items.PAPER),
                        notRotten(Items.GUNPOWDER),
                        notRotten(Items.REDSTONE)
                ),
                SizedFluidIngredient.of(Fluids.WATER, 200),
                new ItemStack(CBCItems.GUNCOTTON.asItem())
        );

        mixing(
                List.of(
                        notRotten(Items.BLAZE_POWDER),
                        notRotten(Items.GUNPOWDER),
                        notRotten(Items.GUNPOWDER),
                        notRotten(Items.MAGMA_CREAM)
                ),
                null,
                new ItemStack(CBCItems.CONGEALED_NITRO.asItem(), 2),
                FluidStack.EMPTY,
                nameOf(CBCItems.CONGEALED_NITRO.asItem()) + "_nether"
        );

        mixing(
                List.of(
                        notRotten(CBCItems.GUNCOTTON),
                        notRotten(TFCItems.GLUE),
                        notRotten(Items.REDSTONE)
                ),
                SizedFluidIngredient.of(Fluids.WATER, 200),
                new ItemStack(CBCItems.CONGEALED_NITRO.asItem())
        );
        //endregion
    }

    private void mixing(List<Ingredient> inputs, ItemStack outputStack)
    {
        mixing(inputs, null, outputStack, FluidStack.EMPTY);
    }

    private void mixing(List<Ingredient> inputs, SizedFluidIngredient inputFluid, ItemStack outputStack)
    {
        mixing(inputs, inputFluid, outputStack, FluidStack.EMPTY);
    }

    private void mixing(List<Ingredient> inputs, @Nullable SizedFluidIngredient inputFluid, ItemStack outputStack, FluidStack outputFluid)
    {
        add(new MixingBowlRecipe(inputs, Optional.ofNullable(inputFluid), outputStack, outputFluid));
    }

    private void mixing(List<Ingredient> inputs, @Nullable SizedFluidIngredient inputFluid, ItemStack outputStack, FluidStack outputFluid, String name)
    {
        add(name, new MixingBowlRecipe(inputs, Optional.ofNullable(inputFluid), outputStack, outputFluid));
    }
}
