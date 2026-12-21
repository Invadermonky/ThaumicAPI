package com.invadermonky.thaumicapi.utils.misc;

import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public class WeightedSpawn {
    private final Class<? extends EntityLivingBase> entityClazz;
    private int weight;

    public WeightedSpawn(Class<? extends EntityLivingBase> entity, int weight) {
        this.entityClazz = entity;
        this.weight = weight;
    }

    public Class<? extends EntityLivingBase> getEntityClass() {
        return entityClazz;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Nullable
    public EntityEntry getEntityEntry() {
        return EntityRegistry.getEntry(this.entityClazz);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof WeightedSpawn))
            return false;
        WeightedSpawn that = (WeightedSpawn) object;
        return Objects.equals(entityClazz, that.entityClazz);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(entityClazz);
    }
}
