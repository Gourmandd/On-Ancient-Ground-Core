package net.gourmand.core.registry.blocks;

import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.util.registry.RegistryRock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.InfestedBlock;
import net.minecraft.world.level.block.state.BlockState;

public class CoreInfestedBlock extends InfestedBlock
{
    private final RegistryRock rockType;

    public CoreInfestedBlock(Block hostBlock, Properties properties, RegistryRock rock)
    {
        super(hostBlock, properties);
        rockType = rock;
    }

    protected void spawnAfterBreak(BlockState state, ServerLevel level, BlockPos pos, ItemStack stack, boolean dropExperience)
    {
        super.spawnAfterBreak(state, level, pos, stack, dropExperience);
        if (level.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS) && !EnchantmentHelper.hasTag(stack, EnchantmentTags.PREVENTS_INFESTED_SPAWNS)) {
            for (Direction direction : Direction.values())
            {
                if (level.getBlockState(pos.relative(direction)) == rockType.getBlock(Rock.BlockType.RAW).get().defaultBlockState())
                {
                    level.setBlock(pos.relative(direction), rockType.getBlock(Rock.BlockType.HARDENED).get().defaultBlockState(), Block.UPDATE_ALL);
                }
            }
        }
    }
}
