package com.invadermonky.thaumicapi.api.biome;

/**
 * Used to define biomes that have a minimum amount of flux by default. Biomes that implement
 * this interface will automatically apply needed changes when new chunks are generated.
 */
public interface ITaintedBiome {

    /**
     * Returns the flux concentration, as a percentage of base Aura, that will naturally occur
     * within a biome.
     */
    float getBaseFluxConcentration();
}
