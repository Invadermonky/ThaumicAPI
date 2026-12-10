package com.invadermonky.thaumicapi.infusion.augments;

import com.invadermonky.thaumicapi.api.block.IInfusionAltarAugment;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.Tuple;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thaumcraft.api.blocks.BlocksTC;

import java.util.HashMap;
import java.util.Map;

public class InfusionAltarAugments {
    private static final Map<Block, Tuple<Integer, Float>> INFUSION_ALTAR_AUGMENTS = new HashMap<>();

    public static void addInfusionAugmentBlock(Block block, int cycleTimeModifier, float costModifier) {
        INFUSION_ALTAR_AUGMENTS.put(block, new Tuple<>(cycleTimeModifier, costModifier));
    }

    public static float getInfusionCostModifier(World world, BlockPos pos, IBlockState state) {
        if (state.getBlock() instanceof IInfusionAltarAugment) {
            return ((IInfusionAltarAugment) state.getBlock()).getInfusionCostModifier(world, pos, state);
        } else if (INFUSION_ALTAR_AUGMENTS.containsKey(state.getBlock())) {
            return INFUSION_ALTAR_AUGMENTS.get(state.getBlock()).getSecond();
        }
        return 0;
    }

    public static int getInfusionSpeedModifier(World world, BlockPos pos, IBlockState state) {
        if (state.getBlock() instanceof IInfusionAltarAugment) {
            return ((IInfusionAltarAugment) state.getBlock()).getInfusionCycleTimeModifier(world, pos, state);
        } else if (INFUSION_ALTAR_AUGMENTS.containsKey(state.getBlock())) {
            return INFUSION_ALTAR_AUGMENTS.get(state.getBlock()).getFirst();
        }
        return 0;
    }

    public static void registerDefaultAugments() {
        addInfusionAugmentBlock(BlocksTC.matrixCost, 1, -0.02f);
        addInfusionAugmentBlock(BlocksTC.matrixSpeed, -1, 0.01f);
    }
}
