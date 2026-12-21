## ThaumicAPI
 ThaumicAPI is a library mod used to standardize and expand a large number of previously hardcoded features in Thaumcraft 6.

### New Features
- Adds [`IInfusionAltarAugment`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/block/IInfusionAltarAugment.java), used to define blocks that, when placed below the infusion pillars, modify the infusion recipe crafting speed and essentia cost. 
- Adds [`ISmelterAuxiliary`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/block/ISmelterAuxiliary.java) and [`ISmelterVent`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/block/ISmelterVent.java), allowing smelter addon creation.
- Adds [`ITaintedBiome`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/biome/ITaintedBiome.java), allowing the creation of biomes that have a minimum amount of flux when they are generated.
- Adds [`@WarpEvent`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/warpevent/WarpEvent.java) functional registry interface and [`IWarpEvent`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/warpevent/IWarpEvent.java) interface allowing the creation of new Thaumcraft Warp Events.
- Adds `/tapi warpevent` command, allowing users to manually trigger specific warp events.
- Adds JEI [`IIngredientType`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/ThaumicAPIJEIPlugin.java) for AspectLists, allowing developers to easily draw aspects into JEI handlers. Includes built-in integration for ThaumicJEI.
- Adds [`ThaumicAPI.getCultistPortalRegistry()`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/ThaumicAPI.java), allowing addition of new entity spawns for Lesser and Greater Crimson Portals.

### Events
- Adds [`CrimsonPortalSpawnEvent`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/event/living/CrimsonPortalSpawnEvent.java) Lesser and Greater events, used to modify entities spawned from Crimson Portals.
- Adds [`PlayerWarpEvent`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/event/player/PlayerWarpEvent.java) Pre and Post events, used to control or cancel warp events.
- Adds [`SustainTaintEvent`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/event/world/SustainTaintEvent.java), used to control when and how taint blocks revert to normal blocks.
- Adds [`TaintFibreSpreadEvent`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/event/world/TaintFibreSpreadEvent.java), used to control taint block spread.

### Helpers
- Adds [`AbstractItemCaster`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/item/AbstractItemCaster.java) casting gauntlet class to allow easy complex gauntlet creation.
- Adds [`AbstractTileEssentiaSmelter`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/tile/AbstractTileEssentiaSmelter.java) for easy Essentia Smelter creation that includes integration for the new `ISmelterAuxiliary` and `ISmelterVent` interfaces.
- Adds [`PlayerMovementAbilityHandler`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/handlers/PlayerMovementAbilityHandler.java) to allow easier creation of movement speed increasing items such as the Boots of the Traveler.
- Adds [`ThaumicAPI#registerInfusionEnchantment()`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/ThaumicAPI.java) helper method for easily registering new Infusion Enchantments.
- Adds [`ThaumicAPI#addVisDiscountToStack()`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/ThaumicAPI.java) helper method for adding Vis Discounts to gear without requiring the `IVisDiscountGear` interface.
- Adds [`ThaumicAPI#addWarpingToStack()`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/ThaumicAPI.java) helper method to easily add Warping to gear.
- Adds [`ThaumicAPI#addInfusionAugmentBlock()`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/api/ThaumicAPI.java) helper method for registering infusion altar cost and speed modifier blocks.

### Thaumcraft Changes:
- Overhauls Thaumcraft warp events to use [`PlayerWarpEvent`](https://github.com/Invadermonky/ThaumicAPI/blob/master/src/main/java/com/invadermonky/thaumicapi/events/PlayerWarpEvent.java) event handler so they can be modified or cancelled.
- Overhauls Thaumcraft Essentia Smelter to use `ISmelterAuxiliary` and `ISmelterVent` interfaces instead of hardcoded block checks.
