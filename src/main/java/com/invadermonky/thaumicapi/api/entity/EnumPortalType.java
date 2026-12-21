package com.invadermonky.thaumicapi.api.entity;

import net.minecraft.entity.EntityLivingBase;
import thaumcraft.common.entities.monster.boss.EntityCultistPortalGreater;
import thaumcraft.common.entities.monster.cult.EntityCultistPortalLesser;

public enum EnumPortalType implements IPortalType {
    LESSER(EntityCultistPortalLesser.class),
    GREATER(EntityCultistPortalGreater.class);

    private final Class<? extends EntityLivingBase> portalClazz;

    EnumPortalType(Class<? extends EntityLivingBase> clazz) {
        this.portalClazz = clazz;
    }

    @Override
    public Class<? extends EntityLivingBase> getPortalClass() {
        return this.portalClazz;
    }
}
