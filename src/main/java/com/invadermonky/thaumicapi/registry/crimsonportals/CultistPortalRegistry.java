package com.invadermonky.thaumicapi.registry.crimsonportals;

import com.invadermonky.thaumicapi.ThaumicAPIMod;
import com.invadermonky.thaumicapi.api.entity.EnumPortalType;
import com.invadermonky.thaumicapi.api.entity.IPortalType;
import com.invadermonky.thaumicapi.utils.misc.WeightedSpawn;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.entities.monster.boss.EntityCultistLeader;
import thaumcraft.common.entities.monster.cult.EntityCultistCleric;
import thaumcraft.common.entities.monster.cult.EntityCultistKnight;

import java.util.*;

public class CultistPortalRegistry {
    private static final CultistPortalRegistry INSTANCE = new CultistPortalRegistry();

    private final Map<IPortalType, Set<WeightedSpawn>> MINION_SPAWN_REGISTRY = new HashMap<>();
    private final Set<WeightedSpawn> BOSS_SPAWN_REGISTRY = new HashSet<>();

    public CultistPortalRegistry() {
        this.registerThaumcraftSpawn(EntityCultistKnight.class, 33);
        this.registerThaumcraftSpawn(EntityCultistCleric.class, 67);
        this.registerGreaterPortalBoss(EntityCultistLeader.class, 80);
    }

    public static CultistPortalRegistry getInstance() {
        return INSTANCE;
    }

    public void registerCustomPortalSpawn(IPortalType portalType, Class<? extends EntityLivingBase> entity, int weight) {
        if(entity == null) {
            ThaumicAPIMod.LOGGER.error("Cannot register a null entity to spawn from crimson portals.");
        } else if(weight <= 0) {
            ThaumicAPIMod.LOGGER.error("Cannot register {} with a spawn weight less than or equal to o.", entity);
        } else {
            this.MINION_SPAWN_REGISTRY.putIfAbsent(portalType, new HashSet<>());
            this.MINION_SPAWN_REGISTRY.get(portalType).add(new WeightedSpawn(entity, weight));
        }
    }

    public void registerSpawn(EnumPortalType portalType, Class<? extends EntityLivingBase> entity, int weight) {
        this.registerCustomPortalSpawn(portalType, entity, weight);
    }

    public void registerThaumcraftSpawn(Class<? extends EntityLivingBase> entity, int weight) {
        this.registerSpawn(EnumPortalType.LESSER, entity, weight);
        this.registerSpawn(EnumPortalType.GREATER, entity, weight);
    }

    public void removeSpawn(IPortalType portalType, Class<? extends EntityLivingBase> entity) {
        this.MINION_SPAWN_REGISTRY.getOrDefault(portalType, Collections.emptySet()).removeIf(spawn -> spawn.getEntityClass().equals(entity));
    }

    public void removeThaumcraftSpawn(Class<? extends EntityLivingBase> entity) {
        this.removeSpawn(EnumPortalType.LESSER, entity);
        this.removeSpawn(EnumPortalType.GREATER, entity);
    }

    public IPortalType getPortalType(EntityLivingBase portal) {
        for(IPortalType type : this.MINION_SPAWN_REGISTRY.keySet()) {
            if(type.getPortalClass().equals(portal.getClass())) {
                return type;
            }
        }
        return EnumPortalType.LESSER;
    }

    public Map<IPortalType, Set<WeightedSpawn>> getAllSpawns() {
        return this.MINION_SPAWN_REGISTRY;
    }

    public Set<WeightedSpawn> getPortalSpawns(IPortalType portalType) {
        return this.MINION_SPAWN_REGISTRY.getOrDefault(portalType, Collections.emptySet());
    }

    public void registerGreaterPortalBoss(Class<? extends EntityLivingBase> entity, int weight) {
        if(entity == null) {
            ThaumicAPIMod.LOGGER.error("Cannot register a null boss entity to spawn from Greater Crimson Portals.");
        } else if(weight <= 0) {
            ThaumicAPIMod.LOGGER.error("Cannot register {} with a boss spawn weight less than or equal to 0.", entity);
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
    public EntityLivingBase getWeightedPortalSpawn(IPortalType type, World world) {
        Set<WeightedSpawn> spawns = this.getPortalSpawns(type);
        int totalWeight = spawns.stream().mapToInt(WeightedSpawn::getWeight).sum();
        int rand = world.rand.nextInt(totalWeight);
        for(WeightedSpawn spawn : spawns) {
            if(rand > spawn.getWeight()) {
                rand -= spawn.getWeight();
            } else {
                EntityEntry entry = EntityRegistry.getEntry(spawn.getEntityClass());
                return entry != null ? (EntityLivingBase) entry.newInstance(world) : null;
            }
        }
        return null;
    }

    @Nullable
    public EntityLivingBase getWeightedPortalSpawn(EntityLivingBase portal) {
        IPortalType type = this.getPortalType(portal);
        return this.getWeightedPortalSpawn(type, portal.world);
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
