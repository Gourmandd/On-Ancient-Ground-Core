package net.gourmand.core.datagen.recipes.tfc;

import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.component.glass.GlassOperation;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.recipes.GlassworkingRecipe;
import net.gourmand.core.datagen.recipes.Recipes;
import net.gourmand.core.registry.CoreGlassworkingOperations;
import net.gourmand.core.registry.CoreItems;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;

public interface GlassworkingRecipes extends Recipes
{
    default void glassworkingRecipes()
    {
        add(Ingredient.of(TFCTags.Items.GLASS_BATCHES_NOT_T1), List.of(CoreGlassworkingOperations.OBSIDIAN.value(), GlassOperation.BASIN_POUR.value()), Items.TINTED_GLASS);

        // remove the old tinted glass recipe
        remove("tfc:glassworking/tinted_glass");

        add(
            Ingredient.of(TFCItems.SILICA_GLASS_BATCH),
            List.of(
                GlassOperation.BLOW.value(),
                GlassOperation.IRON.value(),
                GlassOperation.SODA_ASH.value(),
                GlassOperation.PINCH.value(),
                GlassOperation.SAW.value()
            ),
            Items.GLASS_BOTTLE
        );

        //region Lenses
        addLens(
            Ingredient.of(TFCTags.Items.GLASS_BATCHES_T2),
            List.of(
                GlassOperation.SILVER.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.YELLOW).get()
        );

        addLens(
            Ingredient.of(TFCTags.Items.GLASS_BATCHES_T2),
            List.of(
                GlassOperation.SODA_ASH.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.WHITE).get()
        );

        addLens(
            Ingredient.of(TFCTags.Items.GLASS_BATCHES_T2),
            List.of(
                GlassOperation.TIN.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.RED).get()
        );

        addLens(
            Ingredient.of(TFCItems.SILICA_GLASS_BATCH),
            List.of(
                GlassOperation.IRON.value(),
                GlassOperation.COPPER.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.PURPLE).get()
        );

        addLens(
            Ingredient.of(TFCItems.SILICA_GLASS_BATCH),
            List.of(
                GlassOperation.GOLD.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.PINK).get()
        );

        addLens(
            Ingredient.of(TFCItems.HEMATITIC_GLASS_BATCH),
            List.of(),
            CoreItems.COLORED_LENS.get(DyeColor.ORANGE).get()
        );

        addLens(
            "alt",
            Ingredient.of(TFCItems.SILICA_GLASS_BATCH),
            List.of(
                GlassOperation.PYRITE.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.ORANGE).get()
        );

        addLens(
            Ingredient.of(TFCTags.Items.GLASS_BATCHES_T2),
            List.of(
                GlassOperation.RUBY.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.MAGENTA).get()
        );

        addLens(
            "1",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES_T2),
            List.of(
                GlassOperation.IRON.value(),
                GlassOperation.SODA_ASH.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.LIME).get()
        );

        addLens(
            "2",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES_T2),
            List.of(
                GlassOperation.SODA_ASH.value(),
                GlassOperation.IRON.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.LIME).get()
        );

        addLens(
            "1",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES),
            List.of(
                GlassOperation.SODA_ASH.value(),
                GlassOperation.GRAPHITE.value(),
                GlassOperation.SODA_ASH.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.LIGHT_GRAY).get()
        );

        addLens(
            "2",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES),
            List.of(
                GlassOperation.GRAPHITE.value(),
                GlassOperation.SODA_ASH.value(),
                GlassOperation.SODA_ASH.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.LIGHT_GRAY).get()
        );

        addLens(
            "3",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES),
            List.of(
                GlassOperation.SODA_ASH.value(),
                GlassOperation.SODA_ASH.value(),
                GlassOperation.GRAPHITE.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.LIGHT_GRAY).get()
        );

        addLens(
            Ingredient.of(TFCItems.SILICA_GLASS_BATCH),
            List.of(
                GlassOperation.LAPIS_LAZULI.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.LIGHT_BLUE).get()
        );

        addLens(
            Ingredient.of(TFCItems.OLIVINE_GLASS_BATCH),
            List.of(),
            CoreItems.COLORED_LENS.get(DyeColor.GREEN).get()
        );

        addLens(
            "alt",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES_T2),
            List.of(
                GlassOperation.IRON.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.GREEN).get()
        );

        addLens(
            "1",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES),
            List.of(
                GlassOperation.SODA_ASH.value(),
                GlassOperation.GRAPHITE.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.GRAY).get()
        );

        addLens(
            "2",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES),
            List.of(
                GlassOperation.GRAPHITE.value(),
                GlassOperation.SODA_ASH.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.GRAY).get()
        );

        addLens(
            "1",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES_T3),
            List.of(
                GlassOperation.COPPER.value(),
                GlassOperation.SAPPHIRE.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.CYAN).get()
        );

        addLens(
            "2",
            Ingredient.of(TFCTags.Items.GLASS_BATCHES_T3),
            List.of(
                GlassOperation.SAPPHIRE.value(),
                GlassOperation.COPPER.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.CYAN).get()
        );

        addLens(
            Ingredient.of(TFCTags.Items.GLASS_BATCHES),
            List.of(
                GlassOperation.NICKEL.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.BROWN).get()
        );

        addLens(
            Ingredient.of(TFCItems.VOLCANIC_GLASS_BATCH),
            List.of(),
            CoreItems.COLORED_LENS.get(DyeColor.BLUE).get()
        );

        addLens(
            "alt",
            Ingredient.of(TFCItems.SILICA_GLASS_BATCH),
            List.of(
                GlassOperation.COPPER.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.BLUE).get()
        );

        addLens(
            Ingredient.of(TFCTags.Items.GLASS_BATCHES),
            List.of(
                GlassOperation.GRAPHITE.value()
            ),
            CoreItems.COLORED_LENS.get(DyeColor.BLACK).get()
        );
        //endregion
    }

    private void addLens(Ingredient input, List<GlassOperation> steps, ItemLike output)
    {
        ArrayList<GlassOperation> fullSteps = new ArrayList<>(steps);

        fullSteps.add(GlassOperation.BLOW.value());
        fullSteps.add(GlassOperation.STRETCH.value());
        fullSteps.add(GlassOperation.ROLL.value());
        fullSteps.add(GlassOperation.SAW.value());

        add(input, fullSteps, output);
    }

    private void addLens(String suffix, Ingredient input, List<GlassOperation> steps, ItemLike output)
    {
        ArrayList<GlassOperation> fullSteps = new ArrayList<>(steps);

        fullSteps.add(GlassOperation.BLOW.value());
        fullSteps.add(GlassOperation.STRETCH.value());
        fullSteps.add(GlassOperation.ROLL.value());
        fullSteps.add(GlassOperation.SAW.value());

        add(suffix, input, fullSteps, output);
    }

    private void add(String suffix, Ingredient input, List<GlassOperation> steps, ItemLike output)
    {
        add(nameOf(output) + "_" + suffix, new GlassworkingRecipe(steps, input, new ItemStack(output)));
    }

    private void add(Ingredient input, List<GlassOperation> steps, ItemLike output)
    {
        add(nameOf(output), new GlassworkingRecipe(steps, input, new ItemStack(output)));
    }
}
