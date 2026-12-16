package net.gourmand.core.datagen.recipes.create;

import architectspalette.core.registry.APBlocks;
import com.eerussianguy.firmalife.common.blocks.FLFluids;
import com.eerussianguy.firmalife.common.items.FLItems;
import com.eerussianguy.firmalife.common.util.FLMetal;
import com.simibubi.create.api.data.recipe.CompactingRecipeGen;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import net.dries007.tfc.common.blocks.SandstoneBlockType;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.soil.SandBlockType;
import net.dries007.tfc.common.fluids.TFCFluids;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreFluids;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CategoryUtil;
import net.gourmand.core.registry.category.CoreMetals;
import net.gourmand.core.registry.category.CoreRocks;
import net.gourmand.core.registry.category.QuarkData;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.FlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.violetmoon.quark.content.building.module.MidoriModule;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;

@SuppressWarnings("SameParameterValue")
public class CompactingRecipes extends CompactingRecipeGen
{

    public CompactingRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries, AncientGroundCore.MOD_ID);
        compactingRecipes();
    }

    public void compactingRecipes()
    {
        generateMetal();
        generateGlass();
        generateMisc();
    }

    private void generateMetal()
    {
        for(CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            final DeferredHolder<Item, Item> INGOT = CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.INGOT);
            final DeferredHolder<Item, Item> DOUBLE_INGOT = CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_INGOT);
            final DeferredHolder<Item, Item> SHEET = CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.SHEET);
            final DeferredHolder<Item, Item> DOUBLE_SHEET = CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_SHEET);

            create(
                    DOUBLE_INGOT.getId().getPath(), b -> b
                            .require(INGOT.get())
                            .require(INGOT.get())
                            .require(TFCItems.POWDERS.get(Powder.FLUX))
                            .requiresHeat(HeatCondition.HEATED)
                            .output(DOUBLE_INGOT.get())
            );

            create(
                    DOUBLE_SHEET.getId().getPath(), b -> b
                            .require(SHEET.get())
                            .require(SHEET.get())
                            .require(TFCItems.POWDERS.get(Powder.FLUX))
                            .requiresHeat(HeatCondition.HEATED)
                            .output(DOUBLE_SHEET.get())
            );

            create(
                    SHEET.getId().getPath(), b -> b
                            .require(metalType.getFlowingFluid(), 200)
                            .requiresHeat(HeatCondition.HEATED)
                            .output(SHEET.get())
            );
        }

        for(Metal metalType : Metal.values())
        {
            if (metalType.defaultParts())
            {
                final TFCItems.ItemId INGOT = TFCItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.INGOT);
                final TFCItems.ItemId DOUBLE_INGOT = TFCItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_INGOT);
                final TFCItems.ItemId SHEET = TFCItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.SHEET);
                final TFCItems.ItemId DOUBLE_SHEET = TFCItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_SHEET);
                final FlowingFluid FLUID = TFCFluids.METALS.get(metalType).getSource();

                create(
                        DOUBLE_INGOT.getId().getPath(), b -> b
                                .require(INGOT.get())
                                .require(INGOT.get())
                                .require(TFCItems.POWDERS.get(Powder.FLUX))
                                .requiresHeat(HeatCondition.HEATED)
                                .output(DOUBLE_INGOT.get())
                );

                create(
                        DOUBLE_SHEET.getId().getPath(), b -> b
                                .require(SHEET.get())
                                .require(SHEET.get())
                                .require(TFCItems.POWDERS.get(Powder.FLUX))
                                .requiresHeat(HeatCondition.HEATED)
                                .output(DOUBLE_SHEET.get())
                );

                if (metalType != Metal.WROUGHT_IRON)
                {
                    create(
                            SHEET.getId().getPath(), b -> b
                                    .require(FLUID, 200)
                                    .requiresHeat(HeatCondition.HEATED)
                                    .output(SHEET.get())
                    );
                }
            }
        }

        for(FLMetal metalType : FLMetal.values())
        {
            final TFCItems.ItemId INGOT = FLItems.METAL_ITEMS.get(metalType).get(FLMetal.ItemType.INGOT);
            final TFCItems.ItemId DOUBLE_INGOT = FLItems.METAL_ITEMS.get(metalType).get(FLMetal.ItemType.DOUBLE_INGOT);
            final TFCItems.ItemId SHEET = FLItems.METAL_ITEMS.get(metalType).get(FLMetal.ItemType.SHEET);
            final TFCItems.ItemId DOUBLE_SHEET = FLItems.METAL_ITEMS.get(metalType).get(FLMetal.ItemType.DOUBLE_SHEET);
            final FlowingFluid FLUID = FLFluids.METALS.get(metalType).getSource();

            create(
                    DOUBLE_INGOT.getId().getPath(), b -> b
                            .require(INGOT.get())
                            .require(INGOT.get())
                            .require(TFCItems.POWDERS.get(Powder.FLUX))
                            .requiresHeat(HeatCondition.HEATED)
                            .output(DOUBLE_INGOT.get())
            );

            create(
                    DOUBLE_SHEET.getId().getPath(), b -> b
                            .require(SHEET.get())
                            .require(SHEET.get())
                            .require(TFCItems.POWDERS.get(Powder.FLUX))
                            .requiresHeat(HeatCondition.HEATED)
                            .output(DOUBLE_SHEET.get())
            );

            create(
                    SHEET.getId().getPath(), b -> b
                            .require(FLUID, 200)
                            .requiresHeat(HeatCondition.HEATED)
                            .output(SHEET.get())
            );
        }
    }

    private void generateGlass()
    {
        for (DyeColor color : DyeColor.values())
        {
            create(
                    AncientGroundCore.location("molten_glass/" + color.getSerializedName()), b -> b
                            .require(CoreFluids.COLORED_GLASS.get(color).getSource(), 800)
                            .output(CoreBlocks.COLORED_MOLTEN_GLASS.get(color).get())
            );
        }
        create(
                AncientGroundCore.location("molten_glass/clear"), b -> b
                        .require(CoreFluids.CLEAR_GLASS.getSource(), 800)
                        .output(CoreBlocks.CLEAR_MOLTEN_GLASS.get())
        );
    }

    private void generateMisc()
    {
        for (DyeColor color : DyeColor.values())
        {
            create(
                    AncientGroundCore.location("dye/" + color.getSerializedName()), b -> b
                            .require(TFCFluids.COLORED_FLUIDS.get(color).getSource(), 1000)
                            .output(CategoryUtil.Color.TO_DYE.get(color))
                            .requiresHeat(HeatCondition.HEATED)
            );
        }

        for (SandBlockType color : SandBlockType.values())
        {
            create(
                    AncientGroundCore.location("sand/" + color.name().toLowerCase(Locale.ROOT)), b -> b
                            .require(TFCBlocks.SAND.get(color).get())
                            .require(TFCBlocks.SAND.get(color).get())
                            .output(TFCBlocks.SANDSTONE.get(color).get(SandstoneBlockType.RAW))
            );
        }

        createSimpleCompacted("heavy_bricks/stone_bricks", Blocks.STONE_BRICKS.asItem(), APBlocks.HEAVY_STONE_BRICKS.get().asItem());
        createSimpleCompacted("heavy_bricks/cracked_stone_bricks", Blocks.CRACKED_STONE_BRICKS.asItem(), APBlocks.HEAVY_CRACKED_STONE_BRICKS.get().asItem());
        createSimpleCompacted("heavy_bricks/mossy_stone_bricks", CoreBlocks.ROCK_BLOCKS.get(CoreRocks.ARGILLITE).get(Rock.BlockType.MOSSY_BRICKS).get().asItem(), APBlocks.HEAVY_MOSSY_STONE_BRICKS.get().asItem());
        createSimpleCompacted("heavy_bricks/end_stone_bricks", Blocks.END_STONE_BRICKS.asItem(), APBlocks.HEAVY_END_STONE_BRICKS.get().asItem());
        createSimpleCompacted("heavy_bricks/cracked_end_stone_bricks", APBlocks.CRACKED_END_STONE_BRICKS.get().asItem(), APBlocks.HEAVY_CRACKED_END_STONE_BRICKS.get().asItem());
        createSimpleCompacted("heavy_bricks/calcite", Blocks.CALCITE.asItem(), APBlocks.HEAVY_CALCITE_BRICKS.get().asItem());
        createSimpleCompacted("heavy_bricks/tuff", TFCBlocks.ROCK_BLOCKS.get(Rock.TUFF).get(Rock.BlockType.RAW).asItem(), APBlocks.HEAVY_TUFF_BRICKS.get().asItem());
        createSimpleCompacted("heavy_bricks/dripstone_block", Blocks.DRIPSTONE_BLOCK.asItem(), APBlocks.HEAVY_DRIPSTONE_BRICKS.get().asItem());

        createSimpleCompacted("stone/soapstone", TFCBlocks.SANDSTONE.get(SandBlockType.WHITE).get(SandstoneBlockType.RAW).asItem(), CoreRocks.SOAPSTONE.getBlock(Rock.BlockType.RAW).get().asItem());
        createSimpleCompacted("stone/travertine", TFCBlocks.SANDSTONE.get(SandBlockType.BROWN).get(SandstoneBlockType.RAW).asItem(), CoreRocks.TRAVERTINE.getBlock(Rock.BlockType.RAW).get().asItem());
        createSimpleCompacted("stone/red_sandstone", TFCBlocks.SANDSTONE.get(SandBlockType.RED).get(SandstoneBlockType.RAW).asItem(), CoreRocks.RED_SANDSTONE.getBlock(Rock.BlockType.RAW).get().asItem());
        createSimpleCompacted("stone/sandstone", TFCBlocks.SANDSTONE.get(SandBlockType.YELLOW).get(SandstoneBlockType.RAW).asItem(), CoreRocks.SANDSTONE.getBlock(Rock.BlockType.RAW).get().asItem());
        createSimpleCompacted("stone/greywacke", TFCBlocks.SANDSTONE.get(SandBlockType.BLACK).get(SandstoneBlockType.RAW).asItem(), CoreRocks.GREYWACKE.getBlock(Rock.BlockType.RAW).get().asItem());

        create(
                AncientGroundCore.location("midori"), b -> b
                        .require(MidoriModule.moss_paste)
                        .require(MidoriModule.moss_paste)
                        .require(MidoriModule.moss_paste)
                        .require(MidoriModule.moss_paste)
                        .output(QuarkData.References.Blocks.MIDORI_BLOCK.asItem())
        );
    }


    private void createSimpleCompacted(String name, Item input, Item output)
    {
        createSimpleCompacted(name, input, output, false);
    }

    private void createSimpleCompacted(String name, Item input, Item output, boolean heated)
    {
        create(AncientGroundCore.location(name), b -> b
                .require(input)
                .output(output)

        );
    }
}
