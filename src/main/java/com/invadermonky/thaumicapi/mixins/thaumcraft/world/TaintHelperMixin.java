package com.invadermonky.thaumicapi.mixins.thaumcraft.world;

import com.invadermonky.thaumicapi.api.event.world.SustainTaintEvent;
import com.invadermonky.thaumicapi.api.event.world.TaintFibreSpreadEvent;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.blocks.world.taint.TaintHelper;

@Mixin(value = TaintHelper.class, remap = false)
public class TaintHelperMixin {

    /**
     * @author Invadermonky
     * @reason Injects an event that can be used to allow taint blocks to persist when Taint Seeds are not present.
     */
    @ModifyReturnValue(method = "isNearTaintSeed", at = @At("RETURN"))
    private static boolean fireSustainTaintEventTAPI(boolean isNearTaintSeed, @Local(argsOnly = true) World world, @Local(argsOnly = true) BlockPos pos) {
        SustainTaintEvent event = new SustainTaintEvent(world, pos, world.getBlockState(pos), isNearTaintSeed);
        MinecraftForge.EVENT_BUS.post(event);
        return event.canSustainTaint();
    }

    /**
     * @author Invadermonky
     * @reason Injects an event that can be used to prevent the spread of taint fibres.
     */
    @Inject(
            method = "spreadFibres(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Z)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/block/Block;isLeaves(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z",
                    ordinal = 0
            ),
            cancellable = true
    )
    private static void fireTaintSpreadEventTAPI(World world, BlockPos pos, boolean ignore, CallbackInfo ci, @Local(ordinal = 1) BlockPos spreadPos, @Local(ordinal = 0) IBlockState state) {
        TaintFibreSpreadEvent event = new TaintFibreSpreadEvent(world, spreadPos, state);
        MinecraftForge.EVENT_BUS.post(event);
        if(event.isCanceled()) {
            ci.cancel();
        }
    }
}
