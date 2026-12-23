package net.gourmand.core.datagen.recipes.create;

import com.simibubi.create.api.data.recipe.CrushingRecipeGen;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.items.TFCItems;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.category.CategoryUtil;
import net.gourmand.core.registry.category.CoreRocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.violetmoon.quark.content.building.module.FramedGlassModule;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;

import static net.gourmand.core.datagen.recipes.create.MillingRecipes.*;

public class CrushingRecipes extends CrushingRecipeGen
{

    public CrushingRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries, AncientGroundCore.MOD_ID);
        compactingRecipes();
    }

    public void compactingRecipes()
    {
        generateRock();
        generateGlass();
        generateOre();
    }

    private void generateRock()
    {
        for (CoreRocks rockType : CoreRocks.values())
        {
            final DeferredHolder<Block, Block> COBBLE = CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE);
            final DeferredHolder<Block, Block> MOSSY_COBBLE = CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE);
            final DeferredHolder<Block, Block> GRAVEL = CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL);
            final DeferredHolder<Block, Block> SAND = TFCBlocks.SAND.get(CategoryUtil.CoreRock.TO_SAND_COLOR.get(rockType)).holder();

            create(COBBLE.getId().getPath(), b -> b.require(COBBLE.get()).output(GRAVEL.get()));

            create(MOSSY_COBBLE.getId().getPath(), b -> b.require(MOSSY_COBBLE.get()).output(GRAVEL.get()));

            create(GRAVEL.getId().getPath(), b -> b.require(GRAVEL.get()).output(SAND.get()));
        }

        for (Rock rockType : Rock.values())
        {
            final TFCBlocks.Id<Block> COBBLE = TFCBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE);
            final TFCBlocks.Id<Block> MOSSY_COBBLE = TFCBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE);
            final TFCBlocks.Id<Block> GRAVEL = TFCBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL);
            final DeferredHolder<Block, Block> SAND = TFCBlocks.SAND.get(CategoryUtil.TFCRock.TO_SAND_COLOR.get(rockType)).holder();

            create(COBBLE.getId().getPath(), b -> b.require(COBBLE.get()).output(GRAVEL.get()));

            create(MOSSY_COBBLE.getId().getPath(), b -> b.require(MOSSY_COBBLE.get()).output(GRAVEL.get()));

            create(GRAVEL.getId().getPath(), b -> b.require(GRAVEL.get()).output(SAND.get()));
        }
    }

    private void generateGlass()
    {
        //region coloured glass
        for (DyeColor color : DyeColor.values())
        {

            Block framedGlassBlock = FramedGlassModule.blockMap.get(color).getBlock();
            Block framedGlassPane = FramedGlassModule.paneMap.get(color).getBlock();

            Block glassBlock = CategoryUtil.Glass.COLOR_TO_VANILLA_GLASS.get(color);
            Block glassPane = CategoryUtil.Glass.COLOR_TO_VANILLA_GLASS_PANE.get(color);

            Block leadGlassBlock = CoreBlocks.COLOURED_LEAD_GLASS.get(color).get();
            Block leadGlassPane = CoreBlocks.COLOURED_LEAD_GLASS_PANE.get(color).get();

            create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "framed_glass/" + color.getSerializedName()), b -> b
                    .duration(100)
                    .require(framedGlassBlock)
                    .output(CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(color))
            );

            create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "framed_glass_pane/" + color.getSerializedName()), b -> b
                    .duration(100)
                    .require(framedGlassPane)
                    .output(0.06f, CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(color))
            );

            create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "glass/" + color.getSerializedName()), b -> b
                    .duration(100)
                    .require(glassBlock)
                    .output(CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(color))
            );

            create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "glass_pane/" + color.getSerializedName()), b -> b
                    .duration(100)
                    .require(glassPane)
                    .output(0.06f, CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(color))
            );

            create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "lead_glass/" + color.getSerializedName()), b -> b
                    .duration(100)
                    .require(leadGlassBlock)
                    .output(CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(color))
            );

            create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "lead_glass_pane/" + color.getSerializedName()), b -> b
                    .duration(100)
                    .require(leadGlassPane)
                    .output(0.06f, CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(color))
            );
        }
        //endregion

        //region clear
        create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "framed_glass/clear"), b -> b
                .duration(100)
                .require(FramedGlassModule.framed_glass.getBlock())
                .output(CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(DyeColor.WHITE))
        );

        create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "framed_glass_pane/clear"), b -> b
                .duration(100)
                .require(FramedGlassModule.framed_glass_pane.getBlock())
                .output(0.06f, CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(DyeColor.WHITE))
        );

        create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "glass/clear"), b -> b
                .duration(100)
                .require(Blocks.GLASS)
                .output(CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(DyeColor.WHITE))
        );

        create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "glass_pane/clear"), b -> b
                .duration(100)
                .require(Blocks.GLASS_PANE)
                .output(0.06f, CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(DyeColor.WHITE))
        );

        create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "lead_glass/clear"), b -> b
                .duration(100)
                .require(CoreBlocks.CLEAR_LEAD_GLASS.get())
                .output(CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(DyeColor.WHITE))
        );

        create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "lead_glass_pane/clear"), b -> b
                .duration(100)
                .require(CoreBlocks.CLEAR_LEAD_GLASS_PANE.get())
                .output(0.06f, CategoryUtil.Glass.COLOR_TO_GLASS_BATCH.get(DyeColor.WHITE))
        );
        //endregion
    }

    private void generateOre()
    {
        //region Crushed ore to powder
        final int POWDER_AMOUNT = 30; // 20 * 1.5 = 30 -> 1.5x metal amount from ore.

        for (Ore oreType : METAL_ORE_TO_CRUSHED_ORE.keySet())
        {
            create("ore/crushed/" + oreType.name().toLowerCase(Locale.ROOT) + "_to_powder", b -> b
                .require(METAL_ORE_TO_CRUSHED_ORE.get(oreType))
                .duration(LONG_TIME)
                .output(TFCItems.ORE_POWDERS.get(oreType), POWDER_AMOUNT)
            );
        }

        //implement when there are ore powders for these ores.
        /*
        create("ore/small/chromite", b -> b
            .require(AllItems.CRUSHED_BAUXITE)
            .duration(LONG_TIME)
            .output(AllItems.CRUSHED_BAUXITE, POWDER_AMOUNT)
        );

        create("ore/small/galena", b -> b
            .require(AllItems.CRUSHED_LEAD)
            .duration(LONG_TIME)
            .output(AllItems.CRUSHED_LEAD, POWDER_AMOUNT)
        );
         */
        //endregion

        //region Ore to powder
        for (Ore oreType : METAL_ORE_TO_CRUSHED_ORE.keySet())
        {
            for (Ore.Grade grade : Ore.Grade.values())
            {
                create("ore/raw/" + grade.name().toLowerCase(Locale.ROOT) + "/" + oreType.name().toLowerCase(Locale.ROOT) + "_to_powder", b -> b
                    .require(TFCItems.GRADED_ORES.get(oreType).get(grade))
                    .duration(LONG_TIME)
                    //a walkthrough of what we are doing here 0.35f * 100 = 35.0f, 35/5 = 7, the amount of powder it makes in the quern.
                    .output(TFCItems.ORE_POWDERS.get(oreType), (int) (GRADE_TO_CHANCE.get(grade) * 100f) / 5)
                );
            }

            create("ore/raw/small/" + oreType.name().toLowerCase(Locale.ROOT), b -> b
                .require(TFCBlocks.SMALL_ORES.get(oreType))
                .duration(LONG_TIME)
                .output(TFCItems.ORE_POWDERS.get(oreType), (int) (SMALL_ORE_CHANCE * 100f) / 5)
            );
        }

        //implement when there are ore powders for these ores.
        /*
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

         */
        //endregion
    }
}
