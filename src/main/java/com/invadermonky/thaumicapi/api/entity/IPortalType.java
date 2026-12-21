package com.invadermonky.thaumicapi.api.entity;

import net.minecraft.entity.EntityLivingBase;

/**
 * A interface for creating custom cultist portal spawns. Use {@link EnumPortalType}
 * whenever possible.
 */
public interface IPortalType {
    Class<? extends EntityLivingBase> getPortalClass();
}
