package com.invadermonky.thaumicapi.registry.crimsonportals.types;

import com.invadermonky.thaumicapi.api.entity.IPortalType;
import net.minecraft.entity.EntityLivingBase;
import thaumcraft.common.entities.monster.cult.EntityCultistPortalLesser;

public class LesserPortal implements IPortalType {
    @Override
    public Class<? extends EntityLivingBase> getPortalClass() {
        return EntityCultistPortalLesser.class;
    }
}
