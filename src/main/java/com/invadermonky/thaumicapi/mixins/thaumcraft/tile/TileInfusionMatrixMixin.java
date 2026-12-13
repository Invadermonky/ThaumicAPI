package com.invadermonky.thaumicapi.mixins.thaumcraft.tile;

import com.invadermonky.thaumicapi.api.block.IInfusionAltarAugment;
import com.invadermonky.thaumicapi.infusion.augments.InfusionAltarAugments;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.common.tiles.crafting.TileInfusionMatrix;

@Mixin(value = TileInfusionMatrix.class, remap = false)
public class TileInfusionMatrixMixin {
    @Shadow private int cycleTime;
    @Shadow public float costMult;

    /**
     * @author Invadermonky
     * @reason Overwrites the hardcoded checks for {@link BlocksTC#matrixSpeed} and {@link BlocksTC#matrixCost} infusion modifiers
     *         with the new {@link IInfusionAltarAugment}
     */
    @Redirect(
            method = "getSurroundings",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/World;getBlockState(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;",
                    ordinal = 15,
                    remap = true
            )
    )
    private IBlockState overwriteInfusionAugmentCheckTAPI(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        this.costMult += InfusionAltarAugments.getInfusionCostModifier(world, pos, state);
        this.cycleTime += InfusionAltarAugments.getInfusionSpeedModifier(world, pos, state);

        //Returning AIR to always cancel Thaumcraft's hardcoded checks in favor of this TAPI's checks.
        return Blocks.AIR.getDefaultState();
    }
}
