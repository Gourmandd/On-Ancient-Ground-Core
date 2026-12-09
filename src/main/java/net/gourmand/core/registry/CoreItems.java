package net.gourmand.core.registry;

import net.dries007.tfc.common.TFCTiers;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.dries007.tfc.common.items.MoldItem;
import net.dries007.tfc.common.items.ToolItem;
import net.dries007.tfc.config.TFCConfig;
import net.dries007.tfc.util.Helpers;
import net.dries007.tfc.util.Metal;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.category.*;
import net.gourmand.core.registry.items.CoreSeedItem;
import net.gourmand.core.registry.items.InfluenceDebugItem;
import net.gourmand.core.registry.items.MetalBucketItem;
import net.minecraft.core.Direction;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

public class CoreItems
{

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AncientGroundCore.MOD_ID);

    //region Metal
    public static final Map<CoreMetals.MetalType, Map<Metal.ItemType, DeferredHolder<Item, Item>>> METAL_ITEMS = Helpers.mapOf(CoreMetals.MetalType.class, metal ->
            Helpers.mapOf(Metal.ItemType.class, type -> type.has(metal.getLikeMetal()), type ->
                    register("metal/" + type.name() + "/" + metal.name(), () -> type.create(metal))
            )
    );

    public static final DeferredHolder<Item, ToolItem> SNOW_SHOVEL = ITEMS.register("tool/snow_shovel", () -> new ToolItem(TFCTiers.STEEL, CoreTags.Blocks.SNOW_SHOVEL_MINEABLE, new Item.Properties().durability(3200).stacksTo(0).setNoRepair()));
    public static final DeferredHolder<Item, Item> SNOW_SHOVEL_HEAD = ITEMS.register("tool/snow_shovel_head", CoreItems::basicItem);

    public static final DeferredHolder<Item, Item> WROUGHT_IRON_BUCKET = register("metal/bucket/wrought_iron", () -> new MetalBucketItem(new Item.Properties(), CoreTags.Fluids.WROUGHT_IRON_BUCKET_ACCEPTABLE, true, TFCConfig.SERVER.metalBucketCanPlaceSources));
    //endregion

    //region Ores
    public static final Map<CoreOres, DeferredHolder<Item, Item>> ORES = Helpers.mapOf(CoreOres.class, ore -> !(ore.isGraded() || ore.hasSpectrumOreType()), type ->
            register("ore/" + type.name())
    );

    public static final Map<CoreOres, Map<CoreOres.Grade, DeferredHolder<Item, Item>>> GRADED_ORES = Helpers.mapOf(CoreOres.class, CoreOres::isGraded, ore ->
            Helpers.mapOf(CoreOres.Grade.class, grade ->
                    register("ore/" + grade.name() + '_' + ore.name())
            )
    );

    public static final Map<CoreOres, DeferredHolder<Item, Item>> GEMS = Helpers.mapOf(CoreOres.class, CoreOres::isGem, ore ->
            register("gem/" + ore.name())
    );
    //endregion

    //region Rocks
    public static final Map<CoreRocks,  DeferredHolder<Item, Item>> BRICKS = Helpers.mapOf(CoreRocks.class,type ->
            register("brick/" + type.name(), type.createItemProperties())
    );
    //endregion

    //region Wood
    public static final Map<SpectrumWood, DeferredHolder<Item, Item>> LUMBER = Helpers.mapOf(SpectrumWood.class, wood -> register("wood/lumber/" + wood.name()));

    public static final Map<SpectrumWood, DeferredHolder<Item, Item>> SUPPORTS = Helpers.mapOf(SpectrumWood.class, wood ->
            register("wood/support/" + wood.name(), () -> new StandingAndWallBlockItem(CoreBlocks.DEEPER_DOWN_WOODS.get(wood).get(Wood.BlockType.VERTICAL_SUPPORT).get(), CoreBlocks.DEEPER_DOWN_WOODS.get(wood).get(Wood.BlockType.HORIZONTAL_SUPPORT).get(), new Item.Properties(), Direction.DOWN))
    );
    //endregion

    //region Glass
    public static final Map<DyeColor, DeferredHolder<Item, Item>> COLORED_LENS = Helpers.mapOf(DyeColor.class, color ->
            register("lens/" + color.getSerializedName())
    );

    public static final DeferredHolder<Item, MoldItem> GLASS_MOLD = ITEMS.register("glass_mold", () -> new MoldItem(() -> 800, CoreTags.Fluids.GLASS_MOLD_ACCEPTABLE, new Item.Properties().stacksTo(16)));
    public static final DeferredHolder<Item, MoldItem> GLASS_PANE_MOLD = ITEMS.register("glass_pane_mold", () -> new MoldItem(() -> 50, CoreTags.Fluids.GLASS_MOLD_ACCEPTABLE, new Item.Properties().stacksTo(16)));
    //endregion

    //region Ceramics
    public static final Map<CoreClay, Map<CoreClay.ItemType, DeferredHolder<Item, Item>>> CERAMICS = Helpers.mapOf(CoreClay.class, clay ->
            Helpers.mapOf(CoreClay.ItemType.class, type -> type.hasType(clay),type ->
                    register("ceramic/" + type.getName(clay), type.create(clay))
            )
    );
    public static final Map<Metal.ItemType,  DeferredHolder<Item, Item>> FIRE_MOLDS = Helpers.mapOf(Metal.ItemType.class, type -> (type.hasMold() && type != Metal.ItemType.INGOT),type ->
            register("ceramic/fire_clay/" + type.name() + "_mold",() -> new MoldItem(CoreMetals.mapItemTypeToConfigValue(type), CoreTags.Fluids.FIRE_TOOL_MOLD_ACCEPTABLE, new Item.Properties()))
    );

    public static final Map<Metal.ItemType,  DeferredHolder<Item, Item>> UNFIRED_FIRE_MOLDS = Helpers.mapOf(Metal.ItemType.class, type -> (type.hasMold() && type != Metal.ItemType.INGOT),type ->
            register("ceramic/fire_clay/unfired_" + type.name() + "_mold",() -> new MoldItem(CoreMetals.mapItemTypeToConfigValue(type), CoreTags.Fluids.FIRE_TOOL_MOLD_ACCEPTABLE, new Item.Properties()))
    );
    //endregion

    //region Plants
    public static final Map<CoreCrops, DeferredHolder<Item, Item>> CROP_SEEDS = Helpers.mapOf(CoreCrops.class, crop ->
            register("seeds/" + crop.name(), () -> new CoreSeedItem(crop, CoreBlocks.CROPS.get(crop).get(), new Item.Properties()))
    );
    //endregion

    //region Misc
    public static final Map<CoreGemstones, Map<CoreGemstones.GemstoneItems, DeferredHolder<Item, Item>>> GEMSTONE_ITEMS = Helpers.mapOf(CoreGemstones.class, gem ->
            Helpers.mapOf(CoreGemstones.GemstoneItems.class, itemType ->
                    register("gemstone/" + itemType.getSerializedName() + "/" + gem.getSerializedName(), () -> itemType.create(gem))
            )
    );

    public static final Map<CoreFoods.General, DeferredHolder<Item, Item>> FOODS = Helpers.mapOf(
            CoreFoods.General.class,
            food -> register("food/" + food.getSerializedName(), () -> new Item(new Item.Properties()))
    );

    public static final Map<CoreFoods.Spectrum, DeferredHolder<Item, Item>> SPECTRUM_FOODS = Helpers.mapOf(
            CoreFoods.Spectrum.class,
            food -> register("food/spectrum/" + food.getSerializedName(), () -> new Item(new Item.Properties()))
    );

    public static final Map<CoreSimpleItems, DeferredHolder<Item, Item>> SIMPLE_ITEMS = Helpers.mapOf(
            CoreSimpleItems.class,
            item -> register(item.getSerializedName(), () -> new Item(new Item.Properties()))
    );

    public static final DeferredHolder<Item, Item> BRICK_MOLD = register("tool/brick_mold", () -> new Item(new Item.Properties().durability(1800)));

    public static final DeferredHolder<Item, Item> DEBUG_ITEM = register("influence_debug", () -> new InfluenceDebugItem(new Item.Properties()));
    //endregion

    //region Fluids
    public static final Map<CoreSimpleFluids, DeferredHolder<Item, Item>> SIMPLE_FLUID_BUCKETS = Helpers.mapOf(CoreSimpleFluids.class,
            fluid -> register(
                    "bucket/" + fluid.getSerializedName(),
                    () -> new BucketItem(CoreFluids.SIMPLE_FLUIDS.get(fluid).source().get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1))
            )
    );

    public static final DeferredHolder<Item, Item> CLEAR_GLASS_FLUID_BUCKET = register("bucket/glass/clear", () -> new BucketItem(CoreFluids.CLEAR_GLASS.source().get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final Map<DyeColor, DeferredHolder<Item, Item>> COLORED_GLASS_FLUID_BUCKETS = Helpers.mapOf(DyeColor.class, color ->
            register("bucket/glass/" + color.getSerializedName(), () -> new BucketItem(CoreFluids.COLORED_GLASS.get(color).source().get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)))
    );

    public static final Map<CoreMetals.MetalType, DeferredHolder<Item, Item>> METAL_FLUID_BUCKETS = Helpers.mapOf(CoreMetals.MetalType.class, metal -> !metal.hasOtherFluid(), metal ->
            register("bucket/metal/" + metal.name(), () -> new BucketItem(CoreFluids.METALS.get(metal).source().get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)))
    );
    //endregion

    private static Item basicItem()
    {
        return new Item(new Item.Properties());
    }

    private static DeferredHolder<Item, Item> register(String name)
    {
        return register(name, () -> new Item(new Item.Properties()));
    }

    private static DeferredHolder<Item, Item> register(String name, Item.Properties properties)
    {
        return ITEMS.register(name.toLowerCase(Locale.ROOT), () -> new Item(properties));
    }

    private static DeferredHolder<Item, Item> register(String name, Supplier<Item> item)
    {
        return ITEMS.register(name.toLowerCase(Locale.ROOT), item);
    }
}
