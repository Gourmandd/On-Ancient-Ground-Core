package net.gourmand.core.datagen.recipes;

import com.eerussianguy.firmalife.common.items.FLFood;
import com.eerussianguy.firmalife.common.items.FLItems;
import com.phantomwing.rusticdelight.item.ModItems;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.therighthon.afc.common.blocks.AFCWood;
import com.therighthon.afc.common.items.AFCItems;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.dries007.tfc.common.items.HideItemType;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.recipes.ingredients.FluidContentIngredient;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.blocks.CoreDecorationBlockHolder;
import net.gourmand.core.registry.category.*;
import net.gourmand.core.util.modData.CauponaData;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Map;

import static net.dries007.tfc.util.DataGenerationHelpers.Builder;

public interface CraftingRecipes extends Recipes
{
    String MANUAL_ONLY = "manual_only";
    String SPECTRUM_EXTRA = "wood/spectrum_extras";
    String BRICK_BLOCK_EXTRA = "rock/bricks/extra";


    default void craftingRecipes()
    {
        generateMetal();
        generateCeramic();
        generateWood();
        generateRock();
        generateFood();
        generateMisc();
    }

    private void generateMetal()
    {
        for (CoreMetals.MetalType metal : CoreMetals.MetalType.values())
        {
            final var blocks = CoreBlocks.METALS.get(metal);

            if (metal.getLikeMetal().defaultParts())
            {
                recipe()
                        .input('S', ingredientOf(metal, Metal.ItemType.SHEET))
                        .input('W', ItemTags.PLANKS)
                        .input('H', TFCTags.Items.TOOLS_HAMMER)
                        .pattern(" SH", "SWS", " S ")
                        .damageInputs()
                        .source(0, 2)
                        .shaped(blocks.get(Metal.BlockType.BLOCK).get(), 8);

                recipe()
                        .input('B', ingredientOf(metal, Metal.BlockType.BLOCK))
                        .pattern("BBB")
                        .shaped(blocks.get(Metal.BlockType.BLOCK_SLAB).get(), 6);

                recipe()
                        .input('B', ingredientOf(metal, Metal.BlockType.BLOCK))
                        .pattern("B  ", "BB ")
                        .shaped(blocks.get(Metal.BlockType.BLOCK_STAIRS).get(), 4);
                //region Unused cut block recipes
                /*
                recipe()
                        .input(CoreBlocks.METALS.get(metal).get(Metal.BlockType.BLOCK).get())
                        .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                        .damageInputs()
                        .shapeless(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.CUT_BLOCK).get());

                recipe()
                        .input(CoreBlocks.METALS.get(metal).get(Metal.BlockType.BLOCK_SLAB).get())
                        .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                        .damageInputs()
                        .shapeless(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.CUT_BLOCK_SLAB).get());

                recipe()
                        .input(CoreBlocks.METALS.get(metal).get(Metal.BlockType.BLOCK_STAIRS).get())
                        .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                        .damageInputs()
                        .shapeless(CoreBlocks.CORE_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.CUT_BLOCK_STAIRS).get());
                 */
                //endregion
            }
        }
        //region Unused cut block recipes
        /*
        Stream.of(Metal.values()).forEach(metal -> {
            if (metal.defaultParts())
            {
                recipe()
                        .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.BLOCK).get())
                        .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                        .damageInputs()
                        .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.CUT_BLOCK).get());

                recipe()
                        .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.BLOCK_SLAB).get())
                        .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                        .damageInputs()
                        .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.CUT_BLOCK_SLAB).get());

                recipe()
                        .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.BLOCK_STAIRS).get())
                        .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                        .damageInputs()
                        .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.CUT_BLOCK_STAIRS).get());

                if (metal.weatheredParts()){
                    // exposed
                    recipe()
                            .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.EXPOSED_BLOCK).get())
                            .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                            .damageInputs()
                            .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.EXPOSED_CUT_BLOCK).get());

                    recipe()
                            .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.EXPOSED_BLOCK_SLAB).get())
                            .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                            .damageInputs()
                            .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.EXPOSED_CUT_BLOCK_SLAB).get());

                    recipe()
                            .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.EXPOSED_BLOCK_STAIRS).get())
                            .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                            .damageInputs()
                            .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.EXPOSED_CUT_BLOCK_STAIRS).get());

                    // weathered
                    recipe()
                            .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.WEATHERED_BLOCK).get())
                            .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                            .damageInputs()
                            .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.WEATHERED_CUT_BLOCK).get());

                    recipe()
                            .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.WEATHERED_BLOCK_SLAB).get())
                            .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                            .damageInputs()
                            .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.WEATHERED_CUT_BLOCK_SLAB).get());

                    recipe()
                            .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.WEATHERED_BLOCK_STAIRS).get())
                            .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                            .damageInputs()
                            .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.WEATHERED_CUT_BLOCK_STAIRS).get());

                    // oxidized
                    recipe()
                            .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.OXIDIZED_BLOCK).get())
                            .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                            .damageInputs()
                            .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.OXIDIZED_CUT_BLOCK).get());

                    recipe()
                            .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.OXIDIZED_BLOCK_SLAB).get())
                            .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                            .damageInputs()
                            .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.OXIDIZED_CUT_BLOCK_SLAB).get());

                    recipe()
                            .input(TFCBlocks.METALS.get(metal).get(Metal.BlockType.OXIDIZED_BLOCK_STAIRS).get())
                            .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                            .damageInputs()
                            .shapeless(CoreBlocks.TFC_CUSTOM_METAL_BLOCKS.get(metal).get(CoreMetals.BlockType.OXIDIZED_CUT_BLOCK_STAIRS).get());
                }
            }
        });
         */
        //endregion

        //region Misc
        recipe()
                .input(Ingredient.of(Tags.Items.RODS_WOODEN))
                .input(Ingredient.of(CoreItems.SNOW_SHOVEL_HEAD.get()))
                .copyForging()
                .shapeless(CoreItems.SNOW_SHOVEL.get());

        recipe()
                .input('#', TFCItems.METAL_ITEMS.get(Metal.COPPER).get(Metal.ItemType.INGOT))
                .pattern("###", "###", "###")
                .shaped(Blocks.COPPER_BLOCK);

        recipe()
                .input(Ingredient.of(TFCItems.POWDERS.get(Powder.KAOLINITE)))
                .input(Ingredient.of(TFCItems.POWDERS.get(Powder.KAOLINITE)))
                .input(Ingredient.of(TFCItems.POWDERS.get(Powder.KAOLINITE)))
                .input(Ingredient.of(TFCItems.POWDERS.get(Powder.KAOLINITE)))
                .input(Ingredient.of(TFCItems.POWDERS.get(Powder.KAOLINITE)))
                .input(Ingredient.of(TFCItems.POWDERS.get(Powder.KAOLINITE)))
                .input(Ingredient.of(TFCItems.POWDERS.get(Powder.KAOLINITE)))
                .input(Ingredient.of(TFCItems.POWDERS.get(Powder.KAOLINITE)))
                .input(Ingredient.of(Items.REDSTONE))
                .shapeless(CoreItems.SIMPLE_ITEMS.get(CoreSimpleItems.RAW_ALUMINIUM_MIXTURE).get(), 4);

        //endregion
    }

    private void generateCeramic()
    {
        for (CoreClay clayType : CoreClay.values())
        {
            final Map<CoreClay.ItemType, DeferredHolder<Item, Item>> ITEM_MAP = CoreItems.CERAMICS.get(clayType);
            final Map<CoreClay.BlockType, DeferredHolder<Block, Block>> BLOCK_MAP = CoreBlocks.CERAMIC_BLOCKS.get(clayType);
            final CoreDecorationBlockHolder BRICK_BLOCKS = CoreBlocks.CERAMIC_DECORATION_BLOCKS.get(clayType).get(CoreClay.BlockType.BRICKS);

            recipe()
                    .input('B', ITEM_MAP.get(CoreClay.ItemType.BRICK).get())
                    .input('M', TFCItems.MORTAR.asItem())
                    .pattern("BMB", "MBM", "BMB")
                    .shaped(BLOCK_MAP.get(CoreClay.BlockType.BRICKS).get(), 2);

            recipe()
                    .input('B', BLOCK_MAP.get(CoreClay.BlockType.BRICKS).get())
                    .pattern("BBB")
                    .shaped(BRICK_BLOCKS.slab().get(), 6);

            recipe()
                    .input('B', BLOCK_MAP.get(CoreClay.BlockType.BRICKS).get())
                    .pattern("B  ", "BB ")
                    .shaped(BRICK_BLOCKS.stair().get(), 4);

            recipe()
                    .input('B', BLOCK_MAP.get(CoreClay.BlockType.BRICKS).get())
                    .pattern("BBB", "BBB")
                    .shaped(BRICK_BLOCKS.wall().get(), 6);

            recipe("recycling_1")
                    .input(CoreTags.Items.CLAY_RECYCLING_1.get(clayType))
                    .shapeless(clayType.getClayBallItem().get(), 1);

            recipe("recycling_5")
                    .input(CoreTags.Items.CLAY_RECYCLING_5.get(clayType))
                    .shapeless(clayType.getClayBallItem().get(), 4);

            if (!clayType.hasReducedSet())
            {
                recipe()
                        .input('B', clayType.getClayBallItem().get())
                        .pattern("BB", "BB")
                        .shaped(BLOCK_MAP.get(CoreClay.BlockType.CLAY_BLOCK).get(), 1);
            }
        }
    }

    private void generateWood()
    {
        //region Spectrum Wood
        for (SpectrumWood woodType : SpectrumWood.values())
        {
            final var blocks = CoreBlocks.DEEPER_DOWN_WOODS.get(woodType);
            final var lumber = CoreItems.LUMBER.get(woodType).get();
            final var planks = woodType.getBlock(Wood.BlockType.PLANKS).get();
            final var slab = woodType.getBlock(Wood.BlockType.SLAB).get();
            final var stairs = woodType.getBlock(Wood.BlockType.STAIRS).get();
            final var strippedLog = woodType.getBlock(Wood.BlockType.STRIPPED_LOG).get();

            //region create recipes
            recipe(SPECTRUM_EXTRA, false)
                    .input('P', planks)
                    .input('L', lumber)
                    .pattern("PLP", "PLP")
                    .shaped(woodType.getBlock(Wood.BlockType.FENCE).get(), 8);

            recipe(SPECTRUM_EXTRA, false)
                    .input('P', planks)
                    .input('L', lumber)
                    .pattern("LPL", "LPL")
                    .shaped(woodType.getBlock(Wood.BlockType.FENCE_GATE).get(), 2);

            recipe().input('L', lumber).input('S', Tags.Items.RODS_WOODEN).pattern("LLL", "LSL", "L L").shaped(blocks.get(Wood.BlockType.LOOM).get());

            recipe("from_logs").
                            inputIsPrimary(TFCTags.Items.TOOLS_SAW)
                    .input(logsTagOf(woodType))
                    .damageInputs()
                    .shapeless(lumber, 8);

            recipe("from_planks")
                    .inputIsPrimary(TFCTags.Items.TOOLS_SAW)
                    .input(planks)
                    .damageInputs()
                    .shapeless(lumber, 4);

            recipe("from_stairs")
                    .inputIsPrimary(TFCTags.Items.TOOLS_SAW)
                    .input(stairs)
                    .damageInputs()
                    .shapeless(lumber, 3);

            recipe("from_slabs")
                    .inputIsPrimary(TFCTags.Items.TOOLS_SAW)
                    .input(slab)
                    .damageInputs()
                    .shapeless(lumber, 2);

            recipe(SPECTRUM_EXTRA, false).to2x2(lumber, planks, 1);

            recipe(SPECTRUM_EXTRA, false)
                    .input('L', lumber)
                    .pattern("LL")
                    .shaped(woodType.getBlock(Wood.BlockType.PRESSURE_PLATE).get());

            recipe()
                    .input('F', Tags.Items.FEATHERS)
                    .input('D', Tags.Items.DYES_BLACK)
                    .input('S', slab)
                    .input('W', planks)
                    .pattern("F D", "SSS", "W W")
                    .shaped(blocks.get(Wood.BlockType.SCRIBING_TABLE).get());

            recipe()
                    .input('S', Tags.Items.TOOLS_SHEAR)
                    .input('L', Tags.Items.LEATHERS)
                    .input('P', planks)
                    .input('G', woodType.getBlock(Wood.BlockType.LOG).get())
                    .pattern(" LS", "PPP", "G G")
                    .shaped(blocks.get(Wood.BlockType.SEWING_TABLE).get());

            recipe()
                    .input('L', lumber)
                    .input('P', planks)
                    .input('S', Tags.Items.RODS_WOODEN)
                    .pattern("PPP", "L L", "S S")
                    .shaped(blocks.get(Wood.BlockType.SHELF).get(), 2);

            recipe(SPECTRUM_EXTRA, false)
                    .input('#', planks)
                    .pattern("###")
                    .shaped(slab, 6);

            recipe(SPECTRUM_EXTRA, false)
                    .input('#', planks)
                    .pattern("#  ", "## ", "###")
                    .shaped(stairs, 8);

            recipe()
                    .input('L', lumber)
                    .input('S', Tags.Items.RODS_WOODEN)
                    .pattern("  S", " SL", "SLL")
                    .shaped(blocks.get(Wood.BlockType.SLUICE).get());

            recipe()
                    .input('L', logsTagOf(woodType))
                    .input('S', TFCTags.Items.TOOLS_SAW)
                    .pattern("LS", "L ")
                    .damageInputs()
                    .source(0, 1)
                    .shaped(CoreItems.SUPPORTS.get(woodType).get(), 8);

            recipe()
                    .input('S', strippedLog)
                    .input('L', lumber)
                    .pattern("SLS", "L L", "SLS")
                    .shaped(blocks.get(Wood.BlockType.CRATE).get(), 1);

            recipe()
                    .input('L', lumber)
                    .pattern("LLL", "   ", "LLL")
                    .shaped(blocks.get(Wood.BlockType.TOOL_RACK).get());

            //recipe().to2x2(planks, blocks.get(Wood.BlockType.WORKBENCH), 1);

            recipe()
                    .input('L', lumber)
                    .pattern("L L", "L L", "LLL")
                    .shaped(blocks.get(Wood.BlockType.BARREL).get());

            if (woodType.isNoxfungi() || woodType == SpectrumWood.WEEPING_GALA)
            {
                recipe(SPECTRUM_EXTRA, false)
                        .input('L', lumber)
                        .pattern("LL", "LL", "LL")
                        .shaped(woodType.getBlock(Wood.BlockType.DOOR).get());

                recipe(SPECTRUM_EXTRA, false)
                        .input('L', lumber)
                        .pattern("LLL", "LLL")
                        .shaped(woodType.getBlock(Wood.BlockType.TRAPDOOR).get(), 2);
            }
            //endregion

            //region remove recipes
            if (woodType.isNoxfungi() && woodType != SpectrumWood.WEEPING_GALA)
            {
                final String name = woodType.getSerializedName().replace("_noxwood", "");
                remove("spectrum:crafting_table/noxwood/" + name + "_planks");
                remove("spectrum:crafting_table/noxwood/" + name + "_stairs");
                remove("spectrum:crafting_table/noxwood/" + name + "_slab");
                remove("spectrum:crafting_table/noxwood/" + name + "_door");
                remove("spectrum:crafting_table/noxwood/" + name + "_trapdoor");
                remove("spectrum:crafting_table/noxwood/" + name + "_fence");
                remove("spectrum:crafting_table/noxwood/" + name + "_fence_gate");
                remove("spectrum:crafting_table/noxwood/" + name + "_pressure_plate");
            }

            if (woodType == SpectrumWood.WEEPING_GALA)
            {
                remove("spectrum:crafting_table/" + woodType.getSerializedName() + "/planks");
                remove("spectrum:crafting_table/" + woodType.getSerializedName() + "/stairs");
                remove("spectrum:crafting_table/" + woodType.getSerializedName() + "/slab");
                remove("spectrum:crafting_table/" + woodType.getSerializedName() + "/door");
                remove("spectrum:crafting_table/" + woodType.getSerializedName() + "/trapdoor");
                remove("spectrum:crafting_table/" + woodType.getSerializedName() + "/fence");
                remove("spectrum:crafting_table/" + woodType.getSerializedName() + "/gate");
                remove("spectrum:crafting_table/" + woodType.getSerializedName() + "/pressure_plate");
            }

            if (!woodType.isNoxfungi())
            {
                remove("spectrum:crafting_table/colored_wood/" + woodType.getSerializedName() + "_planks");
                remove("spectrum:crafting_table/colored_wood/" + woodType.getSerializedName() + "_plank_stairs");
                remove("spectrum:crafting_table/colored_wood/" + woodType.getSerializedName() + "_plank_slab");
                remove("spectrum:crafting_table/colored_wood/" + woodType.getSerializedName() + "_plank_fence");
                remove("spectrum:crafting_table/colored_wood/" + woodType.getSerializedName() + "_plank_fence_gate");
                remove("spectrum:crafting_table/colored_wood/" + woodType.getSerializedName() + "_plank_pressure_plate");
            }
            //endregion
        }
        //endregion

        //region boards and shutters
        for (SpectrumWood wood : SpectrumWood.values())
        {
            recipe().input('X', CoreItems.LUMBER.get(wood).get()).pattern("XXX", "XXX", "XXX").shaped(CoreBlocks.SPECTRUM_WOOD_BOARDS.get(wood).get(), 1);
            recipe().input(Ingredient.of(CoreBlocks.SPECTRUM_WOOD_BOARDS.get(wood).get())).shapeless(new ItemStack(CoreItems.LUMBER.get(wood).get(), 9));
            recipe()
                    .input('X', CoreItems.LUMBER.get(wood).get())
                    .input('S', Items.STICK)
                    .input('B', TFCItems.BRASS_MECHANISMS)
                    .pattern("XSX", "XSX", "XBX")
                    .shaped(CoreBlocks.SPECTRUM_WOOD_SHUTTERS.get(wood).get(), 16);
        }

        for (Wood wood : Wood.values())
        {
            recipe().input('X', TFCItems.LUMBER.get(wood).get()).pattern("XXX", "XXX", "XXX").shaped(CoreBlocks.TFC_WOOD_BOARDS.get(wood).get(), 1);
            recipe().input(Ingredient.of(CoreBlocks.TFC_WOOD_BOARDS.get(wood).get())).shapeless(new ItemStack(TFCItems.LUMBER.get(wood).get(), 9));
            recipe()
                    .input('X', TFCItems.LUMBER.get(wood).get())
                    .input('S', Items.STICK)
                    .input('B', TFCItems.BRASS_MECHANISMS)
                    .pattern("XSX", "XSX", "XBX")
                    .shaped(CoreBlocks.TFC_WOOD_SHUTTERS.get(wood).get(), 16);
        }
        for (AFCWood wood : AFCWood.values())
        {
            recipe().input('X', AFCItems.LUMBER.get(wood).get()).pattern("XXX", "XXX", "XXX").shaped(CoreBlocks.AFC_WOOD_BOARDS.get(wood).get(), 1);
            recipe().input(Ingredient.of(CoreBlocks.AFC_WOOD_BOARDS.get(wood).get())).shapeless(new ItemStack(AFCItems.LUMBER.get(wood).get(), 9));
            recipe()
                    .input('X', AFCItems.LUMBER.get(wood).get())
                    .input('S', Items.STICK)
                    .input('B', TFCItems.BRASS_MECHANISMS)
                    .pattern("XSX", "XSX", "XBX")
                    .shaped(CoreBlocks.AFC_WOOD_SHUTTERS.get(wood).get(), 16);
        }
        //endregion

        //region Misc
        for (Wood woodType : Wood.values())
        {
            recipe("from_supports")
                .input(woodType.getBlock(Wood.BlockType.HORIZONTAL_SUPPORT).get())
                .inputIsPrimary(TFCTags.Items.TOOLS_SAW)
                .damageInputs()
                .shapeless(TFCItems.LUMBER.get(woodType), 2);
        }

        for (AFCWood woodType : AFCWood.values())
        {
            recipe("from_supports")
                .input(woodType.getBlock(Wood.BlockType.HORIZONTAL_SUPPORT).get())
                .inputIsPrimary(TFCTags.Items.TOOLS_SAW)
                .damageInputs()
                .shapeless(AFCItems.LUMBER.get(woodType), 2);
        }

        for (SpectrumWood woodType : SpectrumWood.values())
        {
            recipe("from_supports")
                .input(woodType.getBlock(Wood.BlockType.HORIZONTAL_SUPPORT).get())
                .inputIsPrimary(TFCTags.Items.TOOLS_SAW)
                .damageInputs()
                .shapeless(CoreItems.LUMBER.get(woodType).get(), 2);
        }

        recipe()
                .input(Ingredient.of(Blocks.BAMBOO_BLOCK))
                .inputIsPrimary(TFCTags.Items.TOOLS_SAW)
                .damageInputs()
                .shapeless(Blocks.BAMBOO_PLANKS);

        recipe()
                .input('#', Blocks.BAMBOO_PLANKS)
                .input('S', Items.STICK)
                .pattern(" S ", "###", "###")
                .shaped(Items.BAMBOO_RAFT);

        recipe()
                .input(Ingredient.of(TFCTags.Items.WORKBENCHES))
                .inputIsPrimary(TFCTags.Items.TOOLS_SAW)
                .damageInputs()
                .shapeless(Blocks.CRAFTING_TABLE);
        //endregion
    }

    private void generateRock()
    {
        for (CoreRocks rockType : CoreRocks.values())
        {
            final var MAP = CoreBlocks.ROCK_BLOCKS.get(rockType);
            final var BRICK_ITEM = CoreItems.BRICKS.get(rockType).get();
            final var RAW_BLOCK = CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).value();

            recipe()
                    .input('X', BRICK_ITEM)
                    .input('M', TFCItems.MORTAR)
                    .pattern("X X", "MXM")
                    .shaped(MAP.get(Rock.BlockType.AQUEDUCT).get(), 2);

            recipe()
                    .input(Ingredient.of(MAP.get(Rock.BlockType.LOOSE).get(), MAP.get(Rock.BlockType.MOSSY_LOOSE).get()))
                    .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                    .damageInputs()
                    .shapeless(BRICK_ITEM);

            recipe(BRICK_BLOCK_EXTRA, false).bricksWithMortar(BRICK_ITEM, CategoryUtil.CoreRock.TO_BRICK_BLOCK.get(rockType).value(), 4);

            recipe()
                    .input(MAP.get(Rock.BlockType.COBBLE).get())
                    .shapeless(MAP.get(Rock.BlockType.LOOSE).get(), 4);

            recipe().bricksWithMortar(RAW_BLOCK, MAP.get(Rock.BlockType.HARDENED).get(), 2);

            recipe().to2x2(MAP.get(Rock.BlockType.LOOSE).get(), MAP.get(Rock.BlockType.COBBLE).get(), 1);

            recipe()
                    .input(MAP.get(Rock.BlockType.MOSSY_COBBLE).get())
                    .shapeless(MAP.get(Rock.BlockType.MOSSY_LOOSE).get(), 4);

            recipe().to2x2(MAP.get(Rock.BlockType.MOSSY_LOOSE).get(), MAP.get(Rock.BlockType.MOSSY_COBBLE).get(), 1);


            CoreBlocks.ROCK_DECORATIONS.get(rockType).forEach((type, decorations) -> addDecorations(MAP.get(type).get(), decorations));

            recipe("from_slabs")
                    .input(rockType.getSlab(Rock.BlockType.COBBLE).get())
                    .shapeless(MAP.get(Rock.BlockType.LOOSE).get(), 2);

            recipe("from_slabs")
                    .input(rockType.getSlab(Rock.BlockType.MOSSY_COBBLE).get())
                    .shapeless(MAP.get(Rock.BlockType.MOSSY_LOOSE).get(), 2);

            recipe("from_stairs")
                    .input(rockType.getStair(Rock.BlockType.COBBLE).get())
                    .shapeless(MAP.get(Rock.BlockType.LOOSE).get(), 3);

            recipe("from_stairs")
                    .input(rockType.getStair(Rock.BlockType.MOSSY_COBBLE).get())
                    .shapeless(MAP.get(Rock.BlockType.MOSSY_LOOSE).get(), 3);

            recipe("from_walls")
                    .input(rockType.getWall(Rock.BlockType.COBBLE).get())
                    .shapeless(MAP.get(Rock.BlockType.LOOSE).get(), 4);

            recipe("from_walls")
                    .input(rockType.getWall(Rock.BlockType.MOSSY_COBBLE).get())
                    .shapeless(MAP.get(Rock.BlockType.MOSSY_LOOSE).get(), 4);

            if (rockType.hasVariants())
            {
                recipe().useTool(TFCTags.Items.TOOLS_CHISEL, BRICK_ITEM, MAP.get(Rock.BlockType.BUTTON).get());
                recipe().useTool(TFCTags.Items.TOOLS_CHISEL, MAP.get(Rock.BlockType.BRICKS).get(), MAP.get(Rock.BlockType.CHISELED).get());
                recipe().useTool(TFCTags.Items.TOOLS_CHISEL, MAP.get(Rock.BlockType.RAW).get(), MAP.get(Rock.BlockType.SMOOTH).get());
                recipe().useTool(TFCTags.Items.TOOLS_HAMMER, MAP.get(Rock.BlockType.BRICKS).get(), MAP.get(Rock.BlockType.CRACKED_BRICKS).get());

                recipe()
                        .input('C', TFCTags.Items.TOOLS_CHISEL)
                        .input('X', BRICK_ITEM).pattern(" C", "XX")
                        .damageInputs()
                        .source(0, 1)
                        .shaped(MAP.get(Rock.BlockType.PRESSURE_PLATE).get());
            }
        }
    }

    private void generateFood()
    {
        recipe()
                .input(Ingredient.of(SpectrumBlocks.AMARANTH_BUSHEL.asItem()))
                .inputIsPrimary(TFCTags.Items.TOOLS_KNIFE)
                .damageInputs()
                .copyFood()
                .extraProduct(TFCItems.STRAW)
                .shapeless(SpectrumItems.AMARANTH_GRAINS);

        recipe(MANUAL_ONLY)
                .input(Ingredient.of(FLItems.FOODS.get(FLFood.MILK_CURD)))
                .inputIsPrimary(TFCItems.MOLDS.get(Metal.ItemType.INGOT))
                .copyFood()
                .shapeless(CoreItems.FOODS.get(CoreFoods.General.BRIE).get());

        //region FirmaLife
        recipe()
                .input(Ingredient.of(FLItems.BEESWAX))
                .input(Ingredient.of(FLItems.FOODS.get(FLFood.RAW_HONEY)))
                .shapeless(Items.HONEYCOMB);

        recipe("from_block")
                .input(Ingredient.of(Blocks.HONEY_BLOCK))
                .shapeless(FLItems.FOODS.get(FLFood.RAW_HONEY), 4);

        recipe()
                .input('#', FLItems.FOODS.get(FLFood.RAW_HONEY))
                .pattern("##", "##")
                .shaped(Blocks.HONEY_BLOCK);

        recipe()
                .input(Ingredient.of(Blocks.FLOWER_POT))
                .input(Ingredient.of(TFCTags.Items.SWEETENERS))
                .input(Ingredient.of(TFCTags.Items.SWEETENERS))
                .input(Ingredient.of(TFCTags.Items.SWEETENERS))
                .input(Ingredient.of(TFCTags.Items.SWEETENERS))
                .shapeless(CauponaData.References.Items.SUGAR_SPICE_JAR.value());
        //endregion
    }

    private void generateMisc()
    {
        recipe("from_cotton_boll")
                .input(Ingredient.of(ModItems.COTTON_BOLL))
                .inputIsPrimary(TFCItems.SPINDLE)
                .damageInputs()
                .shapeless(Items.STRING, 6);

        recipe()
                .input(Ingredient.of(Items.BRICK))
                .inputIsPrimary(TFCTags.Items.TOOLS_CHISEL)
                .damageInputs()
                .shapeless(CauponaData.References.Items.LATERES.value());

        recipe("small_hide")
                .input(Ingredient.of(Tags.Items.STRINGS))
                .input(Ingredient.of(TFCItems.HIDES.get(HideItemType.RAW).get(HideItemType.Size.SMALL)))
                .input(Ingredient.of(TFCItems.HIDES.get(HideItemType.RAW).get(HideItemType.Size.SMALL)))
                .input(Ingredient.of(TFCItems.HIDES.get(HideItemType.RAW).get(HideItemType.Size.SMALL)))
                .shapeless(Items.BUNDLE);

        recipe("mixed_hide")
                .input(Ingredient.of(Tags.Items.STRINGS))
                .input(Ingredient.of(TFCItems.HIDES.get(HideItemType.RAW).get(HideItemType.Size.MEDIUM)))
                .input(Ingredient.of(TFCItems.HIDES.get(HideItemType.RAW).get(HideItemType.Size.SMALL)))
                .shapeless(Items.BUNDLE);

        recipe("large_hide")
                .input(Ingredient.of(Tags.Items.STRINGS))
                .input(Ingredient.of(TFCItems.HIDES.get(HideItemType.RAW).get(HideItemType.Size.LARGE)))
                .shapeless(Items.BUNDLE);

        recipe("leather")
                .input(Ingredient.of(Tags.Items.STRINGS))
                .input(Ingredient.of(Items.LEATHER))
                .shapeless(Items.BUNDLE);

        recipe(MANUAL_ONLY)
                .input(Ingredient.of(TFCItems.MOLDS.get(Metal.ItemType.INGOT)))
                .inputIsPrimary(TFCTags.Items.TOOLS_HAMMER)
                .damageInputs()
                .shapeless(CoreItems.BRICK_MOLD.get());

        recipe(MANUAL_ONLY)
                .input(Ingredient.of(AllItems.BLAZE_CAKE_BASE))
                .input(FluidContentIngredient.of(Fluids.LAVA, 250))
                .shapeless(AllItems.BLAZE_CAKE);

        recipe()
                .input('#', AllItems.EMPTY_BLAZE_BURNER)
                .input('P', Items.BLAZE_POWDER)
                .pattern("PPP", "P#P", "PPP")
                .shaped(AllBlocks.BLAZE_BURNER);

        recipe()
                .input(Ingredient.of(TFCTags.Items.AXLES))
                .input(Ingredient.of(Items.CLAY_BALL))
                .input(Ingredient.of(Items.CLAY_BALL))
                .input(Ingredient.of(TFCItems.POWDERS.get(Powder.KAOLINITE)))
                .shapeless(CoreItems.SIMPLE_ITEMS.get(CoreSimpleItems.UNFIRED_SHAFT).get(), 4);
    }

    private void addDecorations(ItemLike input, CoreDecorationBlockHolder output)
    {
        recipe().input('#', input).pattern("###").shaped(output.slab().get(), 6);
        recipe().input('#', input).pattern("#  ", "## ").shaped(output.stair().get(), 4);
        recipe().input('#', input).pattern("###", "###").shaped(output.wall().get(), 6);
    }

    private Builder recipe()
    {
        return new Builder((name, r) ->
        {
            if (name != null) add(name, r);
            else add(r);
        });
    }

    private Builder recipe(String suffix)
    {
        return recipe(suffix, true);
    }

    private Builder recipe(String addition, boolean after)
    {
        return new Builder((name, r) ->
        {
            assert name == null : "Cannot use a named recipe and recipe(String suffix) at the same time!";
            if (after)
            {
                assert !addition.startsWith("_") : "recipe(String addition) shouldn't start with an '_' if its a suffix, it is added for you!";
                add(nameOf(r.getResultItem(lookup()).getItem()) + "_" + addition, r);
            }
            else
            {
                assert !addition.endsWith("/") : "recipe(String addition) shouldn't end with an '/' if its a prefix, it is added for you!";
                add(addition + "/" + nameOf(r.getResultItem(lookup()).getItem()) , r);
            }
        });
    }
}
