package com.invadermonky.thaumicapi.registry.crimsonportals;

import com.invadermonky.thaumicapi.ThaumicAPIMod;
import com.invadermonky.thaumicapi.api.entity.IPortalType;
import com.invadermonky.thaumicapi.registry.crimsonportals.types.GreaterPortal;
import com.invadermonky.thaumicapi.registry.crimsonportals.types.LesserPortal;
import com.invadermonky.thaumicapi.utils.misc.WeightedSpawn;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.entities.monster.boss.EntityCultistLeader;
import thaumcraft.common.entities.monster.cult.EntityCultistCleric;
import thaumcraft.common.entities.monster.cult.EntityCultistKnight;

import java.util.*;

public class CultistPortalRegistry {
    private static final CultistPortalRegistry INSTANCE = new CultistPortalRegistry();

    public final IPortalType LESSER;
    public final IPortalType GREATER;

    private final Map<IPortalType, Set<WeightedSpawn>> MINION_SPAWN_REGISTRY = new HashMap<>();
    private final Set<WeightedSpawn> BOSS_SPAWN_REGISTRY = new HashSet<>();

    public CultistPortalRegistry() {
        this.LESSER = new LesserPortal();
        this.GREATER = new GreaterPortal();
        this.registerThaumcraftSpawn(EntityCultistKnight.class, 33);
        this.registerThaumcraftSpawn(EntityCultistCleric.class, 77);
        this.registerBossSpawn(EntityCultistLeader.class, 100);
    }

    public static CultistPortalRegistry getInstance() {
        return INSTANCE;
    }

    public void registerSpawn(IPortalType portalType, Class<? extends EntityLivingBase> entity, int weight) {
        if(entity == null) {
            ThaumicAPIMod.LOGGER.error("Cannot register a null entity to spawn from crimson portals.");
        } else if(weight <= 0) {
            ThaumicAPIMod.LOGGER.error("Cannot register {} with a spawn weight less than or equal to o.", entity);
        } else {
            this.MINION_SPAWN_REGISTRY.putIfAbsent(portalType, new HashSet<>());
            this.MINION_SPAWN_REGISTRY.get(portalType).add(new WeightedSpawn(entity, weight));
        }
    }

    public void registerThaumcraftSpawn(Class<? extends EntityLivingBase> entity, int weight) {
        this.registerSpawn(LESSER, entity, weight);
        this.registerSpawn(GREATER, entity, weight);
    }

    public void removeSpawn(IPortalType portalType, Class<? extends EntityLivingBase> entity) {
        this.MINION_SPAWN_REGISTRY.getOrDefault(portalType, Collections.emptySet()).removeIf(spawn -> spawn.getEntityClass().equals(entity));
    }

    public Map<IPortalType, Set<WeightedSpawn>> getAllSpawns() {
        return this.MINION_SPAWN_REGISTRY;
    }

    public Set<WeightedSpawn> getPortalSpawns(IPortalType portalType) {
        return this.MINION_SPAWN_REGISTRY.get(portalType);
    }

    public Set<WeightedSpawn> getPortalSpawns(EntityLivingBase portal) {
        for(IPortalType type : this.MINION_SPAWN_REGISTRY.keySet()) {
            if(type.getPortalClass().equals(portal.getClass())) {
                return this.MINION_SPAWN_REGISTRY.get(type);
            }
        }
        return Collections.emptySet();
    }

    public void registerBossSpawn(Class<? extends EntityLivingBase> entity, int weight) {
        if(entity == null) {
            ThaumicAPIMod.LOGGER.error("Cannot register a null boss entity to spawn from Greater Crimson Portals.");
        } else if(weight <= 0) {
            ThaumicAPIMod.LOGGER.error("Cannot register {} with a boss spawn weight less than or equal to o.", entity);
        } else {
            this.BOSS_SPAWN_REGISTRY.add(new WeightedSpawn(entity, weight));
        }
    }

    public void removeBossSpawn(Class<? extends EntityLivingBase> entity) {
        this.BOSS_SPAWN_REGISTRY.removeIf(spawn -> spawn.getEntityClass().equals(entity));
    }

    public Set<WeightedSpawn> getBossSpawns() {
        return this.BOSS_SPAWN_REGISTRY;
    }

    @Nullable
    public EntityLivingBase getWeightedPortalSpawn(EntityLivingBase portal) {
        Set<WeightedSpawn> spawns = this.getPortalSpawns(portal);
        int totalWeight = spawns.stream().mapToInt(WeightedSpawn::getWeight).sum();
        int rand = portal.getRNG().nextInt(totalWeight);
        for(WeightedSpawn spawn : spawns) {
            if(rand > spawn.getWeight()) {
                rand -= spawn.getWeight();
            } else {
                EntityEntry entry = EntityRegistry.getEntry(spawn.getEntityClass());
                return entry != null ? (EntityLivingBase) entry.newInstance(portal.world) : null;
            }
        }
        return null;
    }

    @Nullable
    public EntityLivingBase getWeightedBossSpawn(EntityLivingBase portal) {
        int totalWeight = this.BOSS_SPAWN_REGISTRY.stream().mapToInt(WeightedSpawn::getWeight).sum();
        int rand = portal.getRNG().nextInt(totalWeight);
        for(WeightedSpawn spawn : this.BOSS_SPAWN_REGISTRY) {
            if(rand > spawn.getWeight()) {
                rand -= spawn.getWeight();
            } else {
                EntityEntry entry = EntityRegistry.getEntry(spawn.getEntityClass());
                return entry != null ? (EntityLivingBase) entry.newInstance(portal.world) : null;
            }
        }
        return null;
    }
}
