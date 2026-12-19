package net.gourmand.core.registry.category;

import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blockentities.TFCBlockEntities;
import net.dries007.tfc.common.blocks.ExtendedProperties;
import net.dries007.tfc.common.blocks.LargeVesselBlock;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.items.JugItem;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.items.TooltipBlockItem;
import net.dries007.tfc.common.items.VesselItem;
import net.dries007.tfc.config.TFCConfig;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.util.data.RegistryClay;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.function.Function;
import java.util.function.Supplier;

public enum CoreClay implements RegistryClay
{
    YIXING(MapColor.COLOR_PURPLE),
    YELLOWWARE(MapColor.TERRACOTTA_YELLOW),
    PORCELAIN(MapColor.SNOW),
    KAOLINITE(MapColor.TERRACOTTA_MAGENTA, true),
    EARTHENWARE(MapColor.TERRACOTTA_ORANGE);

    private final MapColor mapColor;
    private final boolean reducedSet;
    private final Rarity rarity;
    private final String serializedName;

    CoreClay(MapColor mapColor)
    {
        this(mapColor, false);
    }

    CoreClay(MapColor mapColor, boolean reducedSet)
    {
        this(mapColor, reducedSet, Rarity.COMMON);
    }

    CoreClay(MapColor mapColor, boolean reducedSet, Rarity rarity)
    {
        this.serializedName = name().toLowerCase(Locale.ROOT);
        this.mapColor = mapColor;
        this.reducedSet = reducedSet;
        this.rarity = rarity;
    }

    @Override
    public MapColor mapColor()
    {
        return mapColor;
    }

    @Override
    public Rarity getRarity()
    {
        return rarity;
    }

    @Override
    public @NotNull String getSerializedName()
    {
        return serializedName;
    }

    @Override
    public boolean hasReducedSet()
    {
        return reducedSet;
    }

    public DeferredHolder<Item, Item> getClayBallItem()
    {
        if (reducedSet)
        {
            return TFCItems.KAOLIN_CLAY.holder();
        }
        else
        {
            return CoreItems.CERAMICS.get(this).get(ItemType.CLAY_BALL);
        }
    }

    public DeferredHolder<Block, Block> getClayBlock()
    {
        if (reducedSet)
        {
            return TFCBlocks.WHITE_KAOLIN_CLAY.holder();
        }
        else
        {
            return CoreBlocks.CERAMIC_BLOCKS.get(this).get(BlockType.CLAY_BLOCK);
        }
    }

    public enum ItemType
    {
        PICKAXE_HEAD(ItemPartType.UNFIRED_MOLD),
        PROPICK_HEAD(ItemPartType.UNFIRED_MOLD),
        AXE_HEAD(ItemPartType.UNFIRED_MOLD),
        SHOVEL_HEAD(ItemPartType.UNFIRED_MOLD),
        HOE_HEAD(ItemPartType.UNFIRED_MOLD),
        CHISEL_HEAD(ItemPartType.UNFIRED_MOLD),
        HAMMER_HEAD(ItemPartType.UNFIRED_MOLD),
        SAW_BLADE(ItemPartType.UNFIRED_MOLD),
        JAVELIN_HEAD(ItemPartType.UNFIRED_MOLD),
        SWORD_BLADE(ItemPartType.UNFIRED_MOLD),
        MACE_HEAD(ItemPartType.UNFIRED_MOLD),
        KNIFE_BLADE(ItemPartType.UNFIRED_MOLD),
        SCYTHE_BLADE(ItemPartType.UNFIRED_MOLD),
        BELL(ItemPartType.UNFIRED_MOLD),
        INGOT(ItemPartType.UNFIRED_MOLD),

        CLAY_BALL(ItemPartType.REDUCED_ITEM),

        UNFIRED_POT(),
        UNFIRED_VESSEL(),
        UNFIRED_JUG(),
        UNFIRED_SPINDLE_HEAD(),
        UNFIRED_BRICK(),
        BRICK(),
        UNFIRED_BLOWPIPE(),
        UNFIRED_BOWL(),
        UNFIRED_FLOWER_POT(),
        UNFIRED_PAN(),
        UNFIRED_LARGE_VESSEL(),

        JUG(ItemPartType.ITEM, clayType -> new JugItem(new Item.Properties().rarity(clayType.getRarity()).stacksTo(1), TFCConfig.SERVER.jugCapacity, TFCTags.Fluids.USABLE_IN_JUG)),
        VESSEL(ItemPartType.ITEM, clayType -> new VesselItem(new Item.Properties().rarity(clayType.getRarity()).stacksTo(1)));

        private final ItemPartType type;
        private final Function<RegistryClay, Item> itemFactory;
        private final String serializedName;

        ItemType()
        {
            this(ItemPartType.ITEM);
        }

        ItemType(ItemPartType type)
        {
            this(type, clayType -> new Item(new Item.Properties().rarity(clayType.getRarity())));
        }

        ItemType(ItemPartType type, Function<RegistryClay, Item> itemFactory)
        {
            this.type = type;
            this.itemFactory = itemFactory;
            this.serializedName = name().toLowerCase(Locale.ROOT);
        }

        public String getSerializedName()
        {
            return serializedName;
        }

        public String getName(RegistryClay clay)
        {
            if (type == ItemPartType.UNFIRED_MOLD)
            {
                return clay.getSerializedName() + "/unfired_" + getSerializedName() + "_mold";
            }
            else
            {
                return clay.getSerializedName() + "/" + getSerializedName();
            }
        }

        public boolean hasType(RegistryClay clay)
        {
            return !(clay.hasReducedSet() && getType() == ItemPartType.REDUCED_ITEM);
        }

        public Supplier<Item> create(RegistryClay clay)
        {
            return () -> itemFactory.apply(clay);
        }

        public ItemPartType getType()
        {
            return type;
        }

        public ResourceKey<Item> getItemKey(CoreClay clay)
        {
            return CoreItems.CERAMICS.get(clay).get(this).getKey();
        }

        public boolean hasPlacedModel()
        {
            return this == VESSEL || this == UNFIRED_VESSEL || this == JUG || this == UNFIRED_JUG;
        }
    }

    public enum BlockType implements StringRepresentable
    {

        CLAY_BLOCK(BlockPartType.REDUCED_BLOCK, Blocks.CLAY),
        BRICKS(BlockPartType.BLOCK_SET, Blocks.BRICKS),
        LARGE_VESSEL(
            BlockPartType.VESSEL,
            (coreClay) -> new LargeVesselBlock(ExtendedProperties.of().mapColor(MapColor.CLAY).strength(2.5F).noOcclusion().blockEntity(TFCBlockEntities.LARGE_VESSEL)),
            (block) -> new TooltipBlockItem(block, new Item.Properties()),
            BlockBehaviour.Properties.of()
        );

        private final BlockPartType type;
        private final Function<CoreClay, Block> blockFactory;
        private final Function<Block, BlockItem> itemFactory;
        private final BlockBehaviour.Properties blockProperties;
        private final String serializedName;

        BlockType(BlockPartType type, Block copyBlock)
        {
            this(type, BlockBehaviour.Properties.ofFullCopy(copyBlock), (block) -> new BlockItem(block, new Item.Properties()));
        }

        BlockType(BlockPartType type, BlockBehaviour.Properties blockProperties, Function<Block, BlockItem> itemFactory)
        {
            this(type, clay -> new Block(blockProperties), itemFactory, blockProperties);
        }

        BlockType(BlockPartType type, Function<CoreClay, Block> blockFactory, Function<Block, BlockItem> itemFactory, BlockBehaviour.Properties blockProperties)
        {
            this.type = type;
            this.blockFactory = blockFactory;
            this.itemFactory = itemFactory;
            this.blockProperties = blockProperties;
            this.serializedName = name().toLowerCase(Locale.ROOT);
        }

        public SlabBlock createSlab(CoreClay clay)
        {
            return new SlabBlock(this.blockProperties.mapColor(clay.mapColor()));
        }

        public StairBlock createStairs(CoreClay clay)
        {
            return new StairBlock(CoreBlocks.CERAMIC_BLOCKS.get(clay).get(this).get().defaultBlockState(), this.blockProperties.mapColor(clay.mapColor()));
        }

        public WallBlock createWall(CoreClay clay)
        {
            return new WallBlock(this.blockProperties.mapColor(clay.mapColor()));
        }

        public Block getBlock(CoreClay clay)
        {
            return this.blockFactory.apply(clay);
        }

        public Function<Block, BlockItem> getItemFactory()
        {
            return this.itemFactory;
        }


        public boolean hasClayType(CoreClay clay)
        {
            return !(clay.hasReducedSet() && getType() == BlockPartType.REDUCED_BLOCK);
        }

        public BlockPartType getType()
        {
            return type;
        }

        public ResourceKey<Item> getItemKey(CoreClay clay)
        {
            return ResourceKey.create(Registries.ITEM, CoreBlocks.CERAMIC_BLOCKS.get(clay).get(this).getKey().location());
        }

        @Override
        public @NotNull String getSerializedName()
        {
            return serializedName;
        }
    }

    public enum ItemPartType
    {
        // reduced item means that clay types with reducedSet: true won't have this item.
        UNFIRED_MOLD,
        ITEM,
        REDUCED_ITEM
    }

    public enum BlockPartType
    {
        // reduced block means that clay types with reducedSet: true won't have this block.
        VESSEL,
        BLOCK,
        BLOCK_SET,
        REDUCED_BLOCK
    }
}
