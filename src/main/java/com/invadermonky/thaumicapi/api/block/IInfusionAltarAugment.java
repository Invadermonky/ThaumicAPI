package com.invadermonky.thaumicapi.api.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * An interface to allow the definition of custom infusion altar augment blocks (the blocks placed
 * below the pillars) to modify the crafting speed and crafting cost of the infusion matrix.
 */
public interface IInfusionAltarAugment {

    /**
     * Returns the cycle time modifier from this block. This determines the speed, in ticks, the
     * infusion altar will will perform crafting operations.
     *
     * @param world The world object
     * @param pos The infusion augment position
     * @param state The infusion augment blockstate
     * @return The positive or negative cycle time modifier
     */
    int getInfusionCycleTimeModifier(World world, BlockPos pos, IBlockState state);

    /**
     * Returns the infusion cost modifier from this block. This determines the amount of essentia
     * required to complete this crafting operation. The recipe cost cannot drop below 50% of its
     * total value.
     *
     * @param world The world object
     * @param pos The infusion augment position
     * @param state The infusion augment blockstate
     * @return The positive or negative infusion cost modifier
     */
    float getInfusionCostModifier(World world, BlockPos pos, IBlockState state);
}
