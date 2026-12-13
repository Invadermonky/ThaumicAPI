package com.invadermonky.thaumicapi.infusion.augments;

import com.invadermonky.thaumicapi.ThaumicAPIMod;
import com.invadermonky.thaumicapi.api.block.IInfusionAltarAugment;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.Tuple;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thaumcraft.api.blocks.BlocksTC;

import java.util.HashMap;
import java.util.Map;

public class InfusionAltarAugments {
    private static final Map<Block, Tuple<Integer, Float>> INFUSION_ALTAR_AUGMENTS = new HashMap<>();

    public static void addInfusionAugmentBlock(Block block, int cycleTimeModifier, float costModifier) {
        if(block == null || block == Blocks.AIR) {
            ThaumicAPIMod.LOGGER.error("Attempted to register empty block as infusion altar augment.");
            return;
        }

        if(cycleTimeModifier <= -20) {
            ThaumicAPIMod.LOGGER.warn("Cycle Time Modifier for {} cannot be less than -19.", block.getRegistryName());
            cycleTimeModifier = -19;
        }
        if(costModifier > -0.5f) {
            ThaumicAPIMod.LOGGER.error("Cost Modifier for {} cannot be less than -0.5 (-50%).", block.getRegistryName());
            costModifier = -0.5f;
        }
        INFUSION_ALTAR_AUGMENTS.put(block, new Tuple<>(cycleTimeModifier, costModifier));
    }

    public static float getInfusionCostModifier(World world, BlockPos pos, IBlockState state) {
        if (INFUSION_ALTAR_AUGMENTS.containsKey(state.getBlock())) {
            return INFUSION_ALTAR_AUGMENTS.get(state.getBlock()).getSecond();
        } else if (state.getBlock() instanceof IInfusionAltarAugment) {
            return ((IInfusionAltarAugment) state.getBlock()).getInfusionCostModifier(world, pos, state);
        }
        return 0;
    }

    public static int getInfusionSpeedModifier(World world, BlockPos pos, IBlockState state) {
        if (INFUSION_ALTAR_AUGMENTS.containsKey(state.getBlock())) {
            return INFUSION_ALTAR_AUGMENTS.get(state.getBlock()).getFirst();
        } else if (state.getBlock() instanceof IInfusionAltarAugment) {
            return ((IInfusionAltarAugment) state.getBlock()).getInfusionCycleTimeModifier(world, pos, state);
        }
        return 0;
    }

    public static void registerDefaultAugments() {
        addInfusionAugmentBlock(BlocksTC.matrixCost, 1, -0.02f);
        addInfusionAugmentBlock(BlocksTC.matrixSpeed, -1, 0.01f);
    }
}
