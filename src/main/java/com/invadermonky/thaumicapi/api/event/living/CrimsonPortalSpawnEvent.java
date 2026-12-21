package com.invadermonky.thaumicapi.api.event.living;

import com.invadermonky.thaumicapi.api.entity.IPortalType;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

/**
 * Fired whenever a Crimson Portal attempts to spawn an entity.
 * <p>
 * This event is {@link Cancelable}.<br>
 * This event does not have a {@link Result}.<br>
 * This event fires on the {@link MinecraftForge#EVENT_BUS}.
 */
@Cancelable
public class CrimsonPortalSpawnEvent extends LivingEvent {
    private final IPortalType type;
    private final EntityLivingBase portal;
    private float portalDamage;

    public CrimsonPortalSpawnEvent(EntityLivingBase entity, IPortalType type, EntityLivingBase portal, float portalDamage) {
        super(entity);
        this.type = type;
        this.portal = portal;
        this.portalDamage = portalDamage;
    }

    public IPortalType getPortalType() {
        return this.type;
    }

    /**
     * Returns the portal spawning the entity.
     */
    public EntityLivingBase getPortal() {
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
}
