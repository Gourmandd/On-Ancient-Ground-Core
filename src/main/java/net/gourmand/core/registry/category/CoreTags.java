package net.gourmand.core.registry.category;

import de.dafuqs.spectrum.SpectrumCommon;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.AncientGroundCore;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

import java.util.Locale;
import java.util.Map;

public class CoreTags
{
    public static class Fluids
    {
        public static final TagKey<Fluid> GLASS_MOLD_ACCEPTABLE = createFluidTag("molten_glass");
        public static final TagKey<Fluid> WROUGHT_IRON_BUCKET_ACCEPTABLE = createFluidTag("usable_in_wrought_iron_bucket");
        public static final TagKey<Fluid> FIRE_TOOL_MOLD_ACCEPTABLE = createFluidTag("usable_in_fire_tool_mold");

        private static TagKey<Fluid> createFluidTag(String name)
        {
            return TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, name));
        }
    }

    public static class Biomes
    {
        public static final TagKey<Biome> IN_DEEPER_DOWN = create("in_deeper_down");

        private static TagKey<Biome> create(String name)
        {
            return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, name));
        }
    }

    public static class Blocks
    {

        public static final TagKey<Block> SNOW_SHOVEL_MINEABLE = tag("snow_shovel_mineable");
        public static final TagKey<Block> MORTARED_COBBLE = tag("cobblestones/mortared");
        public static final TagKey<Block> GEMSTONE_BLOCKS = tag("gemstone_blocks");

        private static TagKey<Block> tag(String name, String key)
        {
            return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(name, key));
        }

        private static TagKey<Block> tag(String key)
        {
            return tag(AncientGroundCore.MOD_ID, key);
        }
    }

    public static class Items
    {
        public static final Map<CoreMetals.MetalType, TagKey<Item>> METAL_DOUBLE_INGOTS = Helpers.mapOf(
                CoreMetals.MetalType.class,
                metal -> tag("double_ingots/" + metal.getSerializedName())
        );
        public static final Map<CoreMetals.MetalType, TagKey<Item>> METAL_SHEETS = Helpers.mapOf(
                CoreMetals.MetalType.class,
                metal -> tag("sheets/" + metal.getSerializedName())
        );
        public static final Map<CoreMetals.MetalType, TagKey<Item>> METAL_DOUBLE_SHEETS = Helpers.mapOf(
                CoreMetals.MetalType.class,
                metal -> tag("double_sheets/" + metal.getSerializedName())
        );
        public static final Map<CoreClay, TagKey<Item>> CLAY_RECYCLING_5 = Helpers.mapOf(
                CoreClay.class,
                clay -> tag(AncientGroundCore.MOD_ID, "clay/" + clay.getSerializedName() + "/recycling_5")
        );
        public static final Map<CoreClay, TagKey<Item>> CLAY_RECYCLING_1 = Helpers.mapOf(
                CoreClay.class,
                clay -> tag(AncientGroundCore.MOD_ID, "clay/" + clay.getSerializedName() + "/recycling_1")
        );
        public static final Map<Metal.ItemType, TagKey<Item>> TOOL_HEADS = Helpers.mapOf(
                Metal.ItemType.class,
                tool -> (tool.hasMold() && tool != Metal.ItemType.INGOT),
                tool -> tag(AncientGroundCore.MOD_ID, "tool_heads/" + tool.name().toLowerCase(Locale.ROOT))
        );
        public static final Map<SpectrumWood, TagKey<Item>> SPECTRUM_COLORED_LOGS = Helpers.mapOf(
                SpectrumWood.class,
                wood -> (!wood.isNoxfungi() && wood != SpectrumWood.WEEPING_GALA),
                color -> tag(SpectrumCommon.MOD_ID, color.getSerializedName() + "_logs")
        );
        public static final Map<Ore, TagKey<Item>> TFC_ORE_MULTIBLOCK = Helpers.mapOf(
                Ore.class,
                ore -> tag("do_not_use_in_recipes/ore/" + ore.name().toLowerCase(Locale.ROOT))
        );
        public static final Map<CoreOres, TagKey<Item>> CORE_ORE_MULTIBLOCK = Helpers.mapOf(
                CoreOres.class,
                ore -> tag("do_not_use_in_recipes/ore/" + ore.getSerializedName())
        );

        public static final TagKey<Item> KAOLIN_CLAYS = tag(AncientGroundCore.MOD_ID, "kaolin_clay_blocks");
        public static final TagKey<Item> WEEPING_GALA_LOGS = tag(SpectrumCommon.MOD_ID, "weeping_gala_logs");
        public static final TagKey<Item> SLATE_NOXCAP_STEMS = tag(SpectrumCommon.MOD_ID, "slate_noxcap_stems");
        public static final TagKey<Item> IVORY_NOXCAP_STEMS = tag(SpectrumCommon.MOD_ID, "ivory_noxcap_stems");
        public static final TagKey<Item> CHESTNUT_NOXCAP_STEMS = tag(SpectrumCommon.MOD_ID, "chestnut_noxcap_stems");
        public static final TagKey<Item> EBONY_NOXCAP_STEMS = tag(SpectrumCommon.MOD_ID, "ebony_noxcap_stems");
        public static final TagKey<Item> BELLS = tag(AncientGroundCore.MOD_ID, "bells");
        public static final TagKey<Item> UNFIRED_VESSELS = tag(AncientGroundCore.MOD_ID, "unfired_vessels");
        public static final TagKey<Item> CLAY_BALLS = tag("clay_balls");
        public static final TagKey<Item> CLAY_BRICKS = tag("clay_bricks");
        public static final TagKey<Item> MORTARED_COBBLE = tag(AncientGroundCore.MOD_ID, "cobblestones/mortared");
        public static final TagKey<Item> MOLTEN_GLASS = tag(AncientGroundCore.MOD_ID, "molten_glass");
        public static final TagKey<Item> LEAD_GLASS = tag(AncientGroundCore.MOD_ID, "lead_glass");
        public static final TagKey<Item> LEAD_GLASS_PANES = tag(AncientGroundCore.MOD_ID, "lead_glass_panes");
        public static final TagKey<Item> MAGMA_BLOCKS = tag( "magma_blocks");

        public static final TagKey<Item> FULL_VEGETABLES = tag( "foods/full_vegetables");
        public static final TagKey<Item> ROOT_VEGETABLES = tag( "foods/root_vegetables");
        public static final TagKey<Item> RICE = tag( "foods/rice");
        public static final TagKey<Item> RED_MEAT = tag( "foods/red_meat");
        public static final TagKey<Item> MEATS = tag( "foods/meats");
        public static final TagKey<Item> EDIBLE_MUSHROOMS = tag( "foods/edible_mushrooms");
        public static final TagKey<Item> FISH = tag( "foods/fish");
        public static final TagKey<Item> GRAIN = tag( "foods/grain");
        public static final TagKey<Item> FOWL = tag( "foods/fowl");
        public static final TagKey<Item> BEEF = tag( "foods/beef");
        public static final TagKey<Item> SPICES = tag( "spices");
        public static final TagKey<Item> SAVOURY_SPICES = tag( "savoury_spices");
        public static final TagKey<Item> SWEET_SPICES = tag( "sweet_spices");
        public static final TagKey<Item> FLOUR = tag( "foods/flour");
        public static final TagKey<Item> SEAWEED = tag( "foods/seaweed");
        public static final TagKey<Item> PUMPKIN = tag( "foods/vegetable/pumpkin");

        public static final TagKey<Item> CROPS_BELL_PEPPER = tag( "crops/bell_pepper");
        public static final TagKey<Item> CROPS_TOMATO = tag( "crops/tomato");
        public static final TagKey<Item> CROPS_ONION = tag( "crops/onion");
        public static final TagKey<Item> CROPS_CABBAGE = tag( "crops/cabbage");
        public static final TagKey<Item> CROPS_RICE = tag( "crops/rice");
        public static final TagKey<Item> CROPS_GRAIN = tag( "crops/grain");

        public static final TagKey<Item> DUSTS_SULFUR = tag( "dusts/sulfur");

        public static final TagKey<Item> GLASS_PANES_CHEAP = tag( "glass_panes/cheap");

        public static final TagKey<Item> SEEDS_COCOA = tag( "seeds/cocoa");

        public static final TagKey<Item> GEMS = tag( "gems");
        public static final TagKey<Item> KELP = tag( "kelp");
        public static final TagKey<Item> LENS = tag( "lens");
        public static final TagKey<Item> STRAW = tag( "straw");

        public static final TagKey<Item> STORAGE_BLOCKS_CAST_IRON = tag( "storage_blocks/cast_iron");
        public static final TagKey<Item> STORAGE_BLOCKS_ZINC = tag( "storage_blocks/zinc");
        public static final TagKey<Item> STORAGE_BLOCKS_STEEL = tag( "storage_blocks/steel");
        public static final TagKey<Item> STORAGE_BLOCKS_BRONZE = tag( "storage_blocks/bronze");
        public static final TagKey<Item> STORAGE_BLOCKS_BRASS = tag( "storage_blocks/brass");

        public static final TagKey<Item> INGOTS_IRON = tag( "ingots/iron");
        public static final TagKey<Item> RODS_IRON = tag( "rods/iron");
        public static final Map<Metal, TagKey<Item>> TFC_METAL_INGOTS = Helpers.mapOf(
                Metal.class,
                metalType -> Metal.ItemType.INGOT.has(metalType) && Metal.ItemType.ROD.has(metalType),
                metal -> tag("ingots/" + metal.getSerializedName())
        );

        public static final Map<CoreMetals.MetalType, TagKey<Item>> CORE_METAL_INGOTS = Helpers.mapOf(
                CoreMetals.MetalType.class,
                metal -> tag("ingots/" + metal.getSerializedName())
        );

        public static final Map<Metal, TagKey<Item>> TFC_METAL_RODS = Helpers.mapOf(
                Metal.class,
                metalType -> Metal.ItemType.INGOT.has(metalType) && Metal.ItemType.ROD.has(metalType),
                metal -> tag("rods/" + metal.getSerializedName())
        );

        public static final Map<CoreMetals.MetalType, TagKey<Item>> CORE_METAL_RODS = Helpers.mapOf(
                CoreMetals.MetalType.class,
                metal -> tag("rods/" + metal.getSerializedName())
        );

        public static final Map<DyeColor, TagKey<Item>> MAKES_DYE = Helpers.mapOf(
                DyeColor.class,
                dyeColor -> tag("dyes/makes_" + dyeColor)
        );

        private static TagKey<Item> tag(String name)
        {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", name));
        }

        private static TagKey<Item> tag(String namespace, String name)
        {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(namespace, name));
        }
    }
}