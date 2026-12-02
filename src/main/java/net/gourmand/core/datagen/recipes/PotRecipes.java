package net.gourmand.core.datagen.recipes;

import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.recipes.PotRecipe;
import net.dries007.tfc.common.recipes.SimplePotRecipe;
import net.dries007.tfc.common.recipes.ingredients.AndIngredient;
import net.dries007.tfc.common.recipes.ingredients.NotRottenIngredient;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.gourmand.core.registry.category.CauponaData;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.Collections;
import java.util.List;

public interface PotRecipes extends Recipes
{

    default void potRecipes()
    {
        generateCaupona();
    }

    private void generateCaupona()
    {
        for (CauponaData.Aspic aspicType : CauponaData.Aspic.values())
        {
            createAspic(aspicType);
            meltAspic(aspicType);
        }

        for (CauponaData.Soup soupType : CauponaData.Soup.values())
        {
            createSoup(soupType);
        }
    }

    private void createAspic(CauponaData.Aspic aspics)
    {
        add(
                "aspic/solidifying/" + aspics.getSerializedName(),
                new SimplePotRecipe(
                        new PotRecipe(
                                Collections.nCopies(1, Ingredient.of(TFCItems.POWDERS.get(Powder.SALT))),
                                SizedFluidIngredient.of(aspics.getAspicFluid().value(), 1000),
                                1000,
                                300
                        ),
                        FluidStack.EMPTY,
                        List.of(ItemStackProvider.of(aspics.getAspicItem().value())),
                        true
                )
        );
    }

    private void meltAspic(CauponaData.Aspic aspics)
    {
        add(
                "aspic/melting/" + aspics.getSerializedName(),
                new SimplePotRecipe(
                        new PotRecipe(
                                Collections.nCopies(1, AndIngredient.of(Ingredient.of(aspics.getAspicItem().value()), NotRottenIngredient.INSTANCE)),
                                SizedFluidIngredient.of(Fluids.WATER, 1000),
                                1000,
                                300
                        ),
                        new FluidStack(aspics.getAspicFluid().value(), 1000),
                        List.of(),
                        true
                )
        );
    }

    private void createSoup(CauponaData.Soup soup)
    {
        add(
                "soup/" + soup.getSerializedName(),
                new SimplePotRecipe(
                        new PotRecipe(
                                soup.getIngredients(),
                                soup.getBase(),
                                1000,
                                300
                        ),
                        new FluidStack(soup.getFluid().value(), 1000),
                        List.of(),
                        true
                )
        );
    }
}
