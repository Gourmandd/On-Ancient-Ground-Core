package net.gourmand.core.datagen.providers.tags;

import architectspalette.core.registry.APBlocks;
import architectspalette.core.registry.APTags;
import com.eerussianguy.firmalife.common.items.FLFood;
import com.eerussianguy.firmalife.common.items.FLItems;
import com.eerussianguy.firmalife.common.items.Spice;
import com.eerussianguy.firmalife.common.util.FLFruit;
import com.mrh0.createaddition.datagen.TagProvider.CATagRegister;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.decoration.palettes.AllPaletteStoneTypes;
import com.simibubi.create.content.decoration.palettes.PaletteBlockPattern;
import com.teammoeg.caupona.CPTags;
import com.therighthon.afc.common.blocks.AFCBlocks;
import com.therighthon.afc.common.blocks.AFCWood;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.vomiter.survivorsdelight.data.tags.SDTags;
import de.dafuqs.spectrum.SpectrumCommon;
import de.dafuqs.spectrum.registries.SpectrumBlocks;
import de.dafuqs.spectrum.registries.SpectrumItemTags;
import de.dafuqs.spectrum.registries.SpectrumItems;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.DecorationBlockHolder;
import net.dries007.tfc.common.blocks.GroundcoverBlockType;
import net.dries007.tfc.common.blocks.SandstoneBlockType;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.crop.Crop;
import net.dries007.tfc.common.blocks.plant.Plant;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.rock.RockCategory;
import net.dries007.tfc.common.blocks.soil.SandBlockType;
import net.dries007.tfc.common.blocks.soil.SoilBlockType;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.util.Metal;
import net.dries007.tfc.util.registry.RegistryRock;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.datagen.Accessors;
import net.gourmand.core.registry.CoreBlocks;
import net.gourmand.core.registry.CoreItems;
import net.gourmand.core.registry.category.*;
import net.gourmand.core.util.CoreHelpers;
import net.gourmand.core.util.data.RegistryOre;
import net.gourmand.core.util.modData.CauponaData;
import net.gourmand.core.util.modData.FarmersDelightData;
import net.gourmand.core.util.modData.RusticDelightData;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jetbrains.annotations.NotNull;
import org.violetmoon.quark.base.Quark;
import org.violetmoon.quark.content.building.module.MidoriModule;
import org.violetmoon.quark.content.building.module.VerticalPlanksModule;
import org.violetmoon.quark.content.tools.module.BottledCloudModule;
import org.violetmoon.quark.content.tweaks.module.GlassShardModule;
import org.violetmoon.quark.content.world.module.AncientWoodModule;
import org.violetmoon.quark.content.world.module.AzaleaWoodModule;
import org.violetmoon.quark.content.world.module.BlossomTreesModule;
import rbasamoyai.createbigcannons.index.CBCBlocks;
import rbasamoyai.createbigcannons.index.CBCItems;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@SuppressWarnings("SameParameterValue")
public class BuiltinItemTags extends TagsProvider<Item> implements Accessors
{
    final TagKey<Item> SHIMMERSTONE_ORES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, "shimmerstone_ores"));
    final TagKey<Item> AZURITE_ORES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, "azurite_ores"));

    public BuiltinItemTags(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup)
    {
        super(event.getGenerator().getPackOutput(), Registries.ITEM, lookup, AncientGroundCore.MOD_ID, event.getExistingFileHelper());
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider)
    {
        generateMetal();
        generateOre();
        generateRock();
        generateWood();
        generateGemstones();
        generateNature();
        generateColors();
        generateCeramics();
        generateGlass();
        generateFood();
        generateMisc();
        generateMultiblock();
        generateTagEntryRemovals();
        generateCuttingTags();
    }

    private void generateMetal()
    {
        tag(CoreTags.Items.BELLS)
            .add(getKey(TFCBlocks.BRASS_BELL.asItem()))
            .add(getKey(TFCBlocks.BRONZE_BELL.asItem()))
            .add(getKey(Blocks.BELL));

        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            tag(Tags.Items.INGOTS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.INGOT).getKey());
            tag(TFCTags.Items.DOUBLE_INGOTS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_INGOT).getKey());
            tag(TFCTags.Items.SHEETS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.SHEET).getKey());
            tag(TFCTags.Items.DOUBLE_SHEETS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_SHEET).getKey());
            tag(Tags.Items.RODS).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.ROD).getKey());

            tag(CoreTags.Items.METAL_DOUBLE_INGOTS.get(metalType)).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_INGOT).getKey());
            tag(CoreTags.Items.METAL_SHEETS.get(metalType)).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.SHEET).getKey());
            tag(CoreTags.Items.METAL_DOUBLE_SHEETS.get(metalType)).add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.DOUBLE_SHEET).getKey());
        }

        CategoryUtil.getTFCToolMetals().forEach(metal ->
            CategoryUtil.getTFCToolHeads().forEach(tool -> tag(CoreTags.Items.TOOL_HEADS.get(tool)).add(TFCItems.METAL_ITEMS.get(metal).get(tool).holder().getKey()))
        );

        tag(CoreTags.Items.INGOTS_IRON).addTag(CoreTags.Items.TFC_METAL_INGOTS.get(Metal.WROUGHT_IRON));
        tag(CoreTags.Items.RODS_IRON).addTag(CoreTags.Items.TFC_METAL_RODS.get(Metal.WROUGHT_IRON));
        for (Metal metalType : Metal.values())
        {
            if (Metal.ItemType.INGOT.has(metalType) && Metal.ItemType.ROD.has(metalType))
            {
                tag(CoreTags.Items.TFC_METAL_INGOTS.get(metalType)).replace().add(TFCItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.INGOT).key());
                tag(CoreTags.Items.TFC_METAL_RODS.get(metalType)).replace().add(TFCItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.ROD).key());
            }
        }

        for (CoreMetals.MetalType metalType : CoreMetals.MetalType.values())
        {
            tag(CoreTags.Items.CORE_METAL_INGOTS.get(metalType)).replace().add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.INGOT).getKey());
            tag(CoreTags.Items.CORE_METAL_RODS.get(metalType)).replace().add(CoreItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.ROD).getKey());
        }

        tag(Tags.Items.STORAGE_BLOCKS_COPPER).remove(getKey(Blocks.COPPER_BLOCK));
        tag(Tags.Items.STORAGE_BLOCKS_GOLD).remove(getKey(Blocks.GOLD_BLOCK));
        tag(CoreTags.Items.STORAGE_BLOCKS_CAST_IRON).remove(CBCBlocks.CAST_IRON_BLOCK.getId());
        tag(CoreTags.Items.STORAGE_BLOCKS_STEEL).remove(CBCBlocks.STEEL_BLOCK.getId());
        tag(CoreTags.Items.STORAGE_BLOCKS_BRONZE).remove(CBCBlocks.BRONZE_BLOCK.getId());
        tag(CoreTags.Items.STORAGE_BLOCKS_BRASS).remove(AllBlocks.BRASS_BLOCK.getId());
        tag(CoreTags.Items.STORAGE_BLOCKS_ZINC).remove(AllBlocks.ZINC_BLOCK.getId());

        tag(CATagRegister.Items.LARGE_CONNECTOR_USABLE_RODS)
            .add(TFCItems.METAL_ITEMS.get(Metal.GOLD).get(Metal.ItemType.ROD).key())
            .add(TFCItems.METAL_ITEMS.get(Metal.ROSE_GOLD).get(Metal.ItemType.ROD).key())
            .add(TFCItems.METAL_ITEMS.get(Metal.BRASS).get(Metal.ItemType.ROD).key())
            .add(CoreItems.METAL_ITEMS.get(CoreMetals.MetalType.ELECTRUM).get(Metal.ItemType.ROD).getKey());

        tag(CoreTags.Items.COPPER_BLOCKS)
            .add(getKey(Blocks.COPPER_BLOCK))
            .add(getKey(Blocks.EXPOSED_COPPER))
            .add(getKey(Blocks.WEATHERED_COPPER))
            .add(getKey(Blocks.OXIDIZED_COPPER))
            .add(getKey(Blocks.WAXED_COPPER_BLOCK))
            .add(getKey(Blocks.WAXED_EXPOSED_COPPER))
            .add(getKey(Blocks.WAXED_WEATHERED_COPPER))
            .add(getKey(Blocks.WAXED_OXIDIZED_COPPER));

        tag(CoreTags.Items.CANNON_PIECES)
            .add(getKey(CBCBlocks.WROUGHT_IRON_CANNON_END.get()))
            .add(getKey(CBCBlocks.WROUGHT_IRON_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.WROUGHT_IRON_DROP_MORTAR_END.get()))

            .add(getKey(CBCBlocks.CAST_IRON_CANNON_END.get()))
            .add(getKey(CBCBlocks.CAST_IRON_SLIDING_BREECH.get()))
            .add(getKey(CBCBlocks.CAST_IRON_QUICKFIRING_BREECH.get()))
            .add(getKey(CBCBlocks.CAST_IRON_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.CAST_IRON_CANNON_BARREL.get()))

            .add(getKey(CBCBlocks.BRONZE_CANNON_END.get()))
            .add(getKey(CBCBlocks.BRONZE_SLIDING_BREECH.get()))
            .add(getKey(CBCBlocks.BRONZE_QUICKFIRING_BREECH.get()))
            .add(getKey(CBCBlocks.BRONZE_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.BRONZE_CANNON_BARREL.get()))

            .add(getKey(CBCBlocks.STEEL_SLIDING_BREECH.get()))
            .add(getKey(CBCBlocks.STEEL_QUICKFIRING_BREECH.get()))
            .add(getKey(CBCBlocks.STEEL_SCREW_BREECH.get()))
            .add(getKey(CBCBlocks.THICK_STEEL_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.BUILT_UP_STEEL_CANNON_BARREL.get()))
            .add(getKey(CBCBlocks.BUILT_UP_STEEL_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.STEEL_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.STEEL_CANNON_BARREL.get()))

            .add(getKey(CBCBlocks.NETHERSTEEL_SCREW_BREECH.get()))
            .add(getKey(CBCBlocks.THICK_NETHERSTEEL_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.BUILT_UP_NETHERSTEEL_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.BUILT_UP_NETHERSTEEL_CANNON_BARREL.get()))
            .add(getKey(CBCBlocks.NETHERSTEEL_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.NETHERSTEEL_CANNON_BARREL.get()))

            .add(getKey(CBCBlocks.UNBORED_CAST_IRON_CANNON_BARREL.get()))
            .add(getKey(CBCBlocks.UNBORED_CAST_IRON_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.UNBORED_CAST_IRON_SLIDING_BREECH.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_CAST_IRON_SLIDING_BREECH.get()))
            .add(getKey(CBCItems.CAST_IRON_SLIDING_BREECHBLOCK.get()))

            .add(getKey(CBCBlocks.UNBORED_BRONZE_CANNON_BARREL.get()))
            .add(getKey(CBCBlocks.UNBORED_BRONZE_CANNON_CHAMBER.get()))
            .add(getKey(CBCBlocks.UNBORED_BRONZE_SLIDING_BREECH.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_BRONZE_SLIDING_BREECH.get()))
            .add(getKey(CBCItems.BRONZE_SLIDING_BREECHBLOCK.get()))

            .add(getKey(CBCBlocks.UNBORED_VERY_SMALL_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_SMALL_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_MEDIUM_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_LARGE_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_VERY_LARGE_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.VERY_SMALL_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.SMALL_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.MEDIUM_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.LARGE_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.VERY_LARGE_STEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_STEEL_SLIDING_BREECH.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_STEEL_SLIDING_BREECH.get()))
            .add(getKey(CBCItems.STEEL_SCREW_LOCK.get()))

            .add(getKey(CBCItems.STEEL_SLIDING_BREECHBLOCK.get()))
            .add(getKey(CBCBlocks.UNBORED_STEEL_SCREW_BREECH))
            .add(getKey(CBCBlocks.INCOMPLETE_STEEL_SCREW_BREECH))

            .add(getKey(CBCBlocks.UNBORED_VERY_SMALL_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_SMALL_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_MEDIUM_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_LARGE_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_VERY_LARGE_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.VERY_SMALL_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.SMALL_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.MEDIUM_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.LARGE_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.VERY_LARGE_NETHERSTEEL_CANNON_LAYER.get()))
            .add(getKey(CBCBlocks.UNBORED_NETHERSTEEL_SCREW_BREECH.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_NETHERSTEEL_SCREW_BREECH.get()))
            .add(getKey(CBCItems.NETHERSTEEL_SCREW_LOCK.get()));

        tag(CoreTags.Items.AUTOCANNON_PIECES)
            .add(getKey(CBCBlocks.CAST_IRON_AUTOCANNON_BARREL.get()))
            .add(getKey(CBCBlocks.CAST_IRON_AUTOCANNON_BARREL.get()))
            .add(getKey(CBCBlocks.CAST_IRON_AUTOCANNON_RECOIL_SPRING.get()))

            .add(getKey(CBCBlocks.BRONZE_AUTOCANNON_BARREL.get()))
            .add(getKey(CBCBlocks.BRONZE_AUTOCANNON_BARREL.get()))
            .add(getKey(CBCBlocks.BRONZE_AUTOCANNON_RECOIL_SPRING.get()))

            .add(getKey(CBCBlocks.STEEL_AUTOCANNON_BARREL.get()))
            .add(getKey(CBCBlocks.STEEL_AUTOCANNON_BARREL.get()))
            .add(getKey(CBCBlocks.STEEL_AUTOCANNON_RECOIL_SPRING.get()))

            .add(getKey(CBCBlocks.UNBORED_CAST_IRON_AUTOCANNON_BREECH.get()))
            .add(getKey(CBCBlocks.UNBORED_CAST_IRON_AUTOCANNON_RECOIL_SPRING.get()))
            .add(getKey(CBCBlocks.UNBORED_CAST_IRON_AUTOCANNON_BARREL.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_CAST_IRON_AUTOCANNON_BREECH.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_CAST_IRON_AUTOCANNON_RECOIL_SPRING.get()))
            .add(getKey(CBCItems.CAST_IRON_AUTOCANNON_BREECH_EXTRACTOR.get()))

            .add(getKey(CBCBlocks.UNBORED_BRONZE_AUTOCANNON_BREECH.get()))
            .add(getKey(CBCBlocks.UNBORED_BRONZE_AUTOCANNON_RECOIL_SPRING.get()))
            .add(getKey(CBCBlocks.UNBORED_BRONZE_AUTOCANNON_BARREL.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_BRONZE_AUTOCANNON_BREECH.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_BRONZE_AUTOCANNON_RECOIL_SPRING.get()))
            .add(getKey(CBCItems.BRONZE_AUTOCANNON_BREECH_EXTRACTOR.get()))

            .add(getKey(CBCBlocks.UNBORED_STEEL_AUTOCANNON_BREECH.get()))
            .add(getKey(CBCBlocks.UNBORED_STEEL_AUTOCANNON_RECOIL_SPRING.get()))
            .add(getKey(CBCBlocks.UNBORED_STEEL_AUTOCANNON_BARREL.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_STEEL_AUTOCANNON_BREECH.get()))
            .add(getKey(CBCBlocks.INCOMPLETE_STEEL_AUTOCANNON_RECOIL_SPRING.get()))
            .add(getKey(CBCItems.STEEL_AUTOCANNON_BREECH_EXTRACTOR.get()));
    }

    private void generateOre()
    {
        for (CoreRocks rockType : CoreRocks.values())
        {
            if (rockType.hasOres())
            {
                for (TFCOres oreType : TFCOres.values())
                {
                    if (oreType.hasBlock())
                    {
                        if (oreType.isGraded())
                        {
                            addGradedOreTags(CoreBlocks.CUSTOM_ROCK_TFC_GRADED_ORES, oreType, rockType);
                        }
                        else
                        {
                            addOreTags(CoreBlocks.CUSTOM_ROCK_TFC_ORES, oreType, rockType);
                        }
                    }
                }
            }
        }

        for (CoreOres oreType : CoreOres.values())
        {
            // if it's an ore such as bituminous coal
            if (!oreType.hasBlock())
            {
                tag(Tags.Items.ORES).add(getKey(CoreBlocks.BASIC_ORES.get(oreType)));
            }
            else
            {
                for (CoreRocks rockType : CoreRocks.values())
                {
                    if (rockType.hasOres())
                    {
                        if (oreType.isGraded())
                        {
                            addGradedOreTags(CoreBlocks.CUSTOM_ROCK_GRADED_ORES, oreType, rockType);
                        }
                        else
                        {
                            addOreTags(CoreBlocks.CUSTOM_ROCK_ORES, oreType, rockType);
                        }
                    }
                }
                for (Rock rockType : Rock.values())
                {
                    if (oreType.isGraded())
                    {
                        addGradedOreTags(CoreBlocks.GRADED_ORES, oreType, rockType);
                    }
                    else
                    {
                        addOreTags(CoreBlocks.ORES, oreType, rockType);
                    }
                }
            }
        }

        for (Rock rockType : Rock.values())
        {
            tag(AZURITE_ORES).add(getKey(CoreBlocks.ORES.get(rockType).get(CoreOres.AZURITE)));
            tag(SHIMMERSTONE_ORES).add(getKey(CoreBlocks.ORES.get(rockType).get(CoreOres.SHIMMERSTONE)));
        }

        for (CoreRocks rockType : CoreRocks.values())
        {
            if (rockType.hasOres())
            {
                tag(AZURITE_ORES).add(getKey(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(CoreOres.AZURITE)));
                tag(SHIMMERSTONE_ORES).add(getKey(CoreBlocks.CUSTOM_ROCK_ORES.get(rockType).get(CoreOres.SHIMMERSTONE)));
                add(CoreBlocks.ORE_DEPOSITS.get(rockType), List.of(TFCTags.Items.ORE_DEPOSITS));
            }
        }

        tag(CoreTags.Items.DUSTS_SULFUR).add(TFCItems.ORE_POWDERS.get(Ore.SULFUR).key());

        tag(Tags.Items.GEMS_DIAMOND).replace().add(TFCItems.GEMS.get(Ore.DIAMOND).key());
        tag(Tags.Items.GEMS_EMERALD).replace().add(TFCItems.GEMS.get(Ore.EMERALD).key());
        tag(Tags.Items.GEMS_LAPIS).replace().add(TFCItems.GEMS.get(Ore.LAPIS_LAZULI).key());

        for (Ore oreType : Ore.values())
        {
            if (oreType.isGem())
            {
                tag(CoreTags.Items.GEMS).replace().add(TFCItems.GEMS.get(oreType).key());
            }
        }

        tag(CoreTags.Items.RICH_CARBON)
            .add(getKey(Items.CHARCOAL))
            .add(SpectrumItems.PURE_COAL.getKey());
    }

    private void generateRock()
    {
        for (CoreRocks rockType : CoreRocks.values())
        {
            tag(Tags.Items.COBBLESTONES_NORMAL).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE)));
            tag(Tags.Items.COBBLESTONES_MOSSY).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE)));

            tag(TFCTags.Items.STONES_HARDENED).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.HARDENED)));

            tag(Tags.Items.STONES).add(getKey(CategoryUtil.CoreRock.TO_RAW_BLOCK.get(rockType).value()));

            tag(Tags.Items.COBBLESTONES)
                    .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.COBBLE)))
                    .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE)));

            tag(ItemTags.STAIRS)
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).stair()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).stair()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).stair()));

            tag(ItemTags.SLABS)
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).slab()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).slab()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).slab()));

            tag(ItemTags.WALLS)
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.COBBLE).wall()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_COBBLE).wall()))
                    .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS).wall()));

            tag(ItemTags.STONE_BRICKS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS)));
            tag(TFCTags.Items.AQUEDUCTS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.AQUEDUCT)));
            tag(Tags.Items.GRAVELS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.GRAVEL)));

            tag(TFCTags.Items.STONES_LOOSE)
                    .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.LOOSE)))
                    .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.MOSSY_LOOSE)));

            if (rockType.hasVariants())
            {
                tag(ItemTags.STONE_BRICKS)
                        .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BRICKS)))
                        .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS)))
                        .add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.CHISELED)));

                tag(TFCTags.Items.STONES_SMOOTH).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.SMOOTH)));

                tag(ItemTags.STAIRS)
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).stair()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).stair()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).stair()));

                tag(ItemTags.SLABS)
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).slab()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).slab()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).slab()));

                tag(ItemTags.WALLS)
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS).wall()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS).wall()))
                        .add(getKey(CoreBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH).wall()));

                tag(TFCTags.Items.STONES_PRESSURE_PLATES).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.PRESSURE_PLATE)));

                tag(ItemTags.STONE_BUTTONS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON)));
                tag(ItemTags.BUTTONS).add(getKey(CoreBlocks.ROCK_BLOCKS.get(rockType).get(Rock.BlockType.BUTTON)));
            }

            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                tag(CoreTags.Items.MAGMA_BLOCKS).add(getKey(CoreBlocks.MAGMA_BLOCKS.get(rockType)));
            }
        }

        tag(Tags.Items.COBBLESTONES_DEEPSLATE).remove(getKey(Blocks.COBBLED_DEEPSLATE)).add(getKey(CoreBlocks.ROCK_BLOCKS.get(CoreRocks.NEPHELINITE).get(Rock.BlockType.COBBLE)));
        tag(Tags.Items.COBBLESTONES_INFESTED).remove(getKey(Blocks.INFESTED_COBBLESTONE));
        tag(Tags.Items.COBBLESTONES_MOSSY).remove(getKey(Blocks.MOSSY_COBBLESTONE));
        tag(Tags.Items.COBBLESTONES_NORMAL).remove(getKey(Blocks.COBBLESTONE));

        for (Rock rockType : Rock.values())
        {
            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                tag(CoreTags.Items.MAGMA_BLOCKS).add(getKey(TFCBlocks.MAGMA_BLOCKS.get(rockType).asItem()));
            }
        }

        for (Rock rockType : Rock.values())
        {
            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                tag(CoreTags.Items.HARD_STONE)
                    .add(getKey(rockType.getBlock(Rock.BlockType.RAW).get()));

                tag(CoreTags.Items.HARD_SMOOTH_STONE)
                    .add(getKey(rockType.getBlock(Rock.BlockType.SMOOTH).get()));
            }
        }

        for (CoreRocks rockType : CoreRocks.values())
        {
            if (rockType.category() == RockCategory.IGNEOUS_EXTRUSIVE || rockType.category() == RockCategory.IGNEOUS_INTRUSIVE)
            {
                tag(CoreTags.Items.HARD_STONE)
                    .add(getKey(rockType.getBlock(Rock.BlockType.RAW).get()));

                if (rockType.hasVariant(Rock.BlockType.SMOOTH))
                {
                    tag(CoreTags.Items.HARD_SMOOTH_STONE)
                        .add(getKey(rockType.getBlock(Rock.BlockType.SMOOTH).get()));
                }
            }
        }

        //region Create Stones
        for (AllPaletteStoneTypes stoneTypes : AllPaletteStoneTypes.values())
        {
            if (stoneTypes.variantTypes == PaletteBlockPattern.VANILLA_RANGE)
            {
                switch (stoneTypes)
                {
                    case ANDESITE -> tag(stoneTypes.materialTag).add(getKey(Rock.DACITE.getBlock(Rock.BlockType.RAW).get()));
                    case GRANITE -> tag(stoneTypes.materialTag).add(getKey(Rock.CHERT.getBlock(Rock.BlockType.RAW).get()));
                    case DIORITE -> tag(stoneTypes.materialTag).add(getKey(Rock.DIORITE.getBlock(Rock.BlockType.RAW).get()));
                    case TUFF -> tag(stoneTypes.materialTag).add(getKey(Rock.TUFF.getBlock(Rock.BlockType.RAW).get()));
                    default -> tag(stoneTypes.materialTag).add(getKey(stoneTypes.baseBlock.get())); //this should not run
                }
            }

            for (BlockEntry<? extends Block> blockEntry : stoneTypes.getVariants().registeredBlocks)
            {
                tag(stoneTypes.materialTag).replace().add(getKey(blockEntry));
            }
        }
        //endregion
    }

    private void generateWood()
    {
        for (SpectrumWood woodType : SpectrumWood.values())
        {
            tag(TFCTags.Items.LUMBER).add(getKey(CoreItems.LUMBER.get(woodType).get()));

            tag(TFCTags.Items.TWIGS).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG)));
            tag(TFCTags.Items.CAN_BE_LIT_ON_TORCH).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG)));
            tag(Tags.Items.RODS_WOODEN).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TWIG)));

            tag(TFCTags.Items.SUPPORT_BEAMS).add(getKey(CoreItems.SUPPORTS.get(woodType).get()));
            tag(TFCTags.Items.SCRIBING_TABLES).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SCRIBING_TABLE)));
            tag(TFCTags.Items.SEWING_TABLES).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SEWING_TABLE)));
            tag(TFCTags.Items.LOOMS).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.LOOM)));
            tag(TFCTags.Items.TOOL_RACKS).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.TOOL_RACK)));
            tag(TFCTags.Items.SLUICES).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SLUICE)));
            tag(TFCTags.Items.BARRELS).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.BARREL)));
            tag(TFCTags.Items.MINECART_HOLDABLE).add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.BARREL)));
        }

        add(CoreBlocks.SPECTRUM_WOOD_BOARDS, List.of(APTags.BOARDS_ITEM));
        add(CoreBlocks.TFC_WOOD_BOARDS, List.of(APTags.BOARDS_ITEM));
        add(CoreBlocks.AFC_WOOD_BOARDS, List.of(APTags.BOARDS_ITEM));

        tag(Tags.Items.CHESTS_WOODEN).remove(getKey(Blocks.CHEST)).remove(getKey(Blocks.TRAPPED_CHEST));
        tag(Tags.Items.CHESTS_TRAPPED).remove(getKey(Blocks.TRAPPED_CHEST));
    }

    private void generateGemstones()
    {
        //TODO: add relevant gemstone related tags, ie: clusters, budding blocks.

        tag(CoreTags.Items.GEMSTONE_BLOCKS)
            .add(getKey(Blocks.AMETHYST_BLOCK))
            .add(getKey(SpectrumBlocks.CITRINE_BLOCK.get()))
            .add(getKey(SpectrumBlocks.TOPAZ_BLOCK.get()))
            .add(getKey(SpectrumBlocks.ONYX_BLOCK.get()))
            .add(getKey(SpectrumBlocks.MOONSTONE_BLOCK.get()));
    }

    private void generateCeramics()
    {
        for (CoreClay clayType : CoreClay.values())
        {
            for (CoreClay.ItemType itemType : CoreClay.ItemType.values())
            {
                if (itemType.getType() == CoreClay.ItemPartType.UNFIRED_MOLD && itemType != CoreClay.ItemType.INGOT)
                {
                    tag(TFCTags.Items.UNFIRED_MOLDS).add(itemType.getItemKey(clayType));
                    tag(CoreTags.Items.CLAY_RECYCLING_5.get(clayType)).add(itemType.getItemKey(clayType));
                }
            }

            tag(CoreTags.Items.CLAY_BRICKS).add(CoreClay.ItemType.UNFIRED_BRICK.getItemKey(clayType));
            tag(CoreTags.Items.UNFIRED_VESSELS).add(CoreClay.ItemType.UNFIRED_VESSEL.getItemKey(clayType));
            tag(Tags.Items.BRICKS).add(CoreClay.ItemType.BRICK.getItemKey(clayType));
            tag(TFCTags.Items.VESSELS).add(CoreClay.ItemType.VESSEL.getItemKey(clayType));
            tag(TFCTags.Items.UNFIRED_VESSELS).add(CoreClay.ItemType.UNFIRED_VESSEL.getItemKey(clayType));
            tag(TFCTags.Items.FLUID_ITEM_INGREDIENT_EMPTY_CONTAINERS).add(CoreClay.ItemType.JUG.getItemKey(clayType));
            tag(TFCTags.Items.FIRED_VESSELS).add(CoreClay.BlockType.LARGE_VESSEL.getItemKey(clayType));
            tag(TFCTags.Items.UNFIRED_LARGE_VESSELS).add(CoreClay.ItemType.UNFIRED_LARGE_VESSEL.getItemKey(clayType));
            tag(AllTags.AllItemTags.UPRIGHT_ON_BELT.tag).add(CoreClay.ItemType.JUG.getItemKey(clayType));

            tag(TFCTags.Items.LARGE_VESSELS)
                .add(CoreClay.ItemType.UNFIRED_LARGE_VESSEL.getItemKey(clayType))
                .add(CoreClay.BlockType.LARGE_VESSEL.getItemKey(clayType));


            tag(CoreTags.Items.CLAY_RECYCLING_5.get(clayType)).add(
                CoreClay.ItemType.UNFIRED_VESSEL.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_JUG.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_POT.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_SPINDLE_HEAD.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_PAN.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_BLOWPIPE.getItemKey(clayType)
            );

            tag(CoreTags.Items.CLAY_RECYCLING_1.get(clayType)).add(
                CoreClay.ItemType.UNFIRED_BRICK.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_BOWL.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_FLOWER_POT.getItemKey(clayType),
                CoreClay.ItemType.INGOT.getItemKey(clayType)
            );

            tag(TFCTags.Items.UNFIRED_POTTERY).add(
                CoreClay.ItemType.UNFIRED_BRICK.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_BOWL.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_FLOWER_POT.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_VESSEL.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_JUG.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_POT.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_SPINDLE_HEAD.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_PAN.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_BLOWPIPE.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_LARGE_VESSEL.getItemKey(clayType)
            );

            if (!clayType.hasReducedSet())
            {
                tag(CoreTags.Items.CLAY_BALLS).add(CoreItems.CERAMICS.get(clayType).get(CoreClay.ItemType.CLAY_BALL).getKey());
            }

            tag(CoreTags.Items.INTERNAL_UNFIRED_CLAY_ITEM_SMALL).add(
                CoreClay.ItemType.UNFIRED_BRICK.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_BOWL.getItemKey(clayType)
            );

            tag(CoreTags.Items.INTERNAL_UNFIRED_CLAY_ITEM_MEDIUM).add(
                CoreClay.ItemType.UNFIRED_FLOWER_POT.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_BLOWPIPE.getItemKey(clayType),
                CoreClay.ItemType.INGOT.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_LARGE_VESSEL.getItemKey(clayType)
            );

            tag(CoreTags.Items.INTERNAL_UNFIRED_CLAY_ITEM_LARGE).add(
                CoreClay.ItemType.UNFIRED_JUG.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_SPINDLE_HEAD.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_PAN.getItemKey(clayType),
                CoreClay.ItemType.UNFIRED_POT.getItemKey(clayType)
            );
        }

        for (Metal.ItemType itemType : Metal.ItemType.values())
        {
            if (itemType.hasMold() && itemType != Metal.ItemType.INGOT)
            {
                tag(CoreTags.Items.INTERNAL_UNFIRED_CLAY_ITEM_MEDIUM)
                    .add(CoreItems.UNFIRED_FIRE_MOLDS.get(itemType).getKey());
            }
        }

        tag(CoreTags.Items.UNFIRED_VESSELS).add(TFCItems.UNFIRED_VESSEL.key());

        for (DyeColor color : DyeColor.values())
        {
            tag(CoreTags.Items.UNFIRED_VESSELS).add(TFCItems.UNFIRED_GLAZED_VESSELS.get(color).key());
        }

        for (Metal.ItemType itemType: Metal.ItemType.values())
        {
            if (itemType.hasMold() && itemType != Metal.ItemType.INGOT)
            {
                tag(TFCTags.Items.UNFIRED_MOLDS).add(CoreItems.UNFIRED_FIRE_MOLDS.get(itemType).getKey());
                tag(TFCTags.Items.FIRED_MOLDS).add(CoreItems.FIRE_MOLDS.get(itemType).getKey());
            }
        }

        tag(CoreTags.Items.KAOLIN_CLAYS)
            .add(getKey(TFCBlocks.KAOLIN_CLAY_GRASS.asItem()))
            .add(getKey(TFCBlocks.WHITE_KAOLIN_CLAY.asItem()))
            .add(getKey(TFCBlocks.PINK_KAOLIN_CLAY.asItem()))
            .add(getKey(TFCBlocks.RED_KAOLIN_CLAY.asItem()));

        tag(CoreTags.Items.CLAY_BALLS)
            .add(getKey(Items.CLAY_BALL))
            .add(TFCItems.FIRE_CLAY.key())
            .add(TFCItems.KAOLIN_CLAY.key());

        tag(CoreTags.Items.CLAY_BRICKS).add(TFCItems.UNFIRED_BRICK.key());
    }

    private void generateNature()
    {
        add(CoreBlocks.FRUIT_TREE_LEAVES, List.of(ItemTags.LEAVES));
        add(CoreBlocks.FRUIT_TREE_SAPLINGS, List.of(ItemTags.SAPLINGS));
        add(CoreBlocks.WILD_CROPS, List.of(TFCTags.Items.WILD_CROPS));

        tag(Tags.Items.CROPS_BEETROOT).replace().add(getFood(Food.BEET));
        tag(CoreTags.Items.CROPS_CABBAGE).replace().add(getFood(Food.CABBAGE));
        tag(Tags.Items.CROPS_CACTUS).replace().add(TFCItems.CACTUS_WOOD.key());
        tag(Tags.Items.CROPS_COCOA_BEAN).replace().add(FLItems.FOODS.get(FLFood.COCOA_BEANS).key());
        tag(CoreTags.Items.CROPS_GRAIN).replace().addTag(CoreTags.Items.FOODS_GRAIN);
        tag(Tags.Items.CROPS_MELON).replace().add(getKey(TFCBlocks.MELON.asItem()));
        tag(Tags.Items.CROPS_SUGAR_CANE).replace().add(getFood(Food.SUGARCANE));
        tag(CoreTags.Items.CROPS_TOMATO).replace().add(getFood(Food.TOMATO));
        tag(CoreTags.Items.CROPS_ONION).replace().add(getFood(Food.ONION));

        tag(CoreTags.Items.CROPS_BELL_PEPPER).replace()
            .add(getFood(Food.GREEN_BELL_PEPPER))
            .add(getFood(Food.RED_BELL_PEPPER))
            .add(getFood(Food.YELLOW_BELL_PEPPER));

        tag(Tags.Items.CROPS_POTATO).replace()
            .add(getFood(Food.POTATO))
            .add(getFood(Food.BAKED_POTATO));

        tag(Tags.Items.CROPS_PUMPKIN).replace().add(getKey(TFCBlocks.PUMPKIN.asItem()));
        tag(CoreTags.Items.CROPS_RICE).replace()
            .add(getFood(Food.RICE_GRAIN))
            .add(getFood(Food.RICE_FLOUR))
            .add(getFood(Food.COOKED_RICE));

        tag(Tags.Items.CROPS_WHEAT).replace()
            .add(getFood(Food.WHEAT_GRAIN))
            .add(getFood(Food.WHEAT_FLOUR));

        tag(Tags.Items.PUMPKINS).replace().add(getKey(TFCBlocks.PUMPKIN.asItem()));

        tag(CoreTags.Items.STRAW).replace().add(TFCItems.STRAW.key());

        tag(Tags.Items.PUMPKINS_NORMAL).replace().add(getKey(TFCBlocks.PUMPKIN.asItem()));
        tag(Tags.Items.SEEDS_WHEAT).replace().add(TFCItems.CROP_SEEDS.get(Crop.WHEAT).key());
        tag(Tags.Items.SEEDS_PUMPKIN).replace().add(TFCItems.CROP_SEEDS.get(Crop.PUMPKIN).key());
        tag(Tags.Items.SEEDS_MELON).replace().add(TFCItems.CROP_SEEDS.get(Crop.MELON).key());
        tag(Tags.Items.SEEDS_BEETROOT).replace().add(TFCItems.CROP_SEEDS.get(Crop.BEET).key());
        tag(CoreTags.Items.SEEDS_COCOA).replace().add(getFood(FLFood.COCOA_BEANS));

        tag(CoreTags.Items.KELP).replace()
            .add(getKey(TFCBlocks.PLANTS.get(Plant.LEAFY_KELP).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.WINGED_KELP).get()));

        tag(Tags.Items.SEEDS)
            .remove(getKey(Items.WHEAT_SEEDS))
            .remove(getKey(Items.BEETROOT_SEEDS))
            .remove(getKey(Items.PUMPKIN_SEEDS))
            .remove(getKey(Items.MELON_SEEDS))
            .remove(getKey(Items.CARROT))
            .remove(getKey(Items.POTATO))
            .remove(getKey(ModItems.CABBAGE_SEEDS.get()))
            .remove(getKey(ModItems.TOMATO_SEEDS.get()))
            .remove(getKey(ModItems.RICE.get()))
            //ugly to have the whole thing here, but both FD and RD have a "ModItems" class...
            .remove(com.phantomwing.rusticdelight.item.ModItems.COFFEE_BEANS.getKey())
            .remove(com.phantomwing.rusticdelight.item.ModItems.COTTON_SEEDS.getKey())
            .remove(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SEEDS.getKey());

        for (SpectrumWood woodType : SpectrumWood.values())
        {
            if (woodType.getSpectrumWoodType() == SpectrumWood.SpectrumWoodType.COLORED_TREE)
            {
                tag(CoreTags.Items.SPECTRUM_COLORED_SAPLINGS).replace()
                    .add(getKey(CoreBlocks.DEEPER_DOWN_WOODS.get(woodType).get(Wood.BlockType.SAPLING).get()));
            }
        }

    }

    private void generateColors()
    {
        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.BLACK))
            .add(getKey(Items.WITHER_ROSE))
            .add(getKey(Items.INK_SAC))
            .add(TFCItems.ORES.get(Ore.BITUMINOUS_COAL).key())
            .add(TFCItems.POWDERS.get(Powder.CHARCOAL).key());

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.YELLOW))
            .add(TFCItems.ORE_POWDERS.get(Ore.LIMONITE).key())
            .add(getKey(TFCBlocks.PLANTS.get(Plant.CALENDULA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.DANDELION).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.MEADS_MILKWEED).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.GOLDENROD).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SNAPDRAGON_YELLOW).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.DESERT_FLAME).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.YELLOW_WATER_LILY).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.ELEGANT_SUNBURST_LICHEN).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.YELLOW_SAXIFRAGE).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.BUTTERCUP).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SUNFLOWER).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.WHITE))
            .add(getKey(Items.BONE_MEAL))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.HOUSTONIA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.LILY_OF_THE_VALLEY).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.EDELWEISS).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.OXEYE_DAISY).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.BEACHGRASS).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.PRIMROSE).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SNAPDRAGON_WHITE).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.TRILLIUM).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SPANISH_MOSS).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.TULIP_WHITE).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.WHITE_WATER_LILY).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.RED))
            .add(TFCItems.ORE_POWDERS.get(Ore.HEMATITE).key())
            .add(getKey(TFCBlocks.PLANTS.get(Plant.GUZMANIA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.POPPY).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.ROSE).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SNAPDRAGON_RED).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.TROPICAL_MILKWEED).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.TULIP_RED).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.VRIESEA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.ANTHURIUM).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.BLOOD_LILY).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.HELICONIA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.KANGAROO_PAW).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.TANK_BROMELIAD).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.KINNIKINNICK).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.PURPLE))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.ALLIUM).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.BLACK_ORCHID).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.PEROVSKIA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.BLUE_GINGER).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.PICKERELWEED).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.HEATHER).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.PURPLE_WATER_LILY).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SHAWIASH).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.PINK))
            .add(getKey(SpectrumBlocks.SWEET_PEA.get()))
            .add(TFCItems.POWDERS.get(Powder.KAOLINITE).key())
            .add(getKey(TFCBlocks.PLANTS.get(Plant.FOXGLOVE).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SACRED_DATURA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.TULIP_PINK).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SNAPDRAGON_PINK).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.HIBISCUS).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.LOTUS).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.MAIDEN_PINK).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.MOSS_CAMPION).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.RAMUNDA).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.ORANGE))
            .add(getKey(SpectrumBlocks.APRICOTTI.get()))
            .add(TFCItems.ORE_POWDERS.get(Ore.SYLVITE).key())
            .add(TFCItems.ORE_POWDERS.get(Ore.NATIVE_COPPER).key())
            .add(getKey(Blocks.TORCHFLOWER))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.BUTTERFLY_MILKWEED).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.CANNA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.QANTU).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.PALASH).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.NASTURTIUM).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.STRELITZIA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.TULIP_ORANGE).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.WATER_CANNA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.MARIGOLD).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.FLAME_VINE).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.MAGENTA))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.ATHYRIUM_FERN).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.MORNING_GLORY).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.PULSATILLA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.LILAC).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SILVER_SPURFLOWER).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.AZALEA).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.LIME))
            .add(getKey(TFCBlocks.SEA_PICKLE.get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.MOSS).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.LIGHT_GRAY))
            .add(TFCItems.ORE_POWDERS.get(Ore.NATIVE_SILVER).key())
            .add(TFCItems.ORE_POWDERS.get(Ore.SPHALERITE).key())
            .add(getKey(TFCBlocks.PLANTS.get(Plant.YUCCA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SILVER_BROMELIAD).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.LIGHT_BLUE))
            .add(getKey(Blocks.PITCHER_PLANT));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.GREEN))
            .add(TFCItems.ORE_POWDERS.get(Ore.MALACHITE).key())
            .add(TFCItems.ORE_POWDERS.get(Ore.BISMUTHINITE).key())
            .add(getKey(TFCBlocks.PLANTS.get(Plant.BARREL_CACTUS).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.REINDEER_LICHEN).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SILKEN_PINCUSHION_CACTUS).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.PRICKLY_PEAR).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.PRICKLY_PEAR_PURPLE).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.GRAY))
            .add(TFCItems.ORE_POWDERS.get(Ore.MAGNETITE).key())
            .add(TFCItems.ORE_POWDERS.get(Ore.CASSITERITE).key())
            .add(TFCItems.ORE_POWDERS.get(Ore.TETRAHEDRITE).key());

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.CYAN))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.LABRADOR_TEA).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SAPPHIRE_TOWER).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.MOUNTAIN_HULLWORT).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.PENWORTEL).get()));

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.BROWN))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.SARGASSUM).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.FIELD_HORSETAIL).get()))
            .add(TFCItems.ORE_POWDERS.get(Ore.GARNIERITE).key())
            .add(TFCItems.ORES.get(Ore.LIGNITE).key());

        tag(CoreTags.Items.MAKES_DYE.get(DyeColor.BLUE))
            .add(TFCItems.ORE_POWDERS.get(Ore.GRAPHITE).key())
            .add(TFCItems.ORE_POWDERS.get(Ore.LAPIS_LAZULI).key())
            .add(getKey(TFCBlocks.PLANTS.get(Plant.BLUE_ORCHID).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.GRAPE_HYACINTH).get()))
            .add(getKey(TFCBlocks.PLANTS.get(Plant.CORNFLOWER).get()));
    }

    private void generateGlass()
    {
        tag(CoreTags.Items.MOLTEN_GLASS).add(getKey(CoreBlocks.CLEAR_MOLTEN_GLASS.get()));
        add(CoreBlocks.COLORED_MOLTEN_GLASS, List.of(CoreTags.Items.MOLTEN_GLASS));

        tag(CoreTags.Items.LEAD_GLASS).add(getKey(CoreBlocks.CLEAR_LEAD_GLASS.get()));
        add(CoreBlocks.COLOURED_LEAD_GLASS, List.of(CoreTags.Items.LEAD_GLASS));

        tag(CoreTags.Items.LEAD_GLASS_PANES).add(getKey(CoreBlocks.CLEAR_LEAD_GLASS_PANE.get()));
        add(CoreBlocks.COLOURED_LEAD_GLASS_PANE, List.of(CoreTags.Items.LEAD_GLASS_PANES));

        tag(TFCTags.Items.BOWL_POWDERS).add(AllItems.POWDERED_OBSIDIAN.getKey());

        tag(CoreTags.Items.GLASS_PANES_CHEAP).replace()
            .add(getKey(Blocks.GLASS_PANE))
            .add(getKey(Blocks.RED_STAINED_GLASS_PANE))
            .add(getKey(Blocks.PINK_STAINED_GLASS_PANE))
            .add(getKey(Blocks.WHITE_STAINED_GLASS_PANE))
            .add(getKey(Blocks.ORANGE_STAINED_GLASS_PANE))
            .add(getKey(Blocks.YELLOW_STAINED_GLASS_PANE))
            .add(getKey(Blocks.GREEN_STAINED_GLASS_PANE))
            .add(getKey(Blocks.CYAN_STAINED_GLASS_PANE))
            .add(getKey(Blocks.BLUE_STAINED_GLASS_PANE))
            .add(getKey(Blocks.LIGHT_BLUE_STAINED_GLASS_PANE))
            .add(getKey(Blocks.MAGENTA_STAINED_GLASS_PANE))
            .add(getKey(Blocks.PURPLE_STAINED_GLASS_PANE))
            .add(getKey(Blocks.GRAY_STAINED_GLASS_PANE))
            .add(getKey(Blocks.LIGHT_GRAY_STAINED_GLASS_PANE))
            .add(getKey(Blocks.BLACK_STAINED_GLASS_PANE))
            .add(getKey(Blocks.LIME_STAINED_GLASS_PANE))
            .add(getKey(Blocks.BROWN_STAINED_GLASS_PANE));

        tag(CoreTags.Items.LENS).add(TFCItems.LENS.key());

        for (DyeColor dyeColor : DyeColor.values())
        {
            tag(CoreTags.Items.LENS).add(CoreItems.COLORED_LENS.get(dyeColor).getKey());
        }

        tag(Quark.asTagKey(Registries.ITEM, "shards")).remove(getKey(GlassShardModule.dirtyShard));
    }

    private void generateFood()
    {
        tag(CoreTags.Items.SPICES).addTag(CoreTags.Items.SAVOURY_SPICES).addTag(CoreTags.Items.SWEET_SPICES);

        tag(CoreTags.Items.SAVOURY_SPICES)
            .add(getKey(CauponaData.References.Items.GARUM_SPICE_JAR.value()))
            .add(getKey(CauponaData.References.Items.SAPA_SPICE_JAR.value()))
            .add(getKey(CauponaData.References.Items.VINEGAR_SPICE_JAR.value()))
            .add(getKey(CauponaData.References.Items.ASAFOETIDA_SPICE_JAR.value()))
            .add(getFood(Spice.BASIL_LEAVES))
            .add(getFood(Spice.CHOPPED_CILANTRO))
            .add(getFood(Spice.ALLSPICE))
            .add(getFood(Spice.BAY_LEAVES))
            .add(getFood(Spice.GROUND_CUMIN));

        tag(CoreTags.Items.SWEET_SPICES)
            .add(SpectrumItems.MYCEYLON.getKey())
            .add(getKey(CauponaData.References.Items.CHIVES_SPICE_JAR.value()))
            .add(getKey(CauponaData.References.Items.SUGAR_SPICE_JAR.value()))
            .add(getFood(Spice.ALLSPICE))
            .add(getFood(Spice.VANILLA))
            .add(getFood(Spice.GROUND_CARDAMOM));

        tag(CoreTags.Items.FOODS_FOOD_POISONING)
            .addTag(CoreTags.Items.FOODS_RAW_FOWL)
            .addTag(CoreTags.Items.FOODS_DOUGH)
            .remove(getKey(Items.CHICKEN))
            .remove(getKey(ModItems.WHEAT_DOUGH.get()));

        //region Compatibility
        tag(Tags.Items.DRINKS_MILK).remove(getKey(Items.MILK_BUCKET));

        tag(CoreTags.Items.FOODS_COOKED_FISH_COD).replace().addTag(CoreTags.Items.FOODS_COOKED_COD); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_FISH_SALMON).replace().addTag(CoreTags.Items.FOODS_COOKED_SALMON); //compatibility
        tag(CoreTags.Items.FOODS_RAW_FISH_COD).replace().addTag(CoreTags.Items.FOODS_RAW_COD); //compatibility
        tag(CoreTags.Items.FOODS_RAW_FISH_SALMON).replace().addTag(CoreTags.Items.FOODS_RAW_SALMON); //compatibility

        tag(CoreTags.Items.FOODS_COOKED_MEAT_BEEF).replace().addTag(CoreTags.Items.FOODS_COOKED_BEEF); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_MEAT_CHICKEN).replace().addTag(CoreTags.Items.FOODS_COOKED_CHICKEN); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_MEAT_MUTTON).replace().addTag(CoreTags.Items.FOODS_COOKED_MUTTON); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_MEAT_PORK).replace().addTag(CoreTags.Items.FOODS_COOKED_PORK); //compatibility
        tag(CoreTags.Items.FOODS_COOKED_MEAT_RABBIT).replace().addTag(CoreTags.Items.FOODS_COOKED_RABBIT); //compatibility

        tag(CoreTags.Items.FOODS_RAW_MEAT_BEEF).replace().addTag(CoreTags.Items.FOODS_RAW_BEEF); //compatibility
        tag(CoreTags.Items.FOODS_RAW_MEAT_BACON).replace().add(getKey(ModItems.BACON.get())); //compatibility
        tag(CoreTags.Items.FOODS_RAW_MEAT_MUTTON).replace().addTag(CoreTags.Items.FOODS_RAW_MUTTON); //compatibility
        tag(CoreTags.Items.FOODS_RAW_MEAT_PORK).replace().addTag(CoreTags.Items.FOODS_RAW_PORK); //compatibility
        tag(CoreTags.Items.RAW_BEEF_COMPATIBILITY).replace().addTag(CoreTags.Items.FOODS_RAW_BEEF); //compatibility

        tag(CoreTags.Items.FOODS_FILLET_FISH).replace().addTag(CoreTags.Items.FOODS_FISH);

        tag(CoreTags.Items.FOODS_BEETROOT).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT); //compatibility
        tag(CoreTags.Items.FOODS_CARROT).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_CARROT); //compatibility
        tag(CoreTags.Items.FOODS_POTATO).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_POTATO); //compatibility
        tag(CoreTags.Items.FOODS_CABBAGE).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_CABBAGE); //compatibility
        tag(CoreTags.Items.FOODS_ONION).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_ONION); //compatibility
        tag(CoreTags.Items.FOODS_TOMATO).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_TOMATO); //compatibility
        tag(CoreTags.Items.FOODS_BELL_PEPPER).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_BELL_PEPPER); //compatibility
        tag(CoreTags.Items.FOODS_PUMPKIN).replace().addTag(CoreTags.Items.FOODS_VEGETABLE_PUMPKIN); //compatibility

        tag(CoreTags.Items.FOODS_GRAIN_RICE).replace().addTag(CoreTags.Items.FOODS_RICE); //compatibility
        tag(CoreTags.Items.FOODS_BERRY).replace().addTag(CoreTags.Items.FOODS_FRUIT_BERRIES); //compatibility

        tag(CoreTags.Items.FOODS_DOUGH_WHEAT).remove(getKey(ModItems.WHEAT_DOUGH.get())); //compatibility

        tag(CoreTags.Items.FOODS_YELLOW_BELL_PEPPER).replace()
            .add(getFood(Food.YELLOW_BELL_PEPPER))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_YELLOW.asItem()))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_YELLOW.asItem()))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_SLICE_YELLOW.asItem()));
        tag(CoreTags.Items.FOODS_RED_BELL_PEPPER).replace()
            .add(getFood(Food.RED_BELL_PEPPER))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_RED.asItem()))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_RED.asItem()))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_SLICE_RED.asItem()));
        tag(CoreTags.Items.FOODS_GREEN_BELL_PEPPER).replace()
            .add(getFood(Food.GREEN_BELL_PEPPER))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_GREEN.asItem()))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_GREEN.asItem()))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.ROASTED_BELL_PEPPER_SLICE_GREEN.asItem()));

        tag(ModTags.Items.KNIVES).replace().addTag(TFCTags.Items.TOOLS_KNIFE);

        tag(com.phantomwing.rusticdelight.tags.ModTags.Items.SPRING_ROLL_INGREDIENTS).replace()
            .addTag(CoreTags.Items.FOODS_RAW_FISH)
            .addTag(CoreTags.Items.FOODS_RAW_PORK)
            .addTag(CoreTags.Items.FOODS_RAW_CHICKEN)
            .addTag(CoreTags.Items.FOODS_RAW_BEEF)
            .addTag(CoreTags.Items.FOODS_RAW_MUTTON)
            .addTag(Tags.Items.EGGS)
            .addTag(CoreTags.Items.FOODS_EDIBLE_MUSHROOMS)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_CARROT)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_POTATO)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_BELL_PEPPER);

        tag(com.phantomwing.rusticdelight.tags.ModTags.Items.STUFFED_BELL_PEPPER_INGREDIENTS).replace()
            .addTag(CoreTags.Items.FOODS_RAW_FISH)
            .addTag(CoreTags.Items.FOODS_RAW_PORK)
            .addTag(CoreTags.Items.FOODS_RAW_CHICKEN)
            .addTag(CoreTags.Items.FOODS_RAW_BEEF)
            .addTag(CoreTags.Items.FOODS_RAW_MUTTON)
            .addTag(Tags.Items.EGGS)
            .addTag(CoreTags.Items.FOODS_EDIBLE_MUSHROOMS)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_CARROT)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_POTATO)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_TOMATO)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_CABBAGE)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_ONION);

        tag(com.phantomwing.rusticdelight.tags.ModTags.Items.SYRUP_INGREDIENTS).replace()
            .add(getFood(Food.RED_APPLE))
            .add(getFood(Food.GREEN_APPLE))
            .add(getFood(Food.BEET));

        tag(com.phantomwing.rusticdelight.tags.ModTags.Items.COOKING_OIL_INGREDIENTS).replace()
            .add(TFCItems.CROP_SEEDS.get(Crop.SOYBEAN).key())
            .add(TFCItems.CROP_SEEDS.get(Crop.SQUASH).key())
            .add(TFCItems.CROP_SEEDS.get(Crop.PUMPKIN).key())
            .add(TFCItems.CROP_SEEDS.get(Crop.PEANUT).key())
            .add(TFCItems.CROP_SEEDS.get(Crop.CANOLA).key());

        tag(SDTags.ItemTags.CHOCOLATE_FOR_CHEESECAKE).replace()
            .add(getFood(FLFood.WHITE_CHOCOLATE))
            .add(getFood(FLFood.MILK_CHOCOLATE))
            .add(getFood(FLFood.DARK_CHOCOLATE))
            .add(AllItems.BAR_OF_CHOCOLATE.getKey());

        tag(SDTags.ItemTags.FRUIT_FOR_CHEESECAKE)
            .remove(getFood(Food.CHERRY));

        tag(CoreTags.Items.SPECTRUM_COMMON_MEATS).replace()
            .addTag(CoreTags.Items.FOODS_COOKED_BEEF)
            .addTag(CoreTags.Items.FOODS_COOKED_MUTTON)
            .addTag(CoreTags.Items.FOODS_COOKED_PORK);

        tag(CoreTags.Items.SPECTRUM_WATER_MEATS).replace()
            .addTag(CoreTags.Items.FOODS_FISH);

        tag(CoreTags.Items.SPECTRUM_LEAN_MEATS).replace()
            .addTag(CoreTags.Items.FOODS_COOKED_RABBIT)
            .addTag(CoreTags.Items.FOODS_COOKED_FOWL);
        //region Caupona

        //region General
        tag(CPTags.Items.CEREALS).replace().addTag(CoreTags.Items.FOODS_FLOUR);

        tag(CoreTags.Items.CAUPONA_GARUM_FISH).replace()
            .add(getFood(Food.BLUEGILL))
            .add(getFood(Food.CRAPPIE))
            .add(getFood(Food.LAKE_TROUT))
            .add(getFood(Food.LARGEMOUTH_BASS))
            .add(getFood(Food.RAINBOW_TROUT))
            .add(getFood(Food.SALMON))
            .add(getFood(Food.SMALLMOUTH_BASS))
            .add(getFood(Food.PACU))
            .add(getFood(Food.ARCTIC_CHAR))
            .add(getFood(Food.RED_PIRANHA))
            .add(getFood(Food.COD));

        tag(CoreTags.Items.CAUPONA_VINEGAR_FRUITS).replace()
            .add(getFood(FLFruit.FIG))
            .add(getFood(FLFruit.PINEAPPLE))
            .add(getFood(Food.BANANA))
            .add(getFood(Food.RED_APPLE))
            .add(getFood(Food.GREEN_APPLE))
            .add(getFood(Food.ORANGE))
            .add(getFood(Food.LEMON))
            .add(getFood(Food.PEACH))
            .add(getFood(Food.PLUM))
            .add(getFood(Food.MELON_SLICE));

        tag(CoreTags.Items.CAUPONA_VINEGAR_FRUITS_SMALL).replace()
            .add(getFood(Food.CHERRY))
            .add(getFood(Food.OLIVE));
        //endregion

        //region Seafood
        tag(CPTags.Items.FISH).replace().addTag(CoreTags.Items.FOODS_FISH);

        tag(CPTags.Items.CRUSTACEANS).replace()
            .add(getFood(Food.SHELLFISH))
            .add(getFood(Food.COOKED_SHELLFISH))
            .add(getFood(Food.FROG_LEGS))
            .add(getFood(Food.COOKED_FROG_LEGS))
            .add(getFood(Food.CALAMARI))
            .add(getFood(Food.COOKED_CALAMARI))
            .add(getKey(TFCBlocks.GROUNDCOVER.get(GroundcoverBlockType.MUSSEL).get()))
            .add(getKey(TFCBlocks.GROUNDCOVER.get(GroundcoverBlockType.MOLLUSK).get()));
        //endregion

        //meat
        tag(CPTags.Items.MEAT).replace().addTag(CoreTags.Items.FOODS_RED_MEAT);
        tag(CPTags.Items.POULTRY).replace().addTag(CoreTags.Items.FOODS_FOWL);

        //cereal
        tag(CPTags.Items.BAKED).replace().addTag(CoreTags.Items.FOODS_BREAD);

        //endregion

        //endregion

        //region Vegetables
        tag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT).replace().add(getFood(Food.BEET));
        tag(CoreTags.Items.FOODS_VEGETABLE_BELL_PEPPER).replace()
            .add(getFood(Food.GREEN_BELL_PEPPER))
            .add(getFood(Food.RED_BELL_PEPPER))
            .add(getFood(Food.YELLOW_BELL_PEPPER));
        tag(CoreTags.Items.FOODS_VEGETABLE_CABBAGE).replace().addTag(CoreTags.Items.CROPS_CABBAGE);
        tag(CoreTags.Items.FOODS_VEGETABLE_CARROT).replace().add(getFood(Food.CARROT));
        tag(CoreTags.Items.FOODS_VEGETABLE_TOMATO).replace().add(getFood(Food.TOMATO));
        tag(CoreTags.Items.FOODS_VEGETABLE_ONION).replace().add(getFood(Food.ONION));
        tag(CoreTags.Items.FOODS_VEGETABLE_POTATO).replace()
            .add(getFood(Food.POTATO))
            .add(getFood(Food.BAKED_POTATO));
        tag(CoreTags.Items.FOODS_VEGETABLE_PUMPKIN).replace()
            .add(getFood(Food.PUMPKIN_CHUNKS))
            .add(getKey(TFCBlocks.PUMPKIN.get()));

        tag(CoreTags.Items.FOODS_DRIED_KELP).replace().add(getFood(Food.DRIED_KELP));
        tag(CoreTags.Items.FOODS_EDIBLE_MUSHROOMS).replace().add(getKey(Items.BROWN_MUSHROOM));
        tag(CoreTags.Items.FOODS_FULL_VEGETABLES)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_POTATO)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_TOMATO)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_CARROT)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_ONION)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_BELL_PEPPER)
            .add(getFood(Food.SOYBEAN))
            .add(getFood(Food.GREEN_BEAN))
            .add(getFood(Food.MAIZE));

        tag(CoreTags.Items.FOODS_ROOT_VEGETABLES)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_POTATO)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_TOMATO)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_CARROT)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_ONION)
            .addTag(CoreTags.Items.FOODS_VEGETABLE_BEETROOT)
            .add(getFood(Food.CATTAIL_ROOT))
            .add(getFood(Food.TARO_ROOT));

        tag(CoreTags.Items.FOODS_SEAWEED).replace()
            .addTag(CoreTags.Items.FOODS_DRIED_KELP)
            .add(getKey(TFCBlocks.GROUNDCOVER.get(GroundcoverBlockType.SEAWEED).get()));
        //endregion

        //region Grain
        tag(CoreTags.Items.FOODS_BREAD).remove(getKey(Items.BREAD));
        tag(CoreTags.Items.FOODS_BUSHELS).replace()
            .add(getFood(Food.WHEAT))
            .add(getFood(Food.OAT))
            .add(getFood(Food.RYE))
            .add(getFood(Food.RICE))
            .add(getFood(Food.BARLEY))
            .add(getFood(Food.MAIZE))
            .add(getKey(SpectrumBlocks.AMARANTH_BUSHEL.get()));
        tag(CoreTags.Items.FOODS_COOKIES)
            .remove(getKey(Items.COOKIE))
            .add(SpectrumItems.MYCEYLON_COOKIE.getKey());
        tag(CoreTags.Items.FOODS_COOKIE_DOUGH)
            .add(getFood(CoreFoods.General.COFFEE_COOKIE_DOUGH))
            .add(getFood(CoreFoods.General.CHERRY_BLOSSOM_COOKIE_DOUGH))
            .add(getFood(CoreFoods.General.HONEY_COOKIE_DOUGH))
            .add(getFood(CoreFoods.General.SWEET_BERRY_COOKIE_DOUGH))
            .add(getFood(CoreFoods.General.MYCEYLON_COOKIE_DOUGH))
            .add(getFood(CoreFoods.General.SYRUP_COOKIE_DOUGH));
        tag(CoreTags.Items.FOODS_CAKE_BASE)
            .add(getFood(CoreFoods.General.CAKE_BASE))
            .add(getFood(CoreFoods.General.CHOCOLATE_CAKE_BASE))
            .add(getFood(CoreFoods.General.HONEY_CAKE_BASE));
        tag(CoreTags.Items.FOODS_DOUGH)
            .remove(AllItems.DOUGH.getKey())
            .remove(getKey(ModItems.WHEAT_DOUGH.get()));
        tag(CoreTags.Items.FOODS_FLOUR)
            .add(getFood(CoreFoods.General.AMARANTH_FLOUR))
            .remove(AllItems.WHEAT_FLOUR.getKey());
        tag(CoreTags.Items.FOODS_RICE)
            .add(getFood(Food.RICE_GRAIN))
            .add(getFood(Food.COOKED_RICE))
            .add(getFood(Food.RICE_FLOUR));
        tag(CoreTags.Items.FOODS_GRAIN).remove(getKey(ModItems.RICE.get()));
        tag(CoreTags.Items.FOODS_MAIZE).add(getFood(Food.MAIZE));

        tag(CoreTags.Items.FOODS_PANCAKES).replace()
            .add(com.phantomwing.rusticdelight.item.ModItems.PANCAKES.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.CHERRY_BLOSSOM_PANCAKES.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.VEGETABLE_PANCAKES.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.CHOCOLATE_PANCAKES.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.PUMPKIN_PANCAKES.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.HONEY_PANCAKES.getKey());
        //endregion

        //region Fruits
        tag(CATagRegister.Items.PLANT_FOODS).addTag(CoreTags.Items.FOODS_FRUIT_BERRIES); //compatibility

        tag(CoreTags.Items.FOODS_FRUIT_CHERRY).replace().add(getFood(Food.CHERRY)); //compatibility
        tag(CoreTags.Items.FOODS_FRUIT_BERRIES_RED).remove(getKey(Items.SWEET_BERRIES)); //compatibility
        tag(CoreTags.Items.FOODS_FRUIT_BERRIES_GLOW).remove(getKey(Items.GLOW_BERRIES)); //compatibility
        tag(CoreTags.Items.FOODS_FRUIT_APPLES).replace()
            .add(getFood(Food.RED_APPLE))
            .add(getFood(Food.GREEN_APPLE));
        tag(CoreTags.Items.FOODS_FRUIT_BERRIES).replace()
            .add(getFood(Food.BLACKBERRY))
            .add(getFood(Food.BLUEBERRY))
            .add(getFood(Food.BUNCHBERRY))
            .add(getFood(Food.ELDERBERRY))
            .add(getFood(Food.CLOUDBERRY))
            .add(getFood(Food.CRANBERRY))
            .add(getFood(Food.RASPBERRY))
            .add(getFood(Food.GOOSEBERRY))
            .add(getFood(Food.STRAWBERRY))
            .add(getFood(Food.SNOWBERRY))
            .add(getFood(Food.WINTERGREEN_BERRY))
            .add(FLItems.NIGHTSHADE_BERRY.key())
            .add(CauponaData.References.Items.WOLFBERRIES.key())
            .add(SpectrumItems.SAWBLADE_HOLLY_BERRY.getKey());
        tag(CoreTags.Items.FOODS_FRUIT)
            .remove(getKey(Items.MELON_SLICE))
            .remove(getKey(Items.APPLE))
            .remove(getKey(Items.GOLDEN_APPLE))
            .remove(getKey(Items.ENCHANTED_GOLDEN_APPLE))
            .remove(getKey(Items.SWEET_BERRIES))
            .remove(getKey(Items.GLOW_BERRIES))
            .remove(AllItems.HONEYED_APPLE.getKey());
        //endregion

        //region Combined Meats
        tag(CoreTags.Items.FOODS_MEATS).replace().addTag(CoreTags.Items.FOODS_COOKED_MEAT).addTag(CoreTags.Items.FOODS_RAW_MEAT);
        tag(CoreTags.Items.FOODS_RABBIT).replace().addTag(CoreTags.Items.FOODS_COOKED_RABBIT).addTag(CoreTags.Items.FOODS_RAW_RABBIT);
        tag(CoreTags.Items.FOODS_RED_MEAT).replace().addTag(CoreTags.Items.FOODS_COOKED_RED_MEAT).addTag(CoreTags.Items.FOODS_RAW_RED_MEAT);
        tag(CoreTags.Items.FOODS_BEEF).replace().addTag(CoreTags.Items.FOODS_COOKED_BEEF).addTag(CoreTags.Items.FOODS_RAW_BEEF);
        tag(CoreTags.Items.FOODS_PORK).replace().addTag(CoreTags.Items.FOODS_COOKED_PORK).addTag(CoreTags.Items.FOODS_RAW_PORK);
        tag(CoreTags.Items.FOODS_MUTTON).replace().addTag(CoreTags.Items.FOODS_COOKED_MUTTON).addTag(CoreTags.Items.FOODS_RAW_MUTTON);
        tag(CoreTags.Items.FOODS_FOWL).replace().addTag(CoreTags.Items.FOODS_COOKED_FOWL).addTag(CoreTags.Items.FOODS_RAW_FOWL);
        tag(CoreTags.Items.FOODS_CHICKEN).replace().addTag(CoreTags.Items.FOODS_COOKED_CHICKEN).addTag(CoreTags.Items.FOODS_RAW_CHICKEN);
        tag(CoreTags.Items.FOODS_FISH).addTag(CoreTags.Items.FOODS_COOKED_FISH).addTag(CoreTags.Items.FOODS_RAW_FISH);
        tag(CoreTags.Items.FOODS_COD).replace().addTag(CoreTags.Items.FOODS_COOKED_COD).addTag(CoreTags.Items.FOODS_RAW_COD);
        tag(CoreTags.Items.FOODS_SALMON).replace().addTag(CoreTags.Items.FOODS_COOKED_SALMON).addTag(CoreTags.Items.FOODS_RAW_SALMON);
        tag(CoreTags.Items.FOODS_SQUID).replace().addTag(CoreTags.Items.FOODS_COOKED_SQUID).addTag(CoreTags.Items.FOODS_RAW_SQUID);
        //endregion

        //region Cooked Meats
        tag(CoreTags.Items.FOODS_COOKED_MEAT).replace()
                .addTag(CoreTags.Items.FOODS_COOKED_RED_MEAT)
                .addTag(CoreTags.Items.FOODS_COOKED_FOWL);

        tag(CoreTags.Items.FOODS_COOKED_RABBIT).replace()
                .add(getFood(Food.COOKED_RABBIT));

        tag(CoreTags.Items.FOODS_COOKED_RED_MEAT).replace()
                .addTag(CoreTags.Items.FOODS_COOKED_MUTTON)
                .addTag(CoreTags.Items.FOODS_COOKED_PORK)
                .addTag(CoreTags.Items.FOODS_COOKED_BEEF)
                .add(getFood(Food.COOKED_HORSE_MEAT))
                .add(getFood(Food.COOKED_BEAR))
                .add(getFood(Food.COOKED_VENISON))
                .add(getFood(Food.COOKED_WOLF))
                .add(getFood(Food.COOKED_HYENA))
                .add(getFood(Food.COOKED_CHEVON))
                .add(getFood(Food.COOKED_GRAN_FELINE))
                .add(getFood(Food.COOKED_TURTLE))
                .add(getFood(Food.COOKED_ARMADILLO))
                .add(getFood(Food.COOKED_CAMELIDAE))
                .add(getFood(Food.COOKED_BISON));

        tag(CoreTags.Items.FOODS_COOKED_BEEF).replace()
                .add(getFood(Food.COOKED_BEEF))
                .add(getKey(ModItems.BEEF_PATTY.get()));

        tag(CoreTags.Items.FOODS_COOKED_PORK).replace()
                .add(getFood(Food.COOKED_PORK))
                .add(getFood(FLFood.COOKED_BACON))
                .add(getKey(ModItems.COOKED_BACON.get()));

        tag(CoreTags.Items.FOODS_COOKED_MUTTON).replace()
                .add(getFood(Food.COOKED_MUTTON))
                .add(getKey(ModItems.COOKED_MUTTON_CHOPS.get()));

        tag(CoreTags.Items.FOODS_COOKED_FOWL).replace()
                .addTag(CoreTags.Items.FOODS_COOKED_CHICKEN)
                .add(getFood(Food.COOKED_PHEASANT))
                .add(getFood(Food.COOKED_TURKEY))
                .add(getFood(Food.COOKED_DUCK))
                .add(getFood(Food.COOKED_GROUSE))
                .add(getFood(Food.COOKED_PEAFOWL));

        tag(CoreTags.Items.FOODS_COOKED_CHICKEN).replace()
                .add(getFood(Food.COOKED_CHICKEN))
                .add(getKey(ModItems.COOKED_CHICKEN_CUTS.get()));

        tag(CoreTags.Items.FOODS_COOKED_FISH).replace()
                .addTag(CoreTags.Items.FOODS_COOKED_COD)
                .addTag(CoreTags.Items.FOODS_COOKED_SALMON)
                .add(getFood(Food.COOKED_BLUEGILL))
                .add(getFood(Food.COOKED_CRAPPIE))
                .add(getFood(Food.COOKED_LAKE_TROUT))
                .add(getFood(Food.COOKED_LARGEMOUTH_BASS))
                .add(getFood(Food.COOKED_SMALLMOUTH_BASS))
                .add(getFood(Food.COOKED_TROPICAL_FISH))
                .add(getFood(Food.COOKED_CALAMARI))
                .add(getFood(Food.COOKED_SHELLFISH))
                .add(getFood(Food.COOKED_ARCTIC_CHAR))
                .add(getFood(Food.COOKED_BURBOT))
                .add(getFood(Food.COOKED_MUKSUN))
                .add(getFood(Food.COOKED_NORTHERN_PIKE))
                .add(getFood(Food.COOKED_RED_PIRANHA))
                .add(getFood(Food.COOKED_SPOTTED_GUDGEON))
                .add(getFood(Food.COOKED_PACU))
                .add(getFood(Food.COOKED_TILAPIA))
                .add(getFood(Food.COOKED_PEACOCK_BASS))
                .add(getKey(ModItems.COOKED_COD_SLICE.get()))
                .add(getKey(ModItems.COOKED_SALMON_SLICE.get()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.COOKED_CALAMARI.get()))
                .add(getKey(com.phantomwing.rusticdelight.item.ModItems.COOKED_CALAMARI_SLICE.get()));

        tag(CoreTags.Items.FOODS_COOKED_COD).replace()
                .add(getFood(Food.COOKED_COD));

        tag(CoreTags.Items.FOODS_COOKED_SALMON).replace()
                .add(getFood(Food.COOKED_SALMON));

        tag(CoreTags.Items.FOODS_COOKED_SQUID).replace()
                .add(getFood(Food.COOKED_CALAMARI))
                .add(com.phantomwing.rusticdelight.item.ModItems.COOKED_CALAMARI_SLICE.getKey());
        //endregion

        //region Raw Meats
        tag(CoreTags.Items.FOODS_RAW_MEAT)
            .addTag(CoreTags.Items.FOODS_RAW_RED_MEAT)
            .addTag(CoreTags.Items.FOODS_RAW_FOWL)
            .remove(getKey(Items.BEEF))
            .remove(getKey(Items.CHICKEN))
            .remove(getKey(Items.MUTTON))
            .remove(getKey(Items.PORKCHOP))
            .remove(getKey(Items.RABBIT));

        tag(CoreTags.Items.FOODS_RAW_RABBIT).replace()
            .add(getFood(Food.RABBIT));

        tag(CoreTags.Items.FOODS_RAW_RED_MEAT).replace()
            .addTag(CoreTags.Items.FOODS_RAW_MUTTON)
            .addTag(CoreTags.Items.FOODS_RAW_PORK)
            .addTag(CoreTags.Items.FOODS_RAW_BEEF)
            .add(getFood(Food.HORSE_MEAT))
            .add(getFood(Food.BEAR))
            .add(getFood(Food.VENISON))
            .add(getFood(Food.WOLF))
            .add(getFood(Food.HYENA))
            .add(getFood(Food.CHEVON))
            .add(getFood(Food.GRAN_FELINE))
            .add(getFood(Food.TURTLE))
            .add(getFood(Food.ARMADILLO))
            .add(getFood(Food.CAMELIDAE))
            .add(getFood(Food.BISON));

        tag(CoreTags.Items.FOODS_RAW_BEEF).replace()
            .add(getFood(Food.BEEF))
            .add(getKey(ModItems.MINCED_BEEF.get()));

        tag(CoreTags.Items.FOODS_RAW_PORK).replace()
            .add(getFood(Food.PORK))
            .add(getFood(FLFood.BACON))
            .add(getKey(ModItems.BACON.get()));

        tag(CoreTags.Items.FOODS_RAW_MUTTON).replace()
            .add(getFood(Food.MUTTON))
            .add(getKey(ModItems.MUTTON_CHOPS.get()));

        tag(CoreTags.Items.FOODS_RAW_FOWL).replace()
            .addTag(CoreTags.Items.FOODS_CHICKEN)
            .add(getFood(Food.PHEASANT))
            .add(getFood(Food.TURKEY))
            .add(getFood(Food.DUCK))
            .add(getFood(Food.GROUSE))
            .add(getFood(Food.PEAFOWL));

        tag(CoreTags.Items.FOODS_RAW_CHICKEN).replace()
            .add(getFood(Food.CHICKEN))
            .add(getKey(ModItems.CHICKEN_CUTS.get()));

        tag(CoreTags.Items.FOODS_RAW_FISH).replace()
            .addTag(CoreTags.Items.FOODS_COD)
            .addTag(CoreTags.Items.FOODS_SALMON)
            .add(getFood(Food.BLUEGILL))
            .add(getFood(Food.CRAPPIE))
            .add(getFood(Food.LAKE_TROUT))
            .add(getFood(Food.LARGEMOUTH_BASS))
            .add(getFood(Food.SMALLMOUTH_BASS))
            .add(getFood(Food.TROPICAL_FISH))
            .add(getFood(Food.CALAMARI))
            .add(getFood(Food.SHELLFISH))
            .add(getFood(Food.ARCTIC_CHAR))
            .add(getFood(Food.BURBOT))
            .add(getFood(Food.MUKSUN))
            .add(getFood(Food.NORTHERN_PIKE))
            .add(getFood(Food.RED_PIRANHA))
            .add(getFood(Food.SPOTTED_GUDGEON))
            .add(getFood(Food.PACU))
            .add(getFood(Food.TILAPIA))
            .add(getFood(Food.PEACOCK_BASS))
            .add(getKey(ModItems.COD_SLICE.get()))
            .add(getKey(ModItems.SALMON_SLICE.get()))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.CALAMARI.get()))
            .add(getKey(com.phantomwing.rusticdelight.item.ModItems.CALAMARI_SLICE.get()))
            .add(SpectrumItems.KOI.getKey())
            .add(SpectrumItems.CRAWFISH.getKey());

        tag(CoreTags.Items.FOODS_RAW_COD).replace()
            .add(getFood(Food.COD));

        tag(CoreTags.Items.FOODS_RAW_SALMON).replace()
            .add(getFood(Food.SALMON));

        tag(CoreTags.Items.FOODS_RAW_SQUID).replace()
            .add(getFood(Food.CALAMARI))
            .add(com.phantomwing.rusticdelight.item.ModItems.CALAMARI_SLICE.getKey());
        //endregion

        //region Internal
        tag(CoreTags.Items.HEATABLE_FOODS)
            .add(CoreSimpleItems.HALLOUMI.getKey())
            .add(SpectrumItems.LIZARD_MEAT.getKey())
            .add(getFood(Food.MAIZE))
            .add(getFood(Food.RED_BELL_PEPPER))
            .add(getFood(Food.GREEN_BELL_PEPPER))
            .add(getFood(Food.YELLOW_BELL_PEPPER))
            .add(com.phantomwing.rusticdelight.item.ModItems.COFFEE_BEANS.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_RED.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_GREEN.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_YELLOW.getKey())
            .addTag(CoreTags.Items.FOODS_COOKIE_DOUGH)
            .addTag(CoreTags.Items.FOODS_CAKE_BASE);

        for (CoreFoods.Spectrum foodType : CoreFoods.Spectrum.values())
        {
            tag(CoreTags.Items.HEATABLE_FOODS).add(getFood(foodType));
        }

        tag(CoreTags.Items.BASIC_FOODS)
            .add(getFood(CoreFoods.Spectrum.RAW_SCONE))
            .add(getFood(CoreFoods.Spectrum.RAW_LUCKY_ROLL))
            .add(getFood(CoreFoods.Spectrum.RAW_HONEY_PASTRY))
            .add(getFood(CoreFoods.Spectrum.RAW_JARAMEL_TART))
            .add(getFood(CoreFoods.Spectrum.RAW_SALTED_JARAMEL_TART))
            .add(getFood(CoreFoods.Spectrum.RAW_ASHEN_TART))
            .add(getFood(CoreFoods.Spectrum.RAW_WEEPING_TART))
            .add(getFood(CoreFoods.Spectrum.RAW_WHISPY_TART))
            .add(getFood(CoreFoods.Spectrum.RAW_PUFF_TART))
            .add(getFood(CoreFoods.Spectrum.RAW_JARAMEL_TRIFLE))
            .add(getFood(CoreFoods.Spectrum.RAW_SALTED_JARAMEL_TRIFLE))
            .add(getFood(CoreFoods.Spectrum.RAW_MONSTER_TRIFLE))
            .add(getFood(CoreFoods.Spectrum.RAW_DEMON_TRIFLE))
            .add(getFood(CoreFoods.Spectrum.RAW_MYCEYLON_APPLE_PIE))
            .add(getFood(CoreFoods.Spectrum.RAW_MYCEYLON_PUMPKIN_PIE))
            //dynamic foods
            .add(getFood(CoreFoods.Spectrum.RAW_TRIPLE_MEAT_POT_PIE))
            .add(SpectrumItems.BODACIOUS_BERRY_BAR.getKey())
            .add(SpectrumItems.TRIPLE_MEAT_POT_PIE.getKey())
            .add(SpectrumItems.TRIPLE_MEAT_POT_STEW.getKey())
            .add(SpectrumItems.DRAGONBONE_BROTH.getKey())
            .add(SpectrumItems.BAGNUN.getKey())
            .add(SpectrumItems.BANYASH.getKey())
            .add(SpectrumItems.BERLINER.getKey())
            .add(SpectrumItems.CHAUVE_SOURIS_AU_VIN.getKey())
            .add(SpectrumItems.CRAWFISH_COCKTAIL.getKey())
            .add(SpectrumItems.FISHCAKE.getKey())
            .add(SpectrumItems.HARE_ROAST.getKey())
            .add(SpectrumItems.MEATLOAF.getKey())
            .add(SpectrumItems.MEATLOAF_SANDWICH.getKey())
            .add(SpectrumItems.MELLOW_SHALLOT_SOUP.getKey())
            .add(SpectrumItems.PEACHES_FLAMBE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.CALAMARI_ROLL.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.CHERRY_BLOSSOM_ROLL.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.COFFEE_BRAISED_BEEF.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.FRUIT_BEIGNET.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.SYRUP_SANDWICH.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.STUFFED_BELL_PEPPER_GREEN.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.STUFFED_BELL_PEPPER_RED.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.STUFFED_BELL_PEPPER_YELLOW.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.CHERRY_BLOSSOM_CHEESECAKE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.CHERRY_BLOSSOM_CHEESECAKE_SLICE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.SYRUP_CHEESECAKE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.SYRUP_CHEESECAKE_SLICE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.CHOCOLATE_COFFEE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.COFFEE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.DARK_COFFEE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.HONEY_COFFEE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.MILK_COFFEE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.SYRUP_COFFEE.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_MUSHROOMS.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_DUMPLINGS.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_DOUGH.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_CALAMARI.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.FRIED_CHICKEN.getKey())
            .add(com.phantomwing.rusticdelight.item.ModItems.SPRING_ROLLS.getKey());
        //endregion
    }

    private void generateMisc()
    {
        tag(CoreTags.Items.CLOTH)
            .add(TFCItems.BURLAP_CLOTH.key())
            .add(TFCItems.SILK_CLOTH.key())
            .add(TFCItems.WOOL_CLOTH.key());

        tag(Tags.Items.HIDDEN_FROM_RECIPE_VIEWERS)
            .add(CoreItems.ORES.get(CoreOres.ANTHRACITE).getKey());

        tag(AllTags.AllItemTags.PULPIFIABLE.tag)
            .addTag(ItemTags.SAPLINGS)
            .addTag(TFCTags.Items.COMPOST_GREENS);

        tag(CoreTags.Items.MAP_ATLAS_STICKY_CRAFTING_ITEMS).replace().add(TFCItems.GLUE.key());

        tag(TFCTags.Items.PIT_KILN_LOGS).add(getKey(TFCBlocks.PEAT.get()));
        tag(TFCTags.Items.BLAST_FURNACE_FUEL).add(SpectrumItems.PURE_COAL.getKey());
        tag(TFCTags.Items.FLUXSTONE).add(getKey(Items.NAUTILUS_SHELL));
        tag(TFCTags.Items.FORGE_FUEL)
            .add(CoreItems.SIMPLE_ITEMS.get(CoreSimpleItems.DRY_OLIVE_POMACE).getKey())
            .add(SpectrumItems.PURE_COAL.getKey());

        tag(TFCTags.Items.SWEETENERS)
            .add(com.phantomwing.rusticdelight.item.ModItems.SYRUP.getKey())
            .add(SpectrumItems.JARAMEL.getKey());

        tag(TFCTags.Items.COMPOST_GREENS_MEDIUM)
            .add(getKey(MidoriModule.moss_paste))
            .add(getKey(CauponaData.References.Items.WOLFBERRY_LEAVES.value()));

        for (CoreRocks rockType : CoreRocks.values())
        {
            tag(TFCTags.Items.STONES_LOOSE_CATEGORY.get(rockType.category()))
                .add(getKey(rockType.getBlock(Rock.BlockType.LOOSE).get()))
                .add(getKey(rockType.getBlock(Rock.BlockType.MOSSY_LOOSE).get()));
        }

        tag(SpectrumItemTags.SHOOTING_STAR_HARDENER).replace()
            .addTag(CoreTags.Items.GEMS);

        for (Metal metalType : Metal.values())
        {
            if (metalType.allParts())
            {
                tag(ItemTags.BEACON_PAYMENT_ITEMS).replace()
                    .add(TFCItems.METAL_ITEMS.get(metalType).get(Metal.ItemType.INGOT).key());
            }
        }

        tag(ItemTags.SOUL_FIRE_BASE_BLOCKS)
            .add(getKey(Blocks.BLUE_ICE))
            .add(getKey(SpectrumBlocks.FROSTBITE_CRYSTAL.get()));

        tag(ItemTags.PARROT_FOOD)
            .addTag(Tags.Items.SEEDS);

        tag(ItemTags.FOX_FOOD)
            .addTag(CoreTags.Items.FOODS_FRUIT_BERRIES);

        tag(ItemTags.MEAT).replace()
            .addTag(CoreTags.Items.FOODS_MEATS);

        tag(ItemTags.FISHES).replace()
            .addTag(CoreTags.Items.FOODS_FISH);

        for (Wood woodType : Wood.values())
        {
            tag(CoreTags.Items.BLADED_AXLES)
                .add(getKey(TFCBlocks.WOODS.get(woodType).get(Wood.BlockType.BLADED_AXLE).get()));
        }

        for (AFCWood woodType : AFCWood.values())
        {
            tag(CoreTags.Items.BLADED_AXLES)
                .add(getKey(AFCBlocks.WOODS.get(woodType).get(Wood.BlockType.BLADED_AXLE).get()));
        }

        for (Metal metalType : Metal.values())
        {
            if (metalType.allParts())
            {
                for (Wood woodType : Wood.values())
                {
                    tag(CoreTags.Items.HANGING_SIGNS.get(metalType))
                        .add(getKey(TFCBlocks.WALL_HANGING_SIGNS.get(woodType).get(metalType).get()));
                }

                for (AFCWood woodType : AFCWood.values())
                {
                    tag(CoreTags.Items.HANGING_SIGNS.get(metalType))
                        .add(getKey(AFCBlocks.WALL_HANGING_SIGNS.get(woodType).get(metalType).get()));
                }
            }
        }

        for (Ore oreType : Ore.values())
        {
            if (oreType.hasPowder() && oreType.isGraded())
            {
                tag(CoreTags.Items.METAL_ORE_POWDERS)
                    .add(TFCItems.ORE_POWDERS.get(oreType).key());
            }
        }

        //region Upright On Belt
        for (FarmersDelightData.Meals food : FarmersDelightData.Meals.values())
        {
            if (food.isUpright())
            {
                tag(AllTags.AllItemTags.UPRIGHT_ON_BELT.tag).add(food.getKey());
            }
        }

        for (FarmersDelightData.Foods food : FarmersDelightData.Foods.values())
        {
            if (food.isUpright())
            {
                tag(AllTags.AllItemTags.UPRIGHT_ON_BELT.tag).add(food.getKey());
            }
        }

        for (RusticDelightData.Meals food : RusticDelightData.Meals.values())
        {
            if (food.isUpright())
            {
                tag(AllTags.AllItemTags.UPRIGHT_ON_BELT.tag).add(food.getKey());
            }
        }

        tag(AllTags.AllItemTags.UPRIGHT_ON_BELT.tag)
            .add(getKey(BottledCloudModule.bottled_cloud))
            .add(getKey(Items.GLASS_BOTTLE))
            .add(getKey(Items.EXPERIENCE_BOTTLE))
            .add(SpectrumItems.BOTTLE_OF_FADING.getKey())
            .add(SpectrumItems.BOTTLE_OF_FAILING.getKey())
            .add(SpectrumItems.BOTTLE_OF_RUIN.getKey())
            .add(SpectrumItems.BOTTLE_OF_FORFEITURE.getKey())
            .add(SpectrumItems.BOTTLE_OF_DECAY_AWAY.getKey())
            .add(TFCItems.VOLCANIC_GLASS_BOTTLE.key())
            .add(TFCItems.SILICA_GLASS_BOTTLE.key())
            .add(TFCItems.HEMATITIC_GLASS_BOTTLE.key())
            .add(TFCItems.OLIVINE_GLASS_BOTTLE.key())
            .add(TFCItems.JUG.key())
            .add(TFCItems.BLUE_STEEL_BUCKET.key())
            .add(TFCItems.RED_STEEL_BUCKET.key())
            .add(TFCItems.WOODEN_BUCKET.key())
            .add(getKey(TFCBlocks.CAKE.asItem()))
            .add(getFood(FLFood.VANILLA_ICE_CREAM))
            .add(getFood(FLFood.STRAWBERRY_ICE_CREAM))
            .add(getFood(FLFood.CHOCOLATE_ICE_CREAM))
            .add(getFood(FLFood.COOKIE_DOUGH_ICE_CREAM))
            .add(getFood(FLFood.BANANA_SPLIT))
            .add(getFood(FLFood.COOKED_PIE))
            .add(getFood(FLFood.COOKED_PIZZA))
            .add(FLItems.HONEY_JAR.key())
            .add(FLItems.COMPOST_JAR.key())
            .add(FLItems.ROTTEN_COMPOST_JAR.key())
            .add(FLItems.GUANO_JAR.key())
            .add(FLItems.WATERING_CAN.key())
            .add(FLItems.EMPTY_JAR_WITH_STAINLESS_STEEL_LID.key())
            .add(FLItems.WINE_GLASS.key())
            .add(FLItems.EMPTY_HEMATITIC_WINE_BOTTLE.key())
            .add(FLItems.EMPTY_VOLCANIC_WINE_BOTTLE.key())
            .add(FLItems.EMPTY_OLIVINE_WINE_BOTTLE.key())
            .add(FLItems.HEMATITIC_WINE_BOTTLE.key())
            .add(FLItems.VOLCANIC_WINE_BOTTLE.key())
            .add(FLItems.OLIVINE_WINE_BOTTLE.key());
        //endregion
    }

    private void generateMultiblock()
    {
        addMultiBlockOre(TFCOres.NATIVE_COPPER, List.of(Rock.ANDESITE, Rock.BASALT, Rock.RHYOLITE, Rock.DACITE, CoreRocks.PHONOLITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(TFCOres.MALACHITE, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.DOLOMITE, Rock.MARBLE));
        addMultiBlockOre(TFCOres.TETRAHEDRITE, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, Rock.QUARTZITE, Rock.SCHIST, Rock.PHYLLITE, CoreRocks.BLUESCHIST, CoreRocks.SERPENTINE));

        addMultiBlockOre(CoreOres.GALENA, List.of(Rock.LIMESTONE, Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, CoreRocks.BLUESCHIST, CoreRocks.PERIDOTITE, CoreRocks.PHONOLITE, CoreRocks.KOMATIITE));

        addMultiBlockOre(TFCOres.NATIVE_GOLD, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, CoreRocks.PERIDOTITE, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE));
        addMultiBlockOre(TFCOres.NATIVE_SILVER, List.of(Rock.GRANITE, Rock.DIORITE, Rock.SCHIST, Rock.GNEISS, CoreRocks.PERIDOTITE, CoreRocks.KOMATIITE));

        addMultiBlockOre(TFCOres.CASSITERITE, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, CoreRocks.PERIDOTITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(TFCOres.GARNIERITE, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, CoreRocks.PERIDOTITE));

        addMultiBlockOre(TFCOres.HEMATITE, List.of(Rock.ANDESITE, Rock.BASALT, Rock.RHYOLITE, Rock.DACITE, CoreRocks.PHONOLITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(TFCOres.MAGNETITE, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));
        addMultiBlockOre(TFCOres.LIMONITE, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));

        addMultiBlockOre(TFCOres.BISMUTHINITE, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE));
        addMultiBlockOre(TFCOres.SPHALERITE, List.of(Rock.GRANITE, Rock.DIORITE, Rock.GABBRO, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE, CoreRocks.KOMATIITE, CoreRocks.BLUESCHIST, CoreRocks.PERIDOTITE));

        addMultiBlockOre(TFCOres.LIGNITE, TFCBlocks.LIGNITE.get());
        addMultiBlockOre(TFCOres.BITUMINOUS_COAL, TFCBlocks.BITUMINOUS_COAL.get());
        addMultiBlockOre(CoreOres.ANTHRACITE, CoreBlocks.BASIC_ORES.get(CoreOres.ANTHRACITE).get());

        addMultiBlockOre(CoreOres.BAUXITE, CoreBlocks.BASIC_ORES.get(CoreOres.BAUXITE).get());
        addMultiBlockOre(CoreOres.METEORIC_IRON, CoreBlocks.BASIC_ORES.get(CoreOres.METEORIC_IRON).get());
        addMultiBlockOre(CoreOres.QUARTZ, CoreBlocks.BASIC_ORES.get(CoreOres.QUARTZ).get());

        addMultiBlockOre(TFCOres.SULFUR, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, Rock.QUARTZITE, Rock.SCHIST, Rock.PHYLLITE, CoreRocks.BLUESCHIST, CoreRocks.SERPENTINE));
        addMultiBlockOre(TFCOres.SALTPETER, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));
        addMultiBlockOre(TFCOres.SYLVITE, List.of(Rock.CHERT, Rock.CLAYSTONE, Rock.SHALE, CoreRocks.ARKOSE, CoreRocks.SANDSTONE, CoreRocks.RED_SANDSTONE, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE));
        addMultiBlockOre(TFCOres.BORAX, List.of(Rock.CHERT, Rock.CLAYSTONE, Rock.SHALE, CoreRocks.ARKOSE, CoreRocks.SANDSTONE, CoreRocks.RED_SANDSTONE, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE));
        addMultiBlockOre(TFCOres.HALITE, TFCBlocks.HALITE.get());

        addMultiBlockOre(TFCOres.CINNABAR, List.of(Rock.GNEISS, Rock.SCHIST, Rock.PHYLLITE, Rock.QUARTZITE, CoreRocks.SERPENTINE, CoreRocks.BLUESCHIST));
        addMultiBlockOre(TFCOres.CRYOLITE, List.of(Rock.GRANITE, Rock.DIORITE, CoreRocks.BLUESCHIST, CoreRocks.PERIDOTITE));
        addMultiBlockOre(TFCOres.GRAPHITE, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, Rock.QUARTZITE, Rock.SCHIST, CoreRocks.BLUESCHIST, CoreRocks.SERPENTINE));

        addMultiBlockOre(TFCOres.GYPSUM, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));

        addMultiBlockOre(TFCOres.DIAMOND, List.of(Rock.GABBRO));
        addMultiBlockOre(TFCOres.AMETHYST, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE, Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, Rock.QUARTZITE));
        addMultiBlockOre(TFCOres.TOPAZ, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, CoreRocks.SERPENTINE, Rock.GRANITE, Rock.GABBRO, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(TFCOres.PYRITE, List.of(Rock.GRANITE, Rock.GABBRO, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(TFCOres.EMERALD, List.of(Rock.GRANITE, Rock.GABBRO, Rock.DIORITE, CoreRocks.PERIDOTITE));
        addMultiBlockOre(TFCOres.RUBY, List.of(Rock.GNEISS, Rock.SCHIST));
        addMultiBlockOre(TFCOres.SAPPHIRE, List.of(Rock.MARBLE, Rock.SCHIST, Rock.GNEISS, CoreRocks.SERPENTINE, Rock.GRANITE, Rock.GABBRO, Rock.BASALT, Rock.RHYOLITE, Rock.ANDESITE, CoreRocks.KOMATIITE));
        addMultiBlockOre(TFCOres.LAPIS_LAZULI, List.of(Rock.LIMESTONE, Rock.MARBLE, CoreRocks.ARKOSE, CoreRocks.SANDSTONE, CoreRocks.RED_SANDSTONE));
        addMultiBlockOre(TFCOres.OPAL, List.of(Rock.LIMESTONE, Rock.CHALK, Rock.CHERT, Rock.TUFF, Rock.CLAYSTONE, Rock.CONGLOMERATE, Rock.DOLOMITE, CoreRocks.ARGILLITE, CoreRocks.BRECCIA, CoreRocks.ARGILLITE, CoreRocks.TRAVERTINE, CoreRocks.SANDSTONE));

    }

    // For the cases where the ONLY modification is entry removal.
    private void generateTagEntryRemovals()
    {
        tag(TFCTags.Items.TOOLS_KNIFE)
            .remove(getKey(ModItems.NETHERITE_KNIFE.get()))
            .remove(getKey(ModItems.DIAMOND_KNIFE.get()))
            .remove(getKey(ModItems.GOLDEN_KNIFE.get()))
            .remove(getKey(ModItems.IRON_KNIFE.get()))
            .remove(getKey(ModItems.FLINT_KNIFE.get()));

        tag(Tags.Items.INGOTS)
            .remove(getKey(Items.GOLD_INGOT))
            .remove(getKey(Items.IRON_INGOT))
            .remove(getKey(Items.COPPER_INGOT))
            .remove(AllItems.BRASS_INGOT.getKey())
            .remove(AllItems.ZINC_INGOT.getKey())
            .remove(AllItems.ANDESITE_ALLOY.getKey());

        tag(Tags.Items.STONES)
            .remove(getKey(APBlocks.MYONITE.get()))
            .remove(getKey(Blocks.DIORITE))
            .remove(getKey(Blocks.ANDESITE))
            .remove(getKey(Blocks.GRANITE))
            .remove(getKey(Blocks.TUFF))
            .remove(getKey(SpectrumBlocks.SHALE_CLAY.get()))
            .remove(getKey(SpectrumBlocks.PYRITE.get()))
            .remove(Quark.asResource("myalite"))
            .remove(Quark.asResource("permafrost"));

        tag(Tags.Items.SANDS)
            .remove(getKey(Blocks.SAND.asItem()))
            .remove(getKey(Blocks.RED_SAND.asItem()));

        tag(TFCTags.Items.MUD_BRICKS).remove(getKey(Blocks.MUD_BRICKS));
        tag(TFCTags.Items.MUD).remove(getKey(Blocks.MUD));
        tag(TFCTags.Items.DIRT).remove(getKey(Blocks.DIRT));

        tag(ItemTags.TRIM_MATERIALS)
            .remove(getKey(Items.IRON_INGOT))
            .remove(getKey(Items.GOLD_INGOT))
            .remove(getKey(Items.COPPER_INGOT))
            .remove(getKey(Items.LAPIS_LAZULI))
            .remove(getKey(Items.DIAMOND))
            .remove(getKey(Items.EMERALD));

        tag(ItemTags.TALL_FLOWERS)
            .remove(getKey(Blocks.LILAC))
            .remove(getKey(Blocks.PEONY))
            .remove(getKey(Blocks.ROSE_BUSH))
            .remove(getKey(Blocks.SUNFLOWER))
            .remove(getKey(ModBlocks.WILD_RICE.get()));

        tag(ItemTags.SMALL_FLOWERS)
            .remove(getKey(ModBlocks.WILD_BEETROOTS.get()))
            .remove(getKey(ModBlocks.WILD_CABBAGES.get()))
            .remove(getKey(ModBlocks.WILD_CARROTS.get()))
            .remove(getKey(ModBlocks.WILD_ONIONS.get()))
            .remove(getKey(ModBlocks.WILD_POTATOES.get()))
            .remove(getKey(ModBlocks.WILD_TOMATOES.get()))
            .remove(getKey(Blocks.ALLIUM))
            .remove(getKey(Blocks.AZURE_BLUET))
            .remove(getKey(Blocks.BLUE_ORCHID))
            .remove(getKey(Blocks.CORNFLOWER))
            .remove(getKey(Blocks.DANDELION))
            .remove(getKey(Blocks.WHITE_TULIP))
            .remove(getKey(Blocks.RED_TULIP))
            .remove(getKey(Blocks.PINK_TULIP))
            .remove(getKey(Blocks.ORANGE_TULIP))
            .remove(getKey(Blocks.POPPY))
            .remove(getKey(Blocks.LILY_OF_THE_VALLEY))
            .remove(getKey(Blocks.OXEYE_DAISY))
            .remove(getKey(com.phantomwing.rusticdelight.block.ModBlocks.WILD_COFFEE.get()))
            .remove(getKey(com.phantomwing.rusticdelight.block.ModBlocks.WILD_COTTON.get()))
            .remove(getKey(com.phantomwing.rusticdelight.block.ModBlocks.WILD_BELL_PEPPERS.get()))
            .remove(getKey(SpectrumBlocks.AMARANTH_BUSHEL.get()));

        tag(ItemTags.SAPLINGS)
            .remove(getKey(Blocks.OAK_SAPLING))
            .remove(getKey(Blocks.DARK_OAK_SAPLING))
            .remove(getKey(Blocks.BIRCH_SAPLING))
            .remove(getKey(Blocks.ACACIA_SAPLING))
            .remove(getKey(Blocks.JUNGLE_SAPLING))
            .remove(getKey(Blocks.SPRUCE_SAPLING))
            .remove(getKey(Blocks.CHERRY_SAPLING))
            .remove(getKey(Blocks.MANGROVE_PROPAGULE))
            .remove(getKey(Blocks.AZALEA))
            .remove(getKey(Blocks.FLOWERING_AZALEA))
            .remove(getKey(APBlocks.TWISTED_SAPLING.get()))
            .remove(getKey(CauponaData.References.Blocks.WALNUT_SAPLING.value()))
            .remove(getKey(CauponaData.References.Blocks.FIG_SAPLING.value()))
            .remove(getKey(CauponaData.References.Blocks.WOLFBERRY_SAPLING.value()))
            .remove(getKey(AncientWoodModule.ancient_sapling));

        for (BlossomTreesModule.BlossomTree blossomTree : BlossomTreesModule.blossomTrees)
        {
            tag(ItemTags.SAPLINGS).remove(getKey(blossomTree.sapling));
        }

        tag(ItemTags.SAND)
            .remove(getKey(Blocks.SAND))
            .remove(getKey(Blocks.SUSPICIOUS_SAND))
            .remove(getKey(Blocks.RED_SAND));


        tag(ItemTags.PLANKS)
            .remove(getKey(Blocks.OAK_PLANKS))
            .remove(getKey(Blocks.DARK_OAK_PLANKS))
            .remove(getKey(Blocks.BIRCH_PLANKS))
            .remove(getKey(Blocks.JUNGLE_PLANKS))
            .remove(getKey(Blocks.SPRUCE_PLANKS))
            .remove(getKey(Blocks.ACACIA_PLANKS))
            .remove(getKey(Blocks.BAMBOO_PLANKS))
            .remove(getKey(Blocks.WARPED_PLANKS))
            .remove(getKey(Blocks.CRIMSON_PLANKS))
            .remove(getKey(Blocks.CHERRY_PLANKS))
            .remove(getKey(CauponaData.References.Blocks.WALNUT_PLANKS.value()))
            .remove(getKey(BlossomTreesModule.woodSet.log))
            .remove(getKey(AzaleaWoodModule.woodSet.log))
            .remove(getKey(AncientWoodModule.woodSet.log));

        for (Block block : VerticalPlanksModule.blocks)
        {
            tag(ItemTags.PLANKS).remove(getKey(block));
        }

        tag(ItemTags.FLOWERS)
            .remove(getKey(Blocks.CHERRY_LEAVES))
            .remove(getKey(Blocks.FLOWERING_AZALEA))
            .remove(getKey(Blocks.FLOWERING_AZALEA_LEAVES))
            .remove(getKey(Blocks.MANGROVE_PROPAGULE))
            .remove(getKey(Blocks.PINK_PETALS));

        tag(ItemTags.DIRT)
            .remove(getKey(Blocks.DIRT))
            .remove(getKey(Blocks.GRASS_BLOCK))
            .remove(getKey(Blocks.COARSE_DIRT))
            .remove(getKey(Blocks.ROOTED_DIRT))
            .remove(getKey(Blocks.PODZOL))
            .remove(getKey(Blocks.MYCELIUM))
            .remove(getKey(Blocks.MUD))
            .remove(getKey(Blocks.MUDDY_MANGROVE_ROOTS))
            .remove(getKey(Blocks.MOSS_BLOCK))
            .remove(SpectrumBlocks.SLUSH.getId())
            .remove(SpectrumBlocks.OVERGROWN_SLUSH.getId());

        tag(ItemTags.LOGS)
            .remove(getKey(Blocks.OAK_LOG))
            .remove(getKey(Blocks.DARK_OAK_LOG))
            .remove(getKey(Blocks.BIRCH_LOG))
            .remove(getKey(Blocks.JUNGLE_LOG))
            .remove(getKey(Blocks.SPRUCE_LOG))
            .remove(getKey(Blocks.ACACIA_LOG))
            .remove(getKey(Blocks.BAMBOO_BLOCK))
            .remove(getKey(Blocks.WARPED_STEM))
            .remove(getKey(Blocks.CRIMSON_STEM))
            .remove(getKey(Blocks.CHERRY_LOG))
            .remove(getKey(Blocks.STRIPPED_OAK_LOG))
            .remove(getKey(Blocks.STRIPPED_DARK_OAK_LOG))
            .remove(getKey(Blocks.STRIPPED_BIRCH_LOG))
            .remove(getKey(Blocks.STRIPPED_JUNGLE_LOG))
            .remove(getKey(Blocks.STRIPPED_SPRUCE_LOG))
            .remove(getKey(Blocks.STRIPPED_ACACIA_LOG))
            .remove(getKey(Blocks.STRIPPED_BAMBOO_BLOCK))
            .remove(getKey(Blocks.STRIPPED_WARPED_STEM))
            .remove(getKey(Blocks.STRIPPED_CRIMSON_STEM))
            .remove(getKey(Blocks.STRIPPED_CHERRY_LOG))
            .remove(getKey(Blocks.OAK_WOOD))
            .remove(getKey(Blocks.DARK_OAK_WOOD))
            .remove(getKey(Blocks.BIRCH_WOOD))
            .remove(getKey(Blocks.JUNGLE_WOOD))
            .remove(getKey(Blocks.SPRUCE_WOOD))
            .remove(getKey(Blocks.ACACIA_WOOD))
            .remove(getKey(Blocks.WARPED_HYPHAE))
            .remove(getKey(Blocks.CRIMSON_HYPHAE))
            .remove(getKey(Blocks.CHERRY_WOOD))
            .remove(getKey(Blocks.STRIPPED_OAK_WOOD))
            .remove(getKey(Blocks.STRIPPED_DARK_OAK_WOOD))
            .remove(getKey(Blocks.STRIPPED_BIRCH_WOOD))
            .remove(getKey(Blocks.STRIPPED_JUNGLE_WOOD))
            .remove(getKey(Blocks.STRIPPED_SPRUCE_WOOD))
            .remove(getKey(Blocks.STRIPPED_ACACIA_WOOD))
            .remove(getKey(Blocks.STRIPPED_WARPED_HYPHAE))
            .remove(getKey(Blocks.STRIPPED_CRIMSON_HYPHAE))
            .remove(getKey(Blocks.STRIPPED_CHERRY_WOOD))
            .remove(getKey(BlossomTreesModule.woodSet.log))
            .remove(getKey(AzaleaWoodModule.woodSet.log))
            .remove(getKey(AncientWoodModule.woodSet.log))
            .remove(getKey(BlossomTreesModule.woodSet.strippedLog))
            .remove(getKey(AzaleaWoodModule.woodSet.strippedLog))
            .remove(getKey(AncientWoodModule.woodSet.strippedLog))
            .remove(getKey(BlossomTreesModule.woodSet.wood))
            .remove(getKey(AzaleaWoodModule.woodSet.wood))
            .remove(getKey(AncientWoodModule.woodSet.wood))
            .remove(getKey(BlossomTreesModule.woodSet.strippedWood))
            .remove(getKey(AzaleaWoodModule.woodSet.strippedWood))
            .remove(getKey(AncientWoodModule.woodSet.strippedWood))
            .remove(getKey(CauponaData.References.Blocks.FIG_LOG.value()))
            .remove(getKey(CauponaData.References.Blocks.WOLFBERRY_LOG.value()))
            .remove(getKey(CauponaData.References.Blocks.WALNUT_LOG.value()))
            .remove(getKey(CauponaData.References.Blocks.STRIPPED_WALNUT_LOG.value()))
            .remove(getKey(CauponaData.References.Blocks.WALNUT_WOOD.value()))
            .remove(getKey(CauponaData.References.Blocks.STRIPPED_WALNUT_WOOD.value()))
            .remove(getKey(APBlocks.TWISTED_LOG.get()))
            .remove(getKey(APBlocks.TWISTED_WOOD.get()))
            .remove(getKey(APBlocks.STRIPPED_TWISTED_LOG.get()))
            .remove(getKey(APBlocks.STRIPPED_TWISTED_WOOD.get()));

        tag(CoreTags.Items.FOODS_VEGETABLE)
            .remove(getKey(ModItems.ONION.get()))
            .remove(getKey(ModItems.TOMATO.get()))
            .remove(getKey(ModItems.CABBAGE.get()))
            .remove(getKey(ModItems.CABBAGE_LEAF.get()))
            .remove(getKey(ModItems.PUMPKIN_SLICE.get()))
            .remove(getKey(Items.POTATO))
            .remove(getKey(Items.CARROT))
            .remove(getKey(Items.BEETROOT))
            .remove(getKey(Items.GOLDEN_CARROT))
            .remove(SpectrumItems.ENCHANTED_GOLDEN_CARROT.getKey())
            .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.POTATO_SLICES.asItem()))
            .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_RED.asItem()))
            .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_GREEN.asItem()))
            .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_SLICE_YELLOW.asItem()))
            .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_RED.asItem()))
            .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_GREEN.asItem()))
            .remove(getKey(com.phantomwing.rusticdelight.item.ModItems.BELL_PEPPER_YELLOW.asItem()));
    }

    private void generateCuttingTags()
    {
        for (DyeColor dyeColor : DyeColor.values())
        {
            DecorationBlockHolder bricks = TFCBlocks.ALABASTER_BRICK_DECORATIONS.get(dyeColor);
            DecorationBlockHolder polished = TFCBlocks.ALABASTER_POLISHED_DECORATIONS.get(dyeColor);

            tag(CoreTags.Items.CUTTING_INTO_ALABASTER_BRICK)
                .add(getKey(TFCBlocks.ALABASTER_BRICKS.get(dyeColor).get()))
                .add(getKey(bricks.slab().get()))
                .add(getKey(bricks.stair().get()))
                .add(getKey(bricks.wall().get()))
                .add(getKey(TFCBlocks.POLISHED_ALABASTER.get(dyeColor).get()))
                .add(getKey(polished.slab().get()))
                .add(getKey(polished.stair().get()))
                .add(getKey(polished.wall().get()));

            tag(CoreTags.Items.CUTTING_INTO_GYPSUM)
                .add(getKey(TFCBlocks.RAW_ALABASTER.get(dyeColor).get()));
        }

        tag(CoreTags.Items.CUTTING_INTO_ALABASTER_BRICK)
            .add(getKey(TFCBlocks.PLAIN_ALABASTER_BRICKS.get()))
            .add(getKey(TFCBlocks.PLAIN_POLISHED_ALABASTER.get()));

        tag(CoreTags.Items.CUTTING_INTO_GYPSUM)
            .add(getKey(TFCBlocks.PLAIN_ALABASTER.get()));

        for (Rock rockType : Rock.values())
        {
            DecorationBlockHolder standard = TFCBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.BRICKS);
            DecorationBlockHolder mossy = TFCBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.MOSSY_BRICKS);
            DecorationBlockHolder cracked = TFCBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.CRACKED_BRICKS);
            DecorationBlockHolder smooth = TFCBlocks.ROCK_DECORATIONS.get(rockType).get(Rock.BlockType.SMOOTH);

            tag(CoreTags.Items.CUTTING_INTO_ROCK_BRICK_TFC.get(rockType))
                .add(getKey(rockType.getBlock(Rock.BlockType.BRICKS).get()))
                .add(getKey(standard.slab().get()))
                .add(getKey(standard.stair().get()))
                .add(getKey(standard.wall().get()))
                .add(getKey(rockType.getBlock(Rock.BlockType.MOSSY_BRICKS).get()))
                .add(getKey(mossy.slab().get()))
                .add(getKey(mossy.stair().get()))
                .add(getKey(mossy.wall().get()))
                .add(getKey(rockType.getBlock(Rock.BlockType.CRACKED_BRICKS).get()))
                .add(getKey(cracked.slab().get()))
                .add(getKey(cracked.stair().get()))
                .add(getKey(cracked.wall().get()))
                .add(getKey(rockType.getBlock(Rock.BlockType.SMOOTH).get()))
                .add(getKey(smooth.slab().get()))
                .add(getKey(smooth.stair().get()))
                .add(getKey(smooth.wall().get()))
                .add(getKey(rockType.getBlock(Rock.BlockType.CHISELED).get()));
        }

        for (SoilBlockType.Variant soilType : SoilBlockType.Variant.values())
        {
            DecorationBlockHolder variants = TFCBlocks.MUD_BRICK_DECORATIONS.get(soilType);

            tag(CoreTags.Items.CUTTING_INTO_MUD_BRICK.get(soilType))
                .add(getKey(TFCBlocks.SOIL.get(SoilBlockType.MUD_BRICKS).get(soilType).get()))
                .add(getKey(variants.slab().get()))
                .add(getKey(variants.stair().get()))
                .add(getKey(variants.wall().get()));
        }

        for (SandBlockType sandType : SandBlockType.values())
        {
            DecorationBlockHolder cut = TFCBlocks.SANDSTONE_DECORATIONS.get(sandType).get(SandstoneBlockType.CUT);
            DecorationBlockHolder smooth = TFCBlocks.SANDSTONE_DECORATIONS.get(sandType).get(SandstoneBlockType.SMOOTH);
            DecorationBlockHolder raw = TFCBlocks.SANDSTONE_DECORATIONS.get(sandType).get(SandstoneBlockType.RAW);

            tag(CoreTags.Items.CUTTING_INTO_SAND.get(sandType))
                .add(getKey(TFCBlocks.SANDSTONE.get(sandType).get(SandstoneBlockType.CUT).get()))
                .add(getKey(cut.slab().get()))
                .add(getKey(cut.stair().get()))
                .add(getKey(cut.wall().get()))
                .add(getKey(TFCBlocks.SANDSTONE.get(sandType).get(SandstoneBlockType.SMOOTH).get()))
                .add(getKey(smooth.slab().get()))
                .add(getKey(smooth.stair().get()))
                .add(getKey(smooth.wall().get()))
                .add(getKey(TFCBlocks.SANDSTONE.get(sandType).get(SandstoneBlockType.RAW).get()))
                .add(getKey(raw.slab().get()))
                .add(getKey(raw.stair().get()))
                .add(getKey(raw.wall().get()));
        }
    }

    //region Methods
    protected void addMultiBlockOre(CoreOres ore, Block block)
    {
        tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(block));
    }

    protected void addMultiBlockOre(TFCOres ore, Block block)
    {
        tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(block));
    }

    protected void addMultiBlockOre(CoreOres ore, List<RegistryRock> rocks)
    {
        for (RegistryRock rock : rocks)
        {
            if (rock instanceof CoreRocks)
            {
                if (ore.isGraded())
                {
                    tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.CUSTOM_ROCK_GRADED_ORES.get(rock).get(ore).get(CoreOres.Grade.RICH).get()));
                }
                else
                {
                    tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.CUSTOM_ROCK_ORES.get(rock).get(ore).get()));
                }
            }
            if (rock instanceof Rock)
            {
                if (ore.isGraded())
                {
                    tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.GRADED_ORES.get(rock).get(ore).get(CoreOres.Grade.RICH).get()));
                }
                else
                {
                    tag(CoreTags.Items.CORE_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.ORES.get(rock).get(ore)));
                }
            }
        }
    }

    protected void addMultiBlockOre(TFCOres ore, List<RegistryRock> rocks)
    {
        for (RegistryRock rock : rocks)
        {
            if (rock instanceof CoreRocks)
            {
                if (ore.isGraded())
                {
                    tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.CUSTOM_ROCK_TFC_GRADED_ORES.get(rock).get(ore).get(CoreOres.Grade.RICH).get()));
                }
                else
                {
                    tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(CoreBlocks.CUSTOM_ROCK_TFC_ORES.get(rock).get(ore).get()));
                }
            }
            if (rock instanceof Rock)
            {
                if (ore.isGraded())
                {
                    tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(TFCBlocks.GRADED_ORES.get(rock).get(ore.getTFCOre()).get(Ore.Grade.RICH).get()));
                }
                else
                {
                    tag(CoreTags.Items.TFC_ORE_MULTIBLOCK.get(ore)).add(getKey(TFCBlocks.ORES.get(rock).get(ore.getTFCOre()).get()));
                }
            }
        }
    }

    protected void add(Map<?, DeferredHolder<Block, Block>> map, List<TagKey<Item>> tags)
    {
        for (DeferredHolder<Block, ?> block : map.values())
        {
            for (TagKey<Item> tag : tags)
            {
                tag(tag).add(getKey(block));
            }
        }
    }

    protected ResourceKey<Item> getFood(CoreFoods.Spectrum food)
    {
        return CoreItems.SPECTRUM_FOODS.get(food).getKey();
    }

    protected ResourceKey<Item> getFood(CoreFoods.General food)
    {
        return CoreItems.FOODS.get(food).getKey();
    }

    protected ResourceKey<Item> getFood(Spice spice)
    {
        return FLItems.SPICES.get(spice).key();
    }

    protected ResourceKey<Item> getFood(FLFruit food)
    {
        return FLItems.FRUITS.get(food).key();
    }

    protected ResourceKey<Item> getFood(FLFood food)
    {
        return FLItems.FOODS.get(food).key();
    }

    protected ResourceKey<Item> getFood(Food food)
    {
        return TFCItems.FOOD.get(food).key();
    }

    protected ResourceKey<Item> getKey(DeferredHolder<Block, ? extends Block> block)
    {
        return getKey(block.get());
    }

    protected ResourceKey<Item> getKey(Block block)
    {
        return CoreHelpers.getItemKey(block.asItem());
    }

    protected ResourceKey<Item> getKey(Item item)
    {
        return CoreHelpers.getItemKey(item);
    }

    private <T1 extends RegistryRock, T2> void addOreTags(Map<T1, Map<T2, DeferredHolder<Block, Block>>> map, T2 ore, T1 rock)
    {
        DeferredHolder<Block, Block> block = map.get(rock).get(ore);
        tag(Tags.Items.ORES).add(getKey(block));
    }

    private <T1 extends RegistryRock, T2 extends RegistryOre, T3 extends CoreOres.Grade> void addGradedOreTags(Map<T1, Map<T2, Map<T3, DeferredHolder<Block, Block>>>> map, T2 ore, T1 rock)
    {

        for (CoreOres.Grade grade : CoreOres.Grade.values())
        {
            DeferredHolder<Block, Block> block = map.get(rock).get(ore).get(grade);
            tag(Tags.Items.ORES).add(getKey(block));
        }
    }
    //endregion
}
