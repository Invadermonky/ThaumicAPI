package com.invadermonky.thaumicapi.registry.crimsonportals.types;

import com.invadermonky.thaumicapi.api.entity.IPortalType;
import net.minecraft.entity.EntityLivingBase;
import thaumcraft.common.entities.monster.boss.EntityCultistPortalGreater;

public class GreaterPortal implements IPortalType {
    @Override
    public Class<? extends EntityLivingBase> getPortalClass() {
        return EntityCultistPortalGreater.class;
    }
}
