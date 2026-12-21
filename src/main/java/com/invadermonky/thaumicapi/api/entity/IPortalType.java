package com.invadermonky.thaumicapi.api.entity;

import net.minecraft.entity.EntityLivingBase;

public interface IPortalType {
    Class<? extends EntityLivingBase> getPortalClass();
}
