package com.invadermonky.thaumicapi.api.event.living;

import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import thaumcraft.common.entities.monster.boss.EntityCultistPortalGreater;
import thaumcraft.common.entities.monster.cult.EntityCultistPortalLesser;

/**
 * Fired whenever a crimson portal spawns an entity. See subevents.
 */
public class CrimsonPortalSpawnEvent<T extends EntityLivingBase> extends LivingEvent {
    private final T portal;
    private float portalDamage;

    public CrimsonPortalSpawnEvent(EntityLivingBase entity, T portal, float portalDamage) {
        super(entity);
        this.portal = portal;
        this.portalDamage = portalDamage;
    }

    /**
     * Returns the portal spawning the entity.
     */
    public T getPortal() {
        return this.portal;
    }

    /**
     * Returns the amount of damage the portal takes when spawning this entity.
     */
    public float getPortalDamage() {
        return portalDamage;
    }

    /**
     * Sets the amount of damage the portal takes when spawning this entity.
     */
    public void setPortalDamage(float portalDamage) {
        this.portalDamage = portalDamage;
    }

    /**
     * Fired whenever a Lesser Crimson Portal attempts to spawn a minion entity.
     * <p>
     * This event is {@link Cancelable}.<br>
     * This event does not have a {@link Result}.<br>
     * This event fires on the {@link MinecraftForge#EVENT_BUS}.
     */
    @Cancelable
    public static class Lesser extends CrimsonPortalSpawnEvent<EntityCultistPortalLesser> {

        public Lesser(EntityLivingBase entity, EntityCultistPortalLesser portal, float portalDamage) {
            super(entity, portal, portalDamage);
        }
    }

    /**
     * Fired whenever a Greater Crimson Portal attempts to spawn a minion entity.
     * <p>
     * This event is {@link Cancelable}.<br>
     * This event does not have a {@link Result}.<br>
     * This event fires on the {@link MinecraftForge#EVENT_BUS}.
     */
    @Cancelable
    public static class Greater extends CrimsonPortalSpawnEvent<EntityCultistPortalGreater> {

        public Greater(EntityLivingBase entity, EntityCultistPortalGreater portal, float portalDamage) {
            super(entity, portal, portalDamage);
        }
    }
}
