package net.gourmand.core.mixin.tfc;

import net.dries007.tfc.common.fluids.FluidHelpers;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.dries007.tfc.common.fluids.FluidHelpers.playTransferSound;

@Mixin(FluidHelpers.class)
public class FluidHelpersMixin
{
    /*
    Temporary fix for https://github.com/TerraFirmaCraft/TerraFirmaCraft/issues/3792 implemented as a mixin.
    Most people are out enjoying this December time of year with family, or have exams.
    A fix in the base mod can wait till someone's around to review it.
     */
    //TODO: Remove this, when the time comes. It shouldn't conflict and crash, but can't be sure.
    @Inject(
            method = "emptyFluidFrom(Lnet/neoforged/neoforge/fluids/capability/IFluidHandler;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/phys/BlockHitResult;Z)Z",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/material/FlowingFluid;getFlowing(IZ)Lnet/minecraft/world/level/material/FluidState;"),
            cancellable = true
    )
    private static void modpack$emptyFluidFrom(IFluidHandler handler, Level level, BlockPos pos, BlockState state, BlockHitResult hit, boolean allowPlacingSourceBlocks, CallbackInfoReturnable<Boolean> cir)
    {
        FluidStack simulatedDrained = handler.drain(Integer.MAX_VALUE, IFluidHandler.FluidAction.SIMULATE);
        Fluid fluid = simulatedDrained.getFluid();

        if (fluid instanceof FlowingFluid flowing)
        {
            if (flowing.getBucket() == Items.AIR)
            {
                handler.drain(Integer.MAX_VALUE, IFluidHandler.FluidAction.EXECUTE);
                playTransferSound(level, pos, simulatedDrained, FluidHelpers.Transfer.DRAIN);
                cir.setReturnValue(Boolean.TRUE);
            }
        }
    }
}
