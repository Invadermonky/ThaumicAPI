package com.invadermonky.thaumicapi.mixins.thaumcraft.world;

import com.invadermonky.thaumicapi.api.biome.ITaintedBiome;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import thaumcraft.common.world.aura.AuraHandler;

@Mixin(value = AuraHandler.class, remap = false)
public class AuraHandlerMixin {

    /**
     * @author Invadermonky
     * @reason Implements the {@link ITaintedBiome} interface functionality directly into the aura generation calculation.
     */
    @Redirect(
            method = "generateAura",
            at = @At(
                    value = "INVOKE",
                    target = "Lthaumcraft/common/world/aura/AuraHandler;addAuraChunk(ILnet/minecraft/world/chunk/Chunk;SFF)V"
            )
    )
    private static void modifyChunkAuraGenerationTAPI(int dim, Chunk chunk, short base, float vis, float flux, @Local(ordinal = 0) Biome biome) {
        if(biome instanceof ITaintedBiome) {
            flux = base * MathHelper.clamp(((ITaintedBiome) biome).getBaseFluxConcentration(), 0, 1.0f);
            vis = base - flux;
            AuraHandler.addAuraChunk(dim, chunk, base, vis, flux);
        }
    }
}
