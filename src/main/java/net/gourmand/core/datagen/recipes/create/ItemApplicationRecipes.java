package net.gourmand.core.datagen.recipes.create;

import com.eerussianguy.firmalife.common.blocks.FLBlocks;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.ItemApplicationRecipeGen;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.CategoryUtil;
import net.gourmand.core.registry.category.CoreMetals;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.violetmoon.quark.content.building.module.FramedGlassModule;
import rbasamoyai.createbigcannons.index.CBCBlocks;

import java.util.concurrent.CompletableFuture;

public class ItemApplicationRecipes extends ItemApplicationRecipeGen
{
    // the subdirectory the recipes are in
    private static final String CANNON_MOULD = "cannon_mould/";

    public ItemApplicationRecipes(PackOutput output, CompletableFuture<HolderLookup.Provider> registries)
    {
        super(output, registries, AncientGroundCore.MOD_ID);
        itemApplicationRecipes();
    }

    public void itemApplicationRecipes()
    {
        generateGlass();
        generateMisc();
    }

    private void generateGlass()
    {
        //region Colored glass
        for (DyeColor color : DyeColor.values())
        {
            Block framedGlassBlock = FramedGlassModule.blockMap.get(color).getBlock();

            Block glassBlock = CategoryUtil.Glass.COLOR_TO_VANILLA_GLASS.get(color);

            Block leadGlassBlock = CoreBlocks.COLOURED_LEAD_GLASS.get(color).get();

            create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "framed_glass/" + color.getSerializedName()), b -> b
                    .require(CoreBlocks.COLORED_MOLTEN_GLASS.get(color).get())
                    .require(TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.ROD))
                    .output(framedGlassBlock)
            );

            create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "glass/" + color.getSerializedName()), b -> b
                    .require(CoreBlocks.COLORED_MOLTEN_GLASS.get(color).get())
                    .require(TFCItems.POWDERS.get(Powder.FLUX))
                    .output(glassBlock)
            );

            create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "lead_glass/" + color.getSerializedName()), b -> b
                    .require(CoreBlocks.COLORED_MOLTEN_GLASS.get(color).get())
                    .require(CoreItems.METAL_ITEMS.get(CoreMetals.MetalType.LEAD).get(Metal.ItemType.ROD).get())
                    .output(leadGlassBlock)
            );
        }
        //endregion

        //region Clear glass
        create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "framed_glass/clear"), b -> b
                .require(CoreBlocks.CLEAR_MOLTEN_GLASS.get())
                .require(TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.ROD))
                .output(FramedGlassModule.framed_glass.getBlock())
        );

        create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "glass/clear"), b -> b
                .require(CoreBlocks.CLEAR_MOLTEN_GLASS.get())
                .require(TFCItems.POWDERS.get(Powder.FLUX))
                .output(Blocks.GLASS)
        );

        create(ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "lead_glass/clear"), b -> b
                .require(CoreBlocks.CLEAR_MOLTEN_GLASS.get())
                .require(CoreItems.METAL_ITEMS.get(CoreMetals.MetalType.LEAD).get(Metal.ItemType.ROD).get())
                .output(CoreBlocks.CLEAR_LEAD_GLASS.get())
        );
        //endregion
    }

    private void generateMisc()
    {
        create("tinted_glass", b -> b
            .require(CoreBlocks.CLEAR_MOLTEN_GLASS.get())
            .require(AllItems.POWDERED_OBSIDIAN)
            .output(Blocks.TINTED_GLASS)
        );

        create("copper_casing", b -> b
            .require(FLBlocks.TREATED_WOOD)
            .require(TFCItems.METAL_ITEMS.get(Metal.COPPER).get(Metal.ItemType.INGOT))
            .output(AllBlocks.COPPER_CASING)
        );

        create("andesite_casing", b -> b
            .require(FLBlocks.TREATED_WOOD)
            .require(TFCItems.METAL_ITEMS.get(Metal.STEEL).get(Metal.ItemType.INGOT))
            .output(AllBlocks.ANDESITE_CASING)
        );

        create("brass_casing", b -> b
            .require(FLBlocks.TREATED_WOOD)
            .require(TFCItems.METAL_ITEMS.get(Metal.BRASS   ).get(Metal.ItemType.INGOT))
            .output(AllBlocks.BRASS_CASING)
        );

        //region Cannon Moulds

        //region Main Line
        create(CANNON_MOULD + "logs_into_very_large_cast", b -> b
            .require(ItemTags.LOGS)
            .require(TFCTags.Items.TOOLS_CHISEL)
            .output(CBCBlocks.VERY_LARGE_CAST_MOULD)
        );

        create(CANNON_MOULD + "very_large_into_large", b -> b
            .require(CBCBlocks.VERY_LARGE_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
            .output(CBCBlocks.LARGE_CAST_MOULD)
        );

        create(CANNON_MOULD + "large_into_medium", b -> b
            .require(CBCBlocks.LARGE_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
            .output(CBCBlocks.MEDIUM_CAST_MOULD)
        );

        create(CANNON_MOULD + "medium_into_small", b -> b
            .require(CBCBlocks.MEDIUM_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
            .output(CBCBlocks.SMALL_CAST_MOULD)
        );

        create(CANNON_MOULD + "small_into_very_small", b -> b
            .require(CBCBlocks.SMALL_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
            .output(CBCBlocks.VERY_SMALL_CAST_MOULD)
        );

        create(CANNON_MOULD + "very_small_into_autocannon_breech", b -> b
            .require(CBCBlocks.VERY_SMALL_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
            .output(CBCBlocks.AUTOCANNON_BREECH_CAST_MOULD)
        );

        create(CANNON_MOULD + "autocannon_breech_into_autocannon_recoil_spring", b -> b
            .require(CBCBlocks.AUTOCANNON_BREECH_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
            .output(CBCBlocks.AUTOCANNON_RECOIL_SPRING_CAST_MOULD)
        );

        create(CANNON_MOULD + "autocannon_recoil_spring_into_autocannon_barrel", b -> b
            .require(CBCBlocks.AUTOCANNON_RECOIL_SPRING_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
            .output(CBCBlocks.AUTOCANNON_BARREL_CAST_MOULD)
        );

        create(CANNON_MOULD + "autocannon_barrel_into_air", b -> b
            .require(CBCBlocks.AUTOCANNON_BARREL_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
        );
        //endregion

        //region Breech Line
        create(CANNON_MOULD + "medium_into_sliding_breech", b -> b
            .require(CBCBlocks.MEDIUM_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_KNIFE)
            .output(CBCBlocks.SLIDING_BREECH_CAST_MOULD)
        );

        create(CANNON_MOULD + "sliding_breech_into_small", b -> b
            .require(CBCBlocks.SLIDING_BREECH_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_KNIFE)
            .output(CBCBlocks.SMALL_CAST_MOULD)
        );
        //endregion

        //region Cannon End Line
        create(CANNON_MOULD + "medium_into_cannon_end", b -> b
            .require(CBCBlocks.MEDIUM_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_CHISEL)
            .output(CBCBlocks.CANNON_END_CAST_MOULD)
        );

        create(CANNON_MOULD + "cannon_end_into_screw_breech", b -> b
            .require(CBCBlocks.CANNON_END_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
            .output(CBCBlocks.SCREW_BREECH_CAST_MOULD)
        );

        create(CANNON_MOULD + "screw_breech_into_air", b -> b
            .require(CBCBlocks.SCREW_BREECH_CAST_MOULD)
            .require(TFCTags.Items.TOOLS_SAW)
        );
        //endregion

        //endregion
    }
}
