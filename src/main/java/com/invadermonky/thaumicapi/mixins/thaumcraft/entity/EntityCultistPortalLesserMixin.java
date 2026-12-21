package com.invadermonky.thaumicapi.mixins.thaumcraft.entity;

import com.invadermonky.thaumicapi.api.ThaumicAPI;
import com.invadermonky.thaumicapi.api.entity.EnumPortalType;
import com.invadermonky.thaumicapi.api.event.living.CrimsonPortalSpawnEvent;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.entities.monster.cult.EntityCultistPortalLesser;
import thaumcraft.common.lib.SoundsTC;

@Mixin(value = EntityCultistPortalLesser.class, remap = false)
public abstract class EntityCultistPortalLesserMixin extends EntityMob {

    public EntityCultistPortalLesserMixin(World worldIn) {
        super(worldIn);
    }

    @Inject(method = "spawnMinions", at = @At("HEAD"), cancellable = true)
    private void overwriteSpawnMinions(CallbackInfo ci) {
        EntityCultistPortalLesser portal = (EntityCultistPortalLesser) (Object) this;
        EntityLivingBase toSpawn = ThaumicAPI.getCultistPortalRegistry().getWeightedPortalSpawn(this);

        if(toSpawn != null) {
            toSpawn.setPosition(
                    this.posX + this.rand.nextFloat() - this.rand.nextFloat(),
                    this.posY + 0.25,
                    this.posZ + this.rand.nextFloat() - this.rand.nextFloat());

            if(toSpawn instanceof EntityLiving) {
                ((EntityLiving) toSpawn).onInitialSpawn(this.world.getDifficultyForLocation(this.getPosition()), null);
            }

            float portalDamage = (float) (5 + this.rand.nextInt(5));
            CrimsonPortalSpawnEvent event = new CrimsonPortalSpawnEvent(toSpawn, EnumPortalType.LESSER,  portal, portalDamage);
            MinecraftForge.EVENT_BUS.post(event);
            if(!event.isCanceled()) {
                this.world.spawnEntity(toSpawn);
                toSpawn.playSound(SoundsTC.wandfail, 1.0f, 1.0f);

                if(toSpawn instanceof EntityLiving) {
                    ((EntityLiving) toSpawn).spawnExplosionParticle();
                }

                if(event.getPortalDamage() > 0) {
                    this.attackEntityFrom(DamageSource.OUT_OF_WORLD, event.getPortalDamage());
                }
            }
        }
        ci.cancel();
    }
}
