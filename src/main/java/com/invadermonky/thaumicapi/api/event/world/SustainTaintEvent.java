package com.invadermonky.thaumicapi.api.event.world;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

/**
 * Fired whenever a taint block searches for a nearby Taint Seed.
 * <p>
 * This event is not {@link Cancelable}.<br>
 * This event does not have a {@link Result}.<br>
 * This event is fired on the {@link MinecraftForge#EVENT_BUS}
 */
public class SustainTaintEvent extends BlockEvent {
    private final boolean isNearTaintSeed;
    private boolean canSustain;

    public SustainTaintEvent(World world, BlockPos pos, IBlockState state, boolean isNearTaintSeed) {
        super(world, pos, state);
        this.isNearTaintSeed = isNearTaintSeed;
        this.canSustain = isNearTaintSeed;
    }

    /**
     * Returns whether this taint block is nearby a living taint seed.
     */
    public boolean isNearTaintSeed() {
        return isNearTaintSeed;
    }

    /**
     * Returns whether this taint block can persist at its location.
     */
    public boolean canSustainTaint() {
        return canSustain;
    }

    public void setCanSustainTaint(boolean canSustain) {
        this.canSustain = canSustain;
    }
}
