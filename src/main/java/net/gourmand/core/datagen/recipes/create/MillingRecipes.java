package net.gourmand.core.datagen.recipes.create;

import architectspalette.core.registry.APItems;
import com.eerussianguy.firmalife.common.blocks.FLBlocks;
import com.eerussianguy.firmalife.common.items.FLItems;
import com.google.common.collect.ImmutableMap;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.MillingRecipeGen;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.SandstoneBlockType;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.crop.Crop;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.soil.SandBlockType;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CategoryUtil;
import net.gourmand.core.registry.category.CoreOres;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@SuppressWarnings("SameParameterValue")
public class MillingRecipes extends MillingRecipeGen
{

    public static final Map<Ore, Item> METAL_ORE_TO_CRUSHED_ORE = ImmutableMap.<Ore, Item>builder()
        .put(Ore.BISMUTHINITE, AllItems.CRUSHED_URANIUM.asItem())
        .put(Ore.CASSITERITE, AllItems.CRUSHED_URANIUM.asItem())
        .put(Ore.GARNIERITE, AllItems.CRUSHED_URANIUM.asItem())
        .put(Ore.HEMATITE, AllItems.CRUSHED_IRON.asItem())
        .put(Ore.LIMONITE, AllItems.CRUSHED_IRON.asItem())
        .put(Ore.MAGNETITE, AllItems.CRUSHED_IRON.asItem())
        .put(Ore.NATIVE_COPPER, AllItems.CRUSHED_COPPER.asItem())
        .put(Ore.TETRAHEDRITE, AllItems.CRUSHED_COPPER.asItem())
        .put(Ore.MALACHITE, AllItems.CRUSHED_COPPER.asItem())
        .put(Ore.NATIVE_GOLD, AllItems.CRUSHED_GOLD.asItem())
        .put(Ore.NATIVE_SILVER, AllItems.CRUSHED_SILVER.asItem())
        .put(Ore.SPHALERITE, AllItems.CRUSHED_ZINC.asItem())
        //chromite -> crushed_bauxite.
        //galena -> crushed_lead.
        .build();

    public static final float SMALL_ORE_CHANCE = 0.1f;
    public static final Map<Ore.Grade, Float> GRADE_TO_CHANCE = ImmutableMap.<Ore.Grade, Float>builder()
        .put(Ore.Grade.POOR, 0.15f)
        .put(Ore.Grade.NORMAL, 0.25f)
        .put(Ore.Grade.RICH, 0.35f)
        .build();


    public static int NORMAL_TIME = 200;
    public static int LONG_TIME = 400;

    public MillingRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries, AncientGroundCore.MOD_ID);
        millingRecipes();
    }

    public void millingRecipes()
    {
        generateOre();
        generateMisc();
    }

    private void generateOre()
    {
        for (Ore oreType : Ore.values())
        {
            if (oreType.isGem())
            {
                create("gem/" + oreType.name().toLowerCase(Locale.ROOT), b -> b
                        .require(TFCItems.GEMS.get(oreType))
                        .duration(LONG_TIME)
                        .output(TFCItems.ORE_POWDERS.get(oreType))
                );

                create("ore/" + oreType.name().toLowerCase(Locale.ROOT), b -> b
                        .require(TFCItems.ORES.get(oreType))
                        .duration(LONG_TIME)
                        .output(TFCItems.ORE_POWDERS.get(oreType))
                );
            }
        }

        for (Ore oreType : METAL_ORE_TO_CRUSHED_ORE.keySet())
        {
            for (Ore.Grade grade : Ore.Grade.values())
            {
                create("ore/" + grade.name().toLowerCase(Locale.ROOT) + "/" + oreType.name().toLowerCase(Locale.ROOT), b -> b
                    .require(TFCItems.GRADED_ORES.get(oreType).get(grade))
                    .duration(LONG_TIME)
                    .output(GRADE_TO_CHANCE.get(grade), METAL_ORE_TO_CRUSHED_ORE.get(oreType))
                );
            }

            create("ore/small/" + oreType.name().toLowerCase(Locale.ROOT), b -> b
                .require(TFCBlocks.SMALL_ORES.get(oreType))
                .duration(LONG_TIME)
                .output(SMALL_ORE_CHANCE, METAL_ORE_TO_CRUSHED_ORE.get(oreType))
            );
        }

        for (Ore.Grade grade : Ore.Grade.values())
        {
            create("ore/" + grade.name().toLowerCase(Locale.ROOT) + "/chromite", b -> b
                .require(FLItems.CHROMIUM_ORES.get(grade))
                .duration(LONG_TIME)
                .output(GRADE_TO_CHANCE.get(grade), AllItems.CRUSHED_BAUXITE)
            );

            create("ore/" + grade.name().toLowerCase(Locale.ROOT) + "/galena", b -> b
                .require(CoreItems.GRADED_ORES.get(CoreOres.GALENA).get(CoreOres.getGrade(grade)).get())
                .duration(LONG_TIME)
                .output(GRADE_TO_CHANCE.get(grade), AllItems.CRUSHED_LEAD)
            );
        }

        create("ore/small/chromite", b -> b
            .require(FLBlocks.SMALL_CHROMITE)
            .duration(LONG_TIME)
            .output(SMALL_ORE_CHANCE, AllItems.CRUSHED_BAUXITE)
        );

        create("ore/small/galena", b -> b
            .require(CoreBlocks.SMALL_ORES.get(CoreOres.GALENA).get())
            .duration(LONG_TIME)
            .output(SMALL_ORE_CHANCE, AllItems.CRUSHED_LEAD)
        );
    }

    private void generateMisc()
    {
        for (DyeColor color : DyeColor.values())
        {
            create("concrete/" + color.getSerializedName(), b -> b
                    .require(CategoryUtil.Color.TO_CONCRETE.get(color).asItem())
                    .duration(NORMAL_TIME)
                    .output(CategoryUtil.Color.TO_CONCRETE_POWDER.get(color).asItem())
            );
        }

        for (SandBlockType color : SandBlockType.values())
        {
            create("raw_sandstone/" + color.name().toLowerCase(Locale.ROOT), b -> b
                    .require(TFCBlocks.SANDSTONE.get(color).get(SandstoneBlockType.RAW))
                    .duration(NORMAL_TIME)
                    .output(TFCBlocks.SAND.get(color))
            );
        }

        standardRecipe("bauxite", CoreItems.ORES.get(CoreOres.BAUXITE).get(), new ItemStack(TFCItems.POWDERS.get(Powder.KAOLINITE), 4));
        standardRecipe("borax", TFCItems.ORES.get(Ore.BORAX).get(), new ItemStack(TFCItems.POWDERS.get(Powder.FLUX), 8));
        standardRecipe("graphite", TFCItems.ORES.get(Ore.GRAPHITE).get(), new ItemStack(TFCItems.ORE_POWDERS.get(Ore.GRAPHITE), 4));
        standardRecipe("halite", TFCItems.ORES.get(Ore.HALITE).get(), new ItemStack(TFCItems.POWDERS.get(Powder.SALT), 4));
        standardRecipe("saltpeter", TFCItems.ORES.get(Ore.SALTPETER).get(), new ItemStack(TFCItems.ORE_POWDERS.get(Ore.SALTPETER), 4));
        standardRecipe("sulfur", TFCItems.ORES.get(Ore.SULFUR).get(), new ItemStack(TFCItems.ORE_POWDERS.get(Ore.SULFUR), 4));
        standardRecipe("charcoal", Items.CHARCOAL, new ItemStack(TFCItems.POWDERS.get(Powder.CHARCOAL), 4));
        standardRecipe("flux", TFCTags.Items.FLUXSTONE, new ItemStack(TFCItems.POWDERS.get(Powder.FLUX), 4));
        standardRecipe("olive_paste", TFCItems.FOOD.get(Food.OLIVE).asItem(), new ItemStack(TFCItems.OLIVE_PASTE, 2));
        standardRecipe("canola_paste", TFCItems.CROP_SEEDS.get(Crop.CANOLA).asItem(), new ItemStack(TFCItems.CANOLA_PASTE, 2));

        standardRecipe("bone_meal_from_block", Blocks.BONE_BLOCK.asItem(), new ItemStack(Items.BONE_MEAL, 9));
        standardRecipe("bone_meal_from_bone", Items.BONE, new ItemStack(Items.BONE_MEAL, 3));
        standardRecipe("bone_meal_from_withered_bone", APItems.WITHERED_BONE.get(), new ItemStack(Items.BONE_MEAL, 3));
    }

    private void standardRecipe(String name, Item ingredient, ItemStack output)
    {
        create(name, b -> b
                .require(ingredient)
                .duration(NORMAL_TIME)
                .output(output)
        );
    }

    private void standardRecipe(String name, TagKey<Item> ingredient, ItemStack output)
    {
        create(name, b -> b
                .require(ingredient)
                .duration(NORMAL_TIME)
                .output(output)
        );
    }
}
