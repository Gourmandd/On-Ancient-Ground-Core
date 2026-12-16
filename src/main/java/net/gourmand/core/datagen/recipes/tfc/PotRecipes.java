package net.gourmand.core.datagen.recipes.tfc;

import com.simibubi.create.AllFluids;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.recipes.PotRecipe;
import net.dries007.tfc.common.recipes.SimplePotRecipe;
import net.dries007.tfc.common.recipes.ingredients.AndIngredient;
import net.dries007.tfc.common.recipes.ingredients.NotRottenIngredient;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.category.CauponaData;
import net.gourmand.core.registry.category.CoreTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.Collections;
import java.util.List;

@SuppressWarnings("SameParameterValue")
public interface PotRecipes extends Recipes
{

    int STANDARD_DURATION = 1000;
    int STANDARD_TEMP = 300;

    default void potRecipes()
    {
        generateCaupona();
        generateMisc();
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

    private void generateMisc()
    {
        pot(
                "bone_gelatin",
                List.of(Ingredient.of(Items.BONE), Ingredient.of(Items.BONE), Ingredient.of(Items.BONE)),
                SizedFluidIngredient.of(Fluids.WATER, 1000),
                new FluidStack(CauponaData.References.Fluids.BONE_GELATIN, 1000)
        );

        pot(
                "builders_tea",
                List.of(Ingredient.of(CoreTags.Items.SWEET_SPICES), Ingredient.of(TFCTags.Items.SWEETENERS), Ingredient.of(TFCTags.Items.SWEETENERS)),
                SizedFluidIngredient.of(CauponaData.References.Fluids.SOUP.get(CauponaData.Soup.SCALDED_MILK).value(), 1000),
                new FluidStack(AllFluids.TEA, 1000)
        );
    }

    private void createAspic(CauponaData.Aspic aspics)
    {
        add(
                "aspic/solidifying/" + aspics.getSerializedName(),
                new SimplePotRecipe(
                        new PotRecipe(
                                Collections.nCopies(1, Ingredient.of(TFCItems.POWDERS.get(Powder.SALT))),
                                SizedFluidIngredient.of(aspics.getAspicFluid().value(), 1000),
                                STANDARD_DURATION,
                                STANDARD_TEMP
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
                                STANDARD_DURATION,
                                STANDARD_TEMP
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
                                STANDARD_DURATION,
                                STANDARD_TEMP
                        ),
                        new FluidStack(soup.getFluid().value(), 1000),
                        List.of(),
                        true
                )
        );
    }

    private void pot(String name, List<Ingredient> ingredients, SizedFluidIngredient fluidIngredient, FluidStack outputFluid)
    {
        pot(name, ingredients, fluidIngredient, outputFluid, List.of());
    }

    private void pot(String name, List<Ingredient> ingredients, SizedFluidIngredient fluidIngredient, FluidStack outputFluid, List<ItemStackProvider> outputItem)
    {
        pot(name, ingredients, fluidIngredient, STANDARD_DURATION, STANDARD_TEMP, outputFluid, outputItem);
    }

    private void pot(String name, List<Ingredient> ingredients, SizedFluidIngredient fluidIngredient, int duration, int temperature, FluidStack outputFluid, List<ItemStackProvider> outputItem)
    {
        add(
                name,
                new SimplePotRecipe(
                        new PotRecipe(
                                ingredients,
                                fluidIngredient,
                                duration,
                                temperature
                        ),
                        outputFluid,
                        outputItem,
                        true
                )
        );
    }
}
