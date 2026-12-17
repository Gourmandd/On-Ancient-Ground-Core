package net.gourmand.core.util;

import com.google.common.collect.ImmutableMap;
import com.simibubi.create.Create;
import de.dafuqs.spectrum.SpectrumCommon;
import net.dries007.tfc.TerraFirmaCraft;
import net.dries007.tfc.common.blocks.OreDeposit;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.util.registry.RegistryRock;
import net.gourmand.core.AncientGroundCore;
import net.gourmand.core.registry.category.*;
import net.minecraft.resources.ResourceLocation;
import org.violetmoon.quark.base.Quark;

import java.util.Locale;
import java.util.Map;

import static net.gourmand.core.registry.category.CoreRocks.*;

public class TextureUtil
{

    public static final Map<CoreRocks, String> GET_RAW_CORE_ROCK_TEXTURE = ImmutableMap.<CoreRocks, String>builder().put(SERPENTINE, AncientGroundCore.MOD_ID + ":block/rock/raw/" + SERPENTINE.getSerializedName()).put(PERIDOTITE, AncientGroundCore.MOD_ID + ":block/rock/raw/" + PERIDOTITE.getSerializedName()).put(BLUESCHIST, AncientGroundCore.MOD_ID + ":block/rock/raw/" + BLUESCHIST.getSerializedName()).put(SOAPSTONE, "minecraft:block/calcite").put(SANDSTONE, Create.ID + ":block/palettes/stone_types/natural/ochrum_0").put(SUEVITE, Create.ID + ":block/palettes/stone_types/scorchia").put(KOMATIITE, Create.ID + ":block/palettes/stone_types/scoria").put(RED_SANDSTONE, Quark.MOD_ID + ":block/jasper").put(PHONOLITE, Quark.MOD_ID + ":block/shale").put(ARKOSE, Quark.MOD_ID + ":block/limestone").put(BLACKSLAG, SpectrumCommon.MOD_ID + ":block/blackslag").put(PICRITE_BASALT, SpectrumCommon.MOD_ID + ":block/basal_marble").put(TRAVERTINE, "minecraft:block/dripstone_block").put(ARGILLITE, "minecraft:block/stone").put(NEPHELINITE, "minecraft:block/deepslate").put(BRECCIA, "caupona:block/felsic_tuff").put(MARLSTONE, Create.ID + ":block/palettes/stone_types/limestone").put(GREYWACKE, "minecraft:block/smooth_basalt").build();

    public static String getRawRockTexture(RegistryRock rock)
    {

        if (rock instanceof Rock)
        {
            return getRawRockTexture((Rock) rock);
        }

        if (rock instanceof CoreRocks)
        {
            return GET_RAW_CORE_ROCK_TEXTURE.get((CoreRocks) rock);
        }

        throw new IllegalArgumentException("RockType: " + rock.getSerializedName() + " not found");
    }

    private static String getCobbleTexture(CoreRocks rock)
    {
        if (rock.hasVariants())
        {
            return (AncientGroundCore.MOD_ID + ":block/rock/cobble/" + rock.getSerializedName());
        }
        else
        {
            switch (rock)
            {
                case ARGILLITE ->
                {
                    return "minecraft:block/cobblestone";
                }
                case NEPHELINITE ->
                {
                    return "minecraft:block/cobbled_deepslate";
                }
                case TRAVERTINE, BRECCIA, KOMATIITE, PICRITE_BASALT, SANDSTONE, RED_SANDSTONE, SUEVITE, PHONOLITE,
                     ARKOSE, SOAPSTONE, GREYWACKE, MARLSTONE ->
                {
                    return (AncientGroundCore.MOD_ID + ":block/rock/cobble/" + rock.getSerializedName());
                }
                case BLACKSLAG ->
                {
                    return SpectrumCommon.MOD_ID + ":block/cobbled_blackslag";
                }
                case null, default -> throw new AssertionError("Invalid Rock to get texture for");
            }
        }
    }

    private static String getMossyCobbleTexture(CoreRocks rock)
    {
        if (rock.hasVariants())
        {
            return (AncientGroundCore.MOD_ID + ":block/rock/mossy_cobble/" + rock.getSerializedName());
        }
        else
        {
            switch (rock)
            {
                case ARGILLITE ->
                {
                    return "minecraft:block/mossy_cobblestone";
                }
                case NEPHELINITE ->
                {
                    return "minecraft:block/cobbled_deepslate";
                }
                case TRAVERTINE, BRECCIA, KOMATIITE, PICRITE_BASALT, SANDSTONE, RED_SANDSTONE, SUEVITE, PHONOLITE,
                     ARKOSE, SOAPSTONE, GREYWACKE, MARLSTONE ->
                {
                    return (AncientGroundCore.MOD_ID + ":block/rock/mossy_cobble/" + rock.getSerializedName());
                }
                case BLACKSLAG ->
                {
                    return SpectrumCommon.MOD_ID + ":block/cobbled_blackslag";
                }
                case null, default -> throw new AssertionError("Invalid Rock to get texture for");
            }
        }
    }

    private static String getBricksTexture(CoreRocks rock)
    {
        if (rock.hasVariants())
        {
            return (AncientGroundCore.MOD_ID + ":block/rock/bricks/" + rock.getSerializedName());
        }
        else
        {
            switch (rock)
            {
                case ARGILLITE ->
                {
                    return "minecraft:block/stone_bricks";
                }
                case NEPHELINITE ->
                {
                    return "minecraft:block/deepslate_bricks";
                }
                case TRAVERTINE ->
                {
                    return "architects_palette:block/dripstone_bricks";
                }
                case BRECCIA ->
                {
                    return "caupona:block/felsic_tuff_bricks";
                }
                case KOMATIITE ->
                {
                    return "create:block/palettes/stone_types/brick/scoria_cut_brick";
                }
                case BLACKSLAG ->
                {
                    return SpectrumCommon.MOD_ID + ":block/blackslag_bricks";
                }
                case PICRITE_BASALT ->
                {
                    return SpectrumCommon.MOD_ID + ":block/basal_marble_bricks";
                }
                case SANDSTONE ->
                {
                    return "create:block/palettes/stone_types/brick/ochrum_cut_brick";
                }
                case RED_SANDSTONE ->
                {
                    return Quark.MOD_ID + ":block/jasper_bricks";
                }
                case SUEVITE ->
                {
                    return "create:block/palettes/stone_types/brick/scorchia_cut_brick";
                }
                case PHONOLITE ->
                {
                    return Quark.MOD_ID + ":block/shale_bricks";
                }
                case ARKOSE ->
                {
                    return Quark.MOD_ID + ":block/limestone_bricks";
                }
                case SOAPSTONE ->
                {
                    return "spectrum:block/calcite_bricks";
                }
                case MARLSTONE ->
                {
                    return "create:block/palettes/stone_types/brick/limestone_cut_brick";
                }
                case GREYWACKE ->
                {
                    return "spectrum:block/basalt_bricks";
                }
                case null, default ->
                        throw new AssertionError("Invalid Rock to get texture for " + rock.getSerializedName());
            }
        }
    }

    private static String getMossyBricksTexture(CoreRocks rock)
    {
        if (rock.hasVariants())
        {
            return (AncientGroundCore.MOD_ID + ":block/rock/mossy_bricks/" + rock.getSerializedName());
        }
        else
        {
            switch (rock)
            {
                case ARGILLITE ->
                {
                    return "minecraft:block/mossy_stone_bricks";
                }
                case NEPHELINITE ->
                {
                    return "minecraft:block/deepslate_bricks";
                }
                case TRAVERTINE ->
                {
                    return "architects_palette:block/dripstone_bricks";
                }
                case BRECCIA ->
                {
                    return "caupona:block/felsic_tuff_bricks";
                }
                case KOMATIITE ->
                {
                    return "create:block/palettes/stone_types/brick/scoria_cut_brick";
                }
                case BLACKSLAG ->
                {
                    return SpectrumCommon.MOD_ID + ":block/blackslag_bricks";
                }
                case PICRITE_BASALT ->
                {
                    return SpectrumCommon.MOD_ID + ":block/basal_marble_bricks";
                }
                case SANDSTONE ->
                {
                    return "create:block/palettes/stone_types/brick/ochrum_cut_brick";
                }
                case RED_SANDSTONE ->
                {
                    return Quark.MOD_ID + ":block/jasper_bricks";
                }
                case SUEVITE ->
                {
                    return "create:block/palettes/stone_types/brick/scorchia_cut_brick";
                }
                case PHONOLITE ->
                {
                    return Quark.MOD_ID + ":block/shale_bricks";
                }
                case ARKOSE ->
                {
                    return Quark.MOD_ID + ":block/limestone_bricks";
                }
                case SOAPSTONE ->
                {
                    return "spectrum:block/calcite_bricks";
                }
                case MARLSTONE ->
                {
                    return "create:block/palettes/stone_types/brick/limestone_cut_brick";
                }
                case GREYWACKE ->
                {
                    return "spectrum:block/basalt_bricks";
                }
                case null, default -> throw new AssertionError("Invalid Rock to get texture for");
            }
        }
    }

    private static String getCrackedBricksTexture(CoreRocks rock)
    {
        if (rock.hasVariants())
        {
            return (AncientGroundCore.MOD_ID + ":block/rock/cracked_bricks/" + rock.getSerializedName());
        }
        else
        {
            switch (rock)
            {
                case ARGILLITE ->
                {
                    return "minecraft:block/stone_bricks";
                }
                case NEPHELINITE ->
                {
                    return "minecraft:block/deepslate_bricks";
                }
                case TRAVERTINE ->
                {
                    return "architects_palette:block/dripstone_bricks";
                }
                case BRECCIA ->
                {
                    return "caupona:block/felsic_tuff_bricks";
                }
                case KOMATIITE ->
                {
                    return "create:block/palettes/stone_types/brick/scoria_cut_brick";
                }
                case BLACKSLAG ->
                {
                    return SpectrumCommon.MOD_ID + ":block/blackslag_bricks";
                }
                case PICRITE_BASALT ->
                {
                    return SpectrumCommon.MOD_ID + ":block/basal_marble_bricks";
                }
                case SANDSTONE ->
                {
                    return "create:block/palettes/stone_types/brick/ochrum_cut_brick";
                }
                case RED_SANDSTONE ->
                {
                    return Quark.MOD_ID + ":block/jasper_bricks";
                }
                case SUEVITE ->
                {
                    return "create:block/palettes/stone_types/brick/scorchia_cut_brick";
                }
                case PHONOLITE ->
                {
                    return Quark.MOD_ID + ":block/shale_bricks";
                }
                case ARKOSE ->
                {
                    return Quark.MOD_ID + ":block/limestone_bricks";
                }
                case SOAPSTONE ->
                {
                    return "spectrum:block/calcite_bricks";
                }
                case MARLSTONE ->
                {
                    return "create:block/palettes/stone_types/brick/limestone_cut_brick";
                }
                case GREYWACKE ->
                {
                    return "spectrum:block/basalt_bricks";
                }
                case null, default ->
                        throw new AssertionError("Invalid Rock to get texture for " + rock.getSerializedName());
            }
        }
    }

    private static String getGravelTexture(CoreRocks rock)
    {
        if (rock == ARGILLITE)
        {
            return "minecraft:block/gravel";
        }
        else
        {
            return AncientGroundCore.MOD_ID + ":block/rock/gravel/" + rock.getSerializedName();
        }
    }

    private static String getSmoothTexture(CoreRocks rock)
    {
        if (rock.hasVariants())
        {
            return (AncientGroundCore.MOD_ID + ":block/rock/smooth/" + rock.getSerializedName());
        }
        else
        {
            throw new AssertionError("Invalid Rock to get texture for " + rock.getSerializedName());
        }
    }

    private static String getChiseledTexture(CoreRocks rock)
    {
        if (rock.hasVariants())
        {
            return (AncientGroundCore.MOD_ID + ":block/rock/chiseled/" + rock.getSerializedName());
        }
        else
        {
            throw new AssertionError("Invalid Rock to get texture for " + rock.getSerializedName());
        }
    }

    private static String getRawRockTexture(Rock rock)
    {
        return (TerraFirmaCraft.MOD_ID + ":block/rock/raw/" + rock.getSerializedName());
    }

    public static String getOreTexture(CoreOres ore)
    {
        return (AncientGroundCore.MOD_ID + ":block/ore/" + ore.getSerializedName());
    }

    public static String getOreTexture(Ore ore)
    {
        return (TerraFirmaCraft.MOD_ID + ":block/ore/" + ore.name().toLowerCase(Locale.ROOT));
    }

    public static String getOreTexture(CoreOres ore, CoreOres.Grade grade)
    {
        switch (grade)
        {
            case RICH ->
            {
                return AncientGroundCore.MOD_ID + ":block/ore/rich/" + ore.getSerializedName();
            }
            case NORMAL ->
            {
                return AncientGroundCore.MOD_ID + ":block/ore/normal_" + ore.getSerializedName();
            }
            case POOR ->
            {
                return AncientGroundCore.MOD_ID + ":block/ore/poor/" + ore.getSerializedName();
            }
            case null -> throw new AssertionError("Invalid grade");
        }
    }

    public static String getOreTexture(Ore ore, CoreOres.Grade grade)
    {
        switch (grade)
        {
            case RICH ->
            {
                return TerraFirmaCraft.MOD_ID + ":block/ore/rich/" + ore.name().toLowerCase(Locale.ROOT);
            }
            case NORMAL ->
            {
                return TerraFirmaCraft.MOD_ID + ":block/ore/normal_" + ore.name().toLowerCase(Locale.ROOT);
            }
            case POOR ->
            {
                return TerraFirmaCraft.MOD_ID + ":block/ore/poor/" + ore.name().toLowerCase(Locale.ROOT);
            }
            case null -> throw new AssertionError("Invalid grade");
        }
    }

    public static String getOreTexture(OreDeposit ore)
    {
        switch (ore)
        {
            case NATIVE_COPPER, NATIVE_GOLD, NATIVE_SILVER, CASSITERITE ->
            {
                return TerraFirmaCraft.MOD_ID + ":block/ore/normal_" + ore.name().toLowerCase(Locale.ROOT);
            }
            case null -> throw new AssertionError("Invalid Ore");
        }
    }

    public static ResourceLocation getRockTexture(CoreRocks rock, Rock.BlockType type)
    {

        switch (type)
        {
            case RAW, HARDENED, SPIKE, ROPE_ANCHOR ->
            {
                return ResourceLocation.parse(getRawRockTexture(rock));
            }
            case LOOSE, COBBLE ->
            {
                return ResourceLocation.parse(getCobbleTexture(rock));
            }
            case MOSSY_LOOSE, MOSSY_COBBLE ->
            {
                return ResourceLocation.parse(getMossyCobbleTexture(rock));
            }
            case GRAVEL ->
            {
                return ResourceLocation.parse(getGravelTexture(rock));
            }
            case SMOOTH, BUTTON, PRESSURE_PLATE ->
            {
                return ResourceLocation.parse(getSmoothTexture(rock));
            }
            case CHISELED ->
            {
                return ResourceLocation.parse(getChiseledTexture(rock));
            }
            case BRICKS, AQUEDUCT ->
            {
                return ResourceLocation.parse(getBricksTexture(rock));
            }
            case MOSSY_BRICKS ->
            {
                return ResourceLocation.parse(getMossyBricksTexture(rock));
            }
            case CRACKED_BRICKS ->
            {
                return ResourceLocation.parse(getCrackedBricksTexture(rock));
            }
            default ->
            {
                return ResourceLocation.fromNamespaceAndPath("minecraft", "block/emerald_block");
            }
        }
    }

    public static ResourceLocation getRockTexture(Rock rock, Rock.BlockType type)
    {

        switch (type)
        {
            case RAW, HARDENED, SPIKE ->
            {
                return ResourceLocation.parse(TerraFirmaCraft.MOD_ID + ":block/rock/raw/" + rock.getSerializedName());
            }
            case LOOSE, COBBLE ->
            {
                return ResourceLocation.parse(TerraFirmaCraft.MOD_ID + ":block/rock/cobble/" + rock.getSerializedName());
            }
            case MOSSY_LOOSE, MOSSY_COBBLE ->
            {
                return ResourceLocation.parse(TerraFirmaCraft.MOD_ID + ":block/rock/mossy_cobble/" + rock.getSerializedName());
            }
            case GRAVEL ->
            {
                return ResourceLocation.parse(TerraFirmaCraft.MOD_ID + ":block/rock/gravel/" + rock.getSerializedName());
            }
            case SMOOTH, BUTTON, PRESSURE_PLATE ->
            {
                return ResourceLocation.parse(TerraFirmaCraft.MOD_ID + ":block/rock/smooth/" + rock.getSerializedName());
            }
            case CHISELED ->
            {
                return ResourceLocation.parse(TerraFirmaCraft.MOD_ID + ":block/rock/chiseled/" + rock.getSerializedName());
            }
            case BRICKS, AQUEDUCT ->
            {
                return ResourceLocation.parse(TerraFirmaCraft.MOD_ID + ":block/rock/bricks/" + rock.getSerializedName());
            }
            case MOSSY_BRICKS ->
            {
                return ResourceLocation.parse(TerraFirmaCraft.MOD_ID + ":block/rock/mossy_bricks/" + rock.getSerializedName());
            }
            case CRACKED_BRICKS ->
            {
                return ResourceLocation.parse(TerraFirmaCraft.MOD_ID + ":block/rock/cracked_bricks/" + rock.getSerializedName());
            }
        }
        return null;
    }

    public static ResourceLocation getMetalBlockTexture(CoreMetals.MetalType metal)
    {

        switch (metal)
        {
            case ELECTRUM ->
            {
                return ResourceLocation.parse("createaddition:block/electrum_block/block");
            }
            case NETHERSTEEL ->
            {
                return ResourceLocation.parse("createbigcannons:block/nethersteel_block");
            }
            case CAST_IRON_ALLOY ->
            {
                return ResourceLocation.parse("createbigcannons:block/cast_iron_block");
            }
            case HARDENED_STEEL ->
            {
                return ResourceLocation.parse("createbigcannons:block/steel_block");
            }
            case ALUMINIUM_BRONZE ->
            {
                return ResourceLocation.parse("createbigcannons:block/bronze_block");
            }
            default ->
            {
                return ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "block/metal/full/" + metal.getSerializedName());
            }
        }
    }

    public static ResourceLocation getPlanksTexture(SpectrumWood wood)
    {
        return ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, "block/" + wood.getSerializedName() + "_planks");
    }

    public static ResourceLocation getLogTexture(SpectrumWood wood)
    {
        return ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, ("block/" + wood.getSerializedName() + "_log").replace("noxwood_log", "noxcap_stem"));
    }

    public static ResourceLocation getLogTopTexture(SpectrumWood wood)
    {
        return ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, ("block/" + wood.getSerializedName() + "_log_top").replace("noxwood_log", "noxcap_stem"));
    }

    public static ResourceLocation getStrippedLogTexture(SpectrumWood wood)
    {
        return ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, ("block/stripped_" + wood.getSerializedName() + "_log").replace("noxwood_log", "noxcap_stem"));
    }

    public static ResourceLocation getStrippedLogTopTexture(SpectrumWood wood)
    {
        return ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, ("block/stripped_" + wood.getSerializedName() + "_log_top").replace("noxwood_log", "noxcap_stem"));
    }

    public static ResourceLocation getSaplingTexture(SpectrumWood wood)
    {
        if (wood.getSpectrumWoodType() == SpectrumWood.SpectrumWoodType.WEEPING_GALA)
        {
            return ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, "block/weeping_gala_sprig");
        }
        if (wood.getSpectrumWoodType() == SpectrumWood.SpectrumWoodType.NOXWOOD)
        {
            return ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, "block/" + wood.getSerializedName().replace("wood", "shroom") + "_type_1");
        }
        return ResourceLocation.fromNamespaceAndPath(SpectrumCommon.MOD_ID, "block/" + wood.getSerializedName() + "_sapling");
    }

    public static ResourceLocation getCeramicBlockTexture(CoreClay.BlockType type, CoreClay clay)
    {

        return ResourceLocation.fromNamespaceAndPath(AncientGroundCore.MOD_ID, "block/ceramic/" + type.getSerializedName() + "/" + clay.getSerializedName());
    }
}
