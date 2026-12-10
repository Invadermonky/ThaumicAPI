package com.invadermonky.thaumicapi.api.event.world;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

/**
 * Fired prior to taint fibers spreading.
 * <p>
 * This event is {@link Cancelable}.<br>
 * This event does not have a {@link Result}.<br>
 * This event is fired on the {@link MinecraftForge#EVENT_BUS}
 */
@Cancelable
public class TaintFibreSpreadEvent extends BlockEvent {
    public TaintFibreSpreadEvent(World world, BlockPos pos, IBlockState state) {
        super(world, pos, state);
    }
}
