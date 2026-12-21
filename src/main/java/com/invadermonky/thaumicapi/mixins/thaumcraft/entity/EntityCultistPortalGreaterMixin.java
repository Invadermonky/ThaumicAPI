package com.invadermonky.thaumicapi.mixins.thaumcraft.entity;

import com.invadermonky.thaumicapi.api.ThaumicAPI;
import com.invadermonky.thaumicapi.api.entity.EnumPortalType;
import com.invadermonky.thaumicapi.api.event.living.CrimsonPortalSpawnEvent;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.entities.monster.boss.EntityCultistPortalGreater;
import thaumcraft.common.lib.SoundsTC;

@Mixin(value = EntityCultistPortalGreater.class, remap = false)
public abstract class EntityCultistPortalGreaterMixin extends EntityMob {

    @Shadow int stage;

    public EntityCultistPortalGreaterMixin(World worldIn) {
        super(worldIn);
    }

    @Inject(method = "spawnMinions", at = @At("HEAD"), cancellable = true)
    private void overwriteSpawnMinionsTAPI(CallbackInfo ci) {
        EntityCultistPortalGreater portal = (EntityCultistPortalGreater) (Object) this;
        EntityLivingBase toSpawn = ThaumicAPI.getCultistPortalRegistry().getWeightedPortalSpawn(this);

        if(toSpawn != null) {
            float portalDamage = this.stage > 13 ? (float) (5 + this.rand.nextInt(5)) : 0;
            this.thaumicAPI$spawnEntity(toSpawn, portalDamage);
        }
        ci.cancel();
    }

    @Inject(method = "spawnBoss", at = @At("HEAD"), cancellable = true)
    private void injectBossSpawnEventTAPI(CallbackInfo ci) {
        EntityLivingBase toSpawn = ThaumicAPI.getCultistPortalRegistry().getWeightedBossSpawn(this.world);

        if(toSpawn != null) {
            if(toSpawn instanceof EntityCreature) {
                ((EntityCreature) toSpawn).setHomePosAndDistance(this.getPosition(), 32);
            }
            this.thaumicAPI$spawnEntity(toSpawn, 0);
        }
        ci.cancel();
    }

    @Unique
    private void thaumicAPI$spawnEntity(EntityLivingBase entityLiving, float portalDamage) {
        EntityCultistPortalGreater portal = (EntityCultistPortalGreater) (Object) this;

        entityLiving.setPosition(
                this.posX + (double) this.rand.nextFloat() - (double) this.rand.nextFloat(),
                this.posY + (double) 0.25F,
                this.posZ + (double) this.rand.nextFloat() - (double) this.rand.nextFloat()
        );

        if(entityLiving instanceof EntityLiving) {
            ((EntityLiving) entityLiving).onInitialSpawn(this.world.getDifficultyForLocation(new BlockPos(entityLiving.getPosition())),  null);
        }

        CrimsonPortalSpawnEvent event = new CrimsonPortalSpawnEvent(entityLiving, EnumPortalType.GREATER, portal, portalDamage);
        if(!MinecraftForge.EVENT_BUS.post(event)) {
            this.world.spawnEntity(entityLiving);
            entityLiving.playSound(SoundsTC.wandfail, 1.0F, 1.0F);
            if(entityLiving instanceof EntityLiving) {
                ((EntityLiving) entityLiving).spawnExplosionParticle();
            }

            if(event.getPortalDamage() > 0) {
                this.attackEntityFrom(DamageSource.OUT_OF_WORLD, event.getPortalDamage());
            }
        }
    }
}
