package net.gourmand.core.registry.category;

import com.teammoeg.caupona.CPMain;
import de.dafuqs.spectrum.SpectrumCommon;
import net.dries007.tfc.TerraFirmaCraft;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.soil.SandBlockType;
import net.dries007.tfc.common.blocks.soil.SoilBlockType;
import net.dries007.tfc.common.blocks.wood.Wood;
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

@SuppressWarnings("SameParameterValue")
public class CoreTags
{
    public static class Fluids
    {
        public static final TagKey<Fluid> GLASS_MOLD_ACCEPTABLE = createFluidTag(AncientGroundCore.MOD_ID, "molten_glass");
        public static final TagKey<Fluid> WROUGHT_IRON_BUCKET_ACCEPTABLE = createFluidTag(AncientGroundCore.MOD_ID, "usable_in_wrought_iron_bucket");
        public static final TagKey<Fluid> FIRE_TOOL_MOLD_ACCEPTABLE = createFluidTag(AncientGroundCore.MOD_ID, "usable_in_fire_tool_mold");
        public static final TagKey<Fluid> ALCOHOLS = createFluidTag("alcohols");
        public static final TagKey<Fluid> COOKING_OILS = createFluidTag("cooking_oils");
        public static final TagKey<Fluid> MILKS = createFluidTag("milks");
        public static final TagKey<Fluid> MOLTEN_BRONZE = createFluidTag("molten_bronze");
        public static final TagKey<Fluid> MOLTEN_CAST_IRON = createFluidTag("molten_cast_iron");
        public static final TagKey<Fluid> MOLTEN_STEEL = createFluidTag("molten_steel");

        public static final TagKey<Fluid> CAUPONA_STEWS = createFluidTag(CPMain.MODID, "stews");

        private static TagKey<Fluid> createFluidTag(String path)
        {
            return TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath("c", path));
        }

        private static TagKey<Fluid> createFluidTag(String name, String path)
        {
            return TagKey.create(Registries.FLUID, ResourceLocation.fromNamespaceAndPath(name, path));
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
        public static final TagKey<Block> GEMSTONE_BLOCKS = tag("gemstone_blocks");

        public static final Map<Wood, TagKey<Block>> TFC_LOGS = Helpers.mapOf(
            Wood.class,
            woodType -> tag(TerraFirmaCraft.MOD_ID,woodType.getSerializedName() + "_logs")
        );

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
        //region Metal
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
        public static final Map<Metal.ItemType, TagKey<Item>> TOOL_HEADS = Helpers.mapOf(
            Metal.ItemType.class,
            tool -> (tool.hasMold() && tool != Metal.ItemType.INGOT),
            tool -> tag(AncientGroundCore.MOD_ID, "tool_heads/" + tool.name().toLowerCase(Locale.ROOT))
        );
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
        public static final TagKey<Item> STORAGE_BLOCKS_CAST_IRON = tag( "storage_blocks/cast_iron");
        public static final TagKey<Item> STORAGE_BLOCKS_ZINC = tag( "storage_blocks/zinc");
        public static final TagKey<Item> STORAGE_BLOCKS_STEEL = tag( "storage_blocks/steel");
        public static final TagKey<Item> STORAGE_BLOCKS_BRONZE = tag( "storage_blocks/bronze");
        public static final TagKey<Item> STORAGE_BLOCKS_BRASS = tag( "storage_blocks/brass");

        public static final TagKey<Item> INGOTS_IRON = tag( "ingots/iron");
        public static final TagKey<Item> RODS_IRON = tag( "rods/iron");

        public static final TagKey<Item> BELLS = tag(AncientGroundCore.MOD_ID, "bells");
        //endregion

        //region Ceramic
        public static final Map<CoreClay, TagKey<Item>> CLAY_RECYCLING_5 = Helpers.mapOf(
            CoreClay.class,
            clay -> tag(AncientGroundCore.MOD_ID, "clay/" + clay.getSerializedName() + "/recycling_5")
        );
        public static final Map<CoreClay, TagKey<Item>> CLAY_RECYCLING_1 = Helpers.mapOf(
            CoreClay.class,
            clay -> tag(AncientGroundCore.MOD_ID, "clay/" + clay.getSerializedName() + "/recycling_1")
        );
        public static final TagKey<Item> UNFIRED_VESSELS = tag(AncientGroundCore.MOD_ID, "unfired_vessels");
        public static final TagKey<Item> CLAY_BALLS = tag("clay_balls");
        public static final TagKey<Item> CLAY_BRICKS = tag("clay_bricks");

        public static final TagKey<Item> KAOLIN_CLAYS = tag(AncientGroundCore.MOD_ID, "kaolin_clay_blocks");
        //endregion

        //region Wood
        public static final Map<SpectrumWood, TagKey<Item>> SPECTRUM_COLORED_LOGS = Helpers.mapOf(
            SpectrumWood.class,
            wood -> (!wood.isNoxfungi() && wood != SpectrumWood.WEEPING_GALA),
            color -> tag(SpectrumCommon.MOD_ID, color.getSerializedName() + "_logs")
        );
        public static final TagKey<Item> WEEPING_GALA_LOGS = tag(SpectrumCommon.MOD_ID, "weeping_gala_logs");
        public static final TagKey<Item> SLATE_NOXCAP_STEMS = tag(SpectrumCommon.MOD_ID, "slate_noxcap_stems");
        public static final TagKey<Item> IVORY_NOXCAP_STEMS = tag(SpectrumCommon.MOD_ID, "ivory_noxcap_stems");
        public static final TagKey<Item> CHESTNUT_NOXCAP_STEMS = tag(SpectrumCommon.MOD_ID, "chestnut_noxcap_stems");
        public static final TagKey<Item> EBONY_NOXCAP_STEMS = tag(SpectrumCommon.MOD_ID, "ebony_noxcap_stems");
        //endregion

        //region Ores
        public static final TagKey<Item> DUSTS_SULFUR = tag( "dusts/sulfur");
        public static final TagKey<Item> RICH_CARBON = tag(AncientGroundCore.MOD_ID, "rich_carbon");

        public static final TagKey<Item> GEMS = tag( "gems");
        public static final Map<TFCOres, TagKey<Item>> TFC_ORE_MULTIBLOCK = Helpers.mapOf(
            TFCOres.class,
            ore -> tag("do_not_use_in_recipes/ore/" + ore.name().toLowerCase(Locale.ROOT))
        );
        public static final Map<CoreOres, TagKey<Item>> CORE_ORE_MULTIBLOCK = Helpers.mapOf(
            CoreOres.class,
            ore -> tag("do_not_use_in_recipes/ore/" + ore.getSerializedName())
        );
        //endregion

        //region Glass
        public static final TagKey<Item> GLASS_PANES_CHEAP = tag( "glass_panes/cheap");
        public static final TagKey<Item> LENS = tag( "lens");
        public static final TagKey<Item> MOLTEN_GLASS = tag(AncientGroundCore.MOD_ID, "molten_glass");
        public static final TagKey<Item> LEAD_GLASS = tag(AncientGroundCore.MOD_ID, "lead_glass");
        public static final TagKey<Item> LEAD_GLASS_PANES = tag(AncientGroundCore.MOD_ID, "lead_glass_panes");
        public static final TagKey<Item> MAGMA_BLOCKS = tag( "magma_blocks");
        //endregion

        //region Food
        public static final TagKey<Item> FOODS_FOOD_POISONING = tag( "foods/food_poisoning");

        public static final TagKey<Item> FOODS_VEGETABLE = tag( "foods/vegetable");
        public static final TagKey<Item> FOODS_FULL_VEGETABLES = tag( "foods/full_vegetables");
        public static final TagKey<Item> FOODS_ROOT_VEGETABLES = tag( "foods/root_vegetables");
        public static final TagKey<Item> FOODS_EDIBLE_MUSHROOMS = tag( "foods/edible_mushrooms");
        public static final TagKey<Item> FOODS_SEAWEED = tag( "foods/seaweed");
        public static final TagKey<Item> FOODS_BEETROOT = tag( "foods/beetroot"); //compatibility
        public static final TagKey<Item> FOODS_BELL_PEPPER = tag( "foods/bell_pepper"); //compatibility
        public static final TagKey<Item> FOODS_CABBAGE = tag( "foods/cabbage"); //compatibility
        public static final TagKey<Item> FOODS_CARROT = tag( "foods/carrot"); //compatibility
        public static final TagKey<Item> FOODS_ONION = tag( "foods/onion"); //compatibility
        public static final TagKey<Item> FOODS_TOMATO = tag( "foods/onion"); //compatibility
        public static final TagKey<Item> FOODS_POTATO = tag( "foods/potato"); //compatibility
        public static final TagKey<Item> FOODS_DRIED_KELP = tag( "foods/dried_kelp");
        public static final TagKey<Item> FOODS_GREEN_BELL_PEPPER = tag( "foods/green_bell_pepper");
        public static final TagKey<Item> FOODS_YELLOW_BELL_PEPPER = tag( "foods/yellow_bell_pepper");
        public static final TagKey<Item> FOODS_RED_BELL_PEPPER = tag( "foods/red_bell_pepper");
        public static final TagKey<Item> FOODS_PUMPKIN = tag( "foods/pumpkin");  //compatibility
        public static final TagKey<Item> FOODS_VEGETABLE_PUMPKIN = tag( "foods/vegetable/pumpkin");
        public static final TagKey<Item> FOODS_VEGETABLE_BEETROOT = tag( "foods/vegetable/beetroot");
        public static final TagKey<Item> FOODS_VEGETABLE_BELL_PEPPER = tag( "foods/vegetable/bell_pepper");
        public static final TagKey<Item> FOODS_VEGETABLE_CABBAGE = tag( "foods/vegetable/cabbage");
        public static final TagKey<Item> FOODS_VEGETABLE_CARROT = tag( "foods/vegetable/carrot");
        public static final TagKey<Item> FOODS_VEGETABLE_ONION = tag( "foods/vegetable/onion");
        public static final TagKey<Item> FOODS_VEGETABLE_POTATO = tag( "foods/vegetable/potato");
        public static final TagKey<Item> FOODS_VEGETABLE_TOMATO = tag( "foods/vegetable/tomato");

        public static final TagKey<Item> FOODS_FRUIT = tag( "foods/fruit");
        public static final TagKey<Item> FOODS_BERRY = tag( "foods/berry"); //compatibility
        public static final TagKey<Item> FOODS_FRUIT_APPLES = tag( "foods/fruit/apples");
        public static final TagKey<Item> FOODS_FRUIT_BERRIES = tag( "foods/fruit/berries");
        public static final TagKey<Item> FOODS_FRUIT_CHERRY = tag( "foods/fruit/cherry"); //compatibility
        public static final TagKey<Item> FOODS_FRUIT_BERRIES_RED = tag( "foods/fruit/berries/red"); //compatibility
        public static final TagKey<Item> FOODS_FRUIT_BERRIES_GLOW = tag( "foods/fruit/berries/glow"); //compatibility

        public static final TagKey<Item> FOODS_COOKIE_DOUGH = tag( "foods/cookie_dough");
        public static final TagKey<Item> FOODS_COOKIES = tag( "foods/cookies");
        public static final TagKey<Item> FOODS_PANCAKES = tag( "foods/pancakes");
        public static final TagKey<Item> FOODS_CAKE_BASE = tag( "foods/cake_base");
        public static final TagKey<Item> FOODS_BUSHELS = tag( "foods/bushels");
        public static final TagKey<Item> FOODS_BREAD = tag( "foods/bread");
        public static final TagKey<Item> FOODS_GRAIN = tag( "foods/grain");
        public static final TagKey<Item> FOODS_FLOUR = tag( "foods/flour");
        public static final TagKey<Item> FOODS_DOUGH = tag( "foods/dough");
        public static final TagKey<Item> FOODS_MAIZE = tag( "foods/maize");
        public static final TagKey<Item> FOODS_RICE = tag( "foods/rice");
        public static final TagKey<Item> FOODS_DOUGH_WHEAT = tag( "foods/dough/wheat"); //compatibility
        public static final TagKey<Item> FOODS_GRAIN_RICE = tag( "foods/grain/rice"); //compatibility

        public static final TagKey<Item> FOODS_FILLET_FISH = tag( "foods/fillet_fish"); //compatibility
        public static final TagKey<Item> FOODS_COOKED_FISH_COD = tag( "foods/cooked_fish/cod"); //compatibility
        public static final TagKey<Item> FOODS_COOKED_FISH_SALMON = tag( "foods/cooked_fish/salmon"); //compatibility
        public static final TagKey<Item> FOODS_RAW_FISH_COD = tag( "foods/raw_fish/cod"); //compatibility
        public static final TagKey<Item> FOODS_RAW_FISH_SALMON = tag( "foods/raw_fish/salmon"); //compatibility

        public static final TagKey<Item> FOODS_COOKED_MEAT_BEEF = tag( "foods/cooked_meat/beef"); //compatibility
        public static final TagKey<Item> FOODS_COOKED_MEAT_CHICKEN = tag( "foods/cooked_meat/chicken"); //compatibility
        public static final TagKey<Item> FOODS_COOKED_MEAT_MUTTON = tag( "foods/cooked_meat/mutton"); //compatibility
        public static final TagKey<Item> FOODS_COOKED_MEAT_PORK = tag( "foods/cooked_meat/pork"); //compatibility
        public static final TagKey<Item> FOODS_COOKED_MEAT_RABBIT = tag( "foods/cooked_meat/rabbit"); //compatibility
        public static final TagKey<Item> FOODS_RAW_MEAT_BEEF = tag( "foods/raw_meat/beef"); //compatibility
        public static final TagKey<Item> FOODS_RAW_MEAT_BACON = tag( "foods/raw_meat/chicken"); //compatibility
        public static final TagKey<Item> FOODS_RAW_MEAT_MUTTON = tag( "foods/raw_meat/mutton"); //compatibility
        public static final TagKey<Item> FOODS_RAW_MEAT_PORK = tag( "foods/raw_meat/pork");
        public static final TagKey<Item> RAW_BEEF_COMPATIBILITY = tag( "raw_beef"); //compatibility


        public static final TagKey<Item> FOODS_COOKED_MEAT = tag( "foods/cooked_meat");
        public static final TagKey<Item> FOODS_COOKED_RABBIT = tag( "foods/cooked_rabbit");
        public static final TagKey<Item> FOODS_COOKED_RED_MEAT = tag( "foods/cooked_red_meat");
        public static final TagKey<Item> FOODS_COOKED_BEEF = tag( "foods/cooked_beef");
        public static final TagKey<Item> FOODS_COOKED_PORK = tag( "foods/cooked_pork");
        public static final TagKey<Item> FOODS_COOKED_MUTTON = tag( "foods/cooked_mutton");
        public static final TagKey<Item> FOODS_COOKED_FOWL = tag( "foods/cooked_fowl");
        public static final TagKey<Item> FOODS_COOKED_CHICKEN = tag( "foods/cooked_chicken");
        public static final TagKey<Item> FOODS_COOKED_FISH = tag( "foods/cooked_fish");
        public static final TagKey<Item> FOODS_COOKED_COD = tag( "foods/cooked_cod");
        public static final TagKey<Item> FOODS_COOKED_SALMON = tag( "foods/cooked_salmon");
        public static final TagKey<Item> FOODS_COOKED_SQUID = tag( "foods/cooked_squid");

        public static final TagKey<Item> FOODS_RAW_MEAT = tag( "foods/raw_meat");
        public static final TagKey<Item> FOODS_RAW_RABBIT = tag( "foods/raw_rabbit");
        public static final TagKey<Item> FOODS_RAW_RED_MEAT = tag( "foods/raw_red_meat");
        public static final TagKey<Item> FOODS_RAW_BEEF = tag( "foods/raw_beef");
        public static final TagKey<Item> FOODS_RAW_PORK = tag( "foods/raw_pork");
        public static final TagKey<Item> FOODS_RAW_MUTTON = tag( "foods/raw_mutton");
        public static final TagKey<Item> FOODS_RAW_FOWL = tag( "foods/raw_fowl");
        public static final TagKey<Item> FOODS_RAW_CHICKEN = tag( "foods/raw_chicken");
        public static final TagKey<Item> FOODS_RAW_FISH = tag( "foods/raw_fish");
        public static final TagKey<Item> FOODS_RAW_COD = tag( "foods/raw_cod");
        public static final TagKey<Item> FOODS_RAW_SALMON = tag( "foods/raw_salmon");
        public static final TagKey<Item> FOODS_RAW_SQUID = tag( "foods/raw_squid");

        public static final TagKey<Item> FOODS_MEATS = tag( "foods/meats");
        public static final TagKey<Item> FOODS_RABBIT = tag( "foods/rabbit");
        public static final TagKey<Item> FOODS_RED_MEAT = tag( "foods/red_meat");
        public static final TagKey<Item> FOODS_BEEF = tag( "foods/beef");
        public static final TagKey<Item> FOODS_PORK = tag( "foods/pork");
        public static final TagKey<Item> FOODS_MUTTON = tag( "foods/mutton");
        public static final TagKey<Item> FOODS_FOWL = tag( "foods/fowl");
        public static final TagKey<Item> FOODS_CHICKEN = tag( "foods/chicken");
        public static final TagKey<Item> FOODS_FISH = tag( "foods/fish");
        public static final TagKey<Item> FOODS_COD = tag( "foods/cod");
        public static final TagKey<Item> FOODS_SALMON = tag( "foods/salmon");
        public static final TagKey<Item> FOODS_SQUID = tag( "foods/squid");

        public static final TagKey<Item> SPICES = tag( "spices");
        public static final TagKey<Item> SAVOURY_SPICES = tag( "savoury_spices");
        public static final TagKey<Item> SWEET_SPICES = tag( "sweet_spices");
        public static final TagKey<Item> HEATABLE_FOODS = tag(AncientGroundCore.MOD_ID, "heatable_foods");
        public static final TagKey<Item> BASIC_FOODS = tag(AncientGroundCore.MOD_ID, "basic_foods"); //no nutrient, just an expiration date.

        public static final TagKey<Item> CAUPONA_GARUM_FISH = tag(CPMain.MODID, "garum_fish");
        public static final TagKey<Item> CAUPONA_VINEGAR_FRUITS = tag(CPMain.MODID, "vinegar_fruits");
        public static final TagKey<Item> CAUPONA_VINEGAR_FRUITS_SMALL = tag(CPMain.MODID, "vinegar_fruits_small");

        public static final TagKey<Item> SPECTRUM_LEAN_MEATS = tag(SpectrumCommon.MOD_ID, "lean_meats");
        public static final TagKey<Item> SPECTRUM_COMMON_MEATS = tag(SpectrumCommon.MOD_ID, "common_meats");
        public static final TagKey<Item> SPECTRUM_WATER_MEATS = tag(SpectrumCommon.MOD_ID, "water_meats");
        //endregion

        //region Nature
        public static final TagKey<Item> CROPS_BELL_PEPPER = tag( "crops/bell_pepper");
        public static final TagKey<Item> CROPS_TOMATO = tag( "crops/tomato");
        public static final TagKey<Item> CROPS_ONION = tag( "crops/onion");
        public static final TagKey<Item> CROPS_CABBAGE = tag( "crops/cabbage");
        public static final TagKey<Item> CROPS_RICE = tag( "crops/rice");
        public static final TagKey<Item> CROPS_GRAIN = tag( "crops/grain");

        public static final TagKey<Item> SEEDS_COCOA = tag( "seeds/cocoa");

        public static final TagKey<Item> KELP = tag( "kelp");
        public static final TagKey<Item> STRAW = tag( "straw");

        public static final TagKey<Item> SPECTRUM_COLORED_SAPLINGS = tag(SpectrumCommon.MOD_ID, "colored_saplings");

        //endregion

        //region Recipe
        public static final Map<Rock, TagKey<Item>> CUTTING_INTO_ROCK_BRICK_TFC = Helpers.mapOf(
            Rock.class,
            rockType -> tag(AncientGroundCore.MOD_ID,"cutting/into_rock_brick/" + rockType.getSerializedName())
        );

        /*
        public static final Map<CoreRocks, TagKey<Item>> CUTTING_INTO_ROCK_BRICK_CORE = Helpers.mapOf(
            CoreRocks.class,
            rockType -> tag("cutting/into_rock_brick/" + rockType)
        );
         */

        public static final Map<SoilBlockType.Variant, TagKey<Item>> CUTTING_INTO_MUD_BRICK = Helpers.mapOf(
            SoilBlockType.Variant.class,
            soilType -> tag(AncientGroundCore.MOD_ID,"cutting/into_mud_brick/" + soilType.name().toLowerCase(Locale.ROOT))
        );

        public static final Map<SandBlockType, TagKey<Item>> CUTTING_INTO_SAND = Helpers.mapOf(
            SandBlockType.class,
            sandType -> tag(AncientGroundCore.MOD_ID,"cutting/into_sand/" + sandType.name().toLowerCase(Locale.ROOT))
        );

        public static final Map<Metal, TagKey<Item>> HANGING_SIGNS = Helpers.mapOf(
            Metal.class,
            Metal::allParts,
            metalType -> tag(AncientGroundCore.MOD_ID,"hanging_signs/" + metalType.getSerializedName())
        );

        public static final TagKey<Item> CUTTING_INTO_ALABASTER_BRICK = tag(AncientGroundCore.MOD_ID, "cutting/into_alabaster_brick");
        public static final TagKey<Item> CUTTING_INTO_GYPSUM = tag(AncientGroundCore.MOD_ID, "cutting/into_gypsum");

        public static final TagKey<Item> BLADED_AXLES = tag(AncientGroundCore.MOD_ID, "bladed_axles");
        public static final TagKey<Item> METAL_ORE_POWDERS = tag(AncientGroundCore.MOD_ID, "metal_ore_powders");
        public static final TagKey<Item> HARD_STONE = tag(AncientGroundCore.MOD_ID, "hard_stone");
        public static final TagKey<Item> HARD_SMOOTH_STONE = tag(AncientGroundCore.MOD_ID, "hard_smooth_stone");
        public static final TagKey<Item> COPPER_BLOCKS = tag(AncientGroundCore.MOD_ID, "copper_blocks");
        public static final TagKey<Item> CLOTH = tag(AncientGroundCore.MOD_ID, "cloth");
        public static final TagKey<Item> MAP_ATLAS_STICKY_CRAFTING_ITEMS = tag("map_atlases", "sticky_crafting_items");

        public static final Map<DyeColor, TagKey<Item>> MAKES_DYE = Helpers.mapOf(
            DyeColor.class,
            dyeColor -> tag("dyes/makes_" + dyeColor)
        );
        //endregion

        public static final TagKey<Item> GEMSTONE_BLOCKS = tag(AncientGroundCore.MOD_ID, "gemstone_blocks");
        public static final TagKey<Item> CANNON_PIECES = tag(AncientGroundCore.MOD_ID, "cannon_pieces");
        public static final TagKey<Item> AUTOCANNON_PIECES = tag(AncientGroundCore.MOD_ID, "auto_cannon_pieces");

        public static final TagKey<Item> INTERNAL_UNFIRED_CLAY_ITEM_SMALL = tag(AncientGroundCore.MOD_ID, "internal/unfired_clay_item_small");
        public static final TagKey<Item> INTERNAL_UNFIRED_CLAY_ITEM_MEDIUM = tag(AncientGroundCore.MOD_ID, "internal/unfired_clay_item_medium");
        public static final TagKey<Item> INTERNAL_UNFIRED_CLAY_ITEM_LARGE = tag(AncientGroundCore.MOD_ID, "internal/unfired_clay_item_large");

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