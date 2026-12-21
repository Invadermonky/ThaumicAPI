# Changelog
## [1.4.2]
### Changed
- Changed `CultistPortalRegistry` methods to make retrieving non-portal boss spawns easier

---

## [1.4.1]
### Changed
- Changed `CultistPortalRegistry` methods to make retrieving non-portal spawns easier

---

## [1.4.0]
### Added
- Added overhauled Crimson Portal spawn handling. You can now register new entity spawns for lesser and greater crimson portals using `ThaumicAPI.getCultistPortalRegistry()`
- Added `CrimsonPortalSpawnEvent`, fired whenever an entity is spawned by a Crimson Portal

---

## [1.3.1]
### Added
- Added checks and error messages for invalid infusion altar augment values
### Changed
- Changed the order of infusion altar augments so registered values can override `IInfusionAltarAugment` values
### Fixed
- Fixed mixin remap issue preventing infusion altar augments working in obfuscated environments

---

## [1.3.0]
### Added
- Added missing warp event vignette (screen darkening effect) whenever a warp event fires.
- Added `ITaintedBiome` for defining biomes that should generate with a minimum amount of flux.
- Added `IInfusionAltarAgument` and `ThaumicAPI#addInfusionAugmentBlock(Block,int,float)` used to define blocks that modify infusion altar crafting speed and essentia cost.
- Added `SustainTaintEvent` for controlling when and how taint taint blocks revert to normal blocks.
- Added `TaintFibreSpreadEvent` for controlling taint spread in the world.
### Changed
- The warp event heartbeat sound effect is now controlled from a check within the `IWarpEvent` interface. No changes are needed for existing warp events.
- Moved `PlayerWarpEvent` to API to maintain event standards

---

## [1.2.0]
### Added
- Added `ThamicAPIClient` for api access to client-side methods
- Added `IDyeableItem` interface for easy dyeable item creation
- Added `AbstractItemCasterDyeable` to assist with creation of dyable caster items
- Added prebuilt dyeable item dyeing recipe using the `IDyeableItem` interface
- Added generic dyeable caster gauntlet models
- Added Research Category list retrieval to `ThaumicAPI` class. (Prevents retrieving research categories that have no registered research)
### Fixed
- Fixed `AbstractTileEssentiaSmelter` incorrectly calculating actual flux when decreased by an Auxiliary Venting Port
- Fixed missing heartbeat sound effect when warp events fire

---

## [1.1.4]
### Fixed
- Fixed ThaumicAPI breaking Multiblocked's AspectList JEI display

---

## [1.1.3]
### Fixed
- Fixed registry crash when loaded with Multiblocked

---

## [1.1.2]
### Fixed
- Fixed broken `AbstractItemCaster` logic when picking blocks for the exchange focus

---

## [1.1.1]
### Changed
- Clicking on Aspects in JEI in cheat mode now give players an essentia jar filled with that aspect (courtesy of [roidrole](https://github.com/roidrole))
- Modified `AbstractTileEssentiaSmelter` to allow fuel insertion from bottom and item insertion from sides
### Removed
- Removed vis discount support for mainhand and offhand to fix exploit

---

## [1.1.0]
### Added
- Added NBTTagCompound support for Vis Discount items
- Added vis discount support for items held in mainhand or offhand
- Added helper method for adding Vis Discount to items `ThaumicAPI#addWarpingToStack(ItemStack, int)` or by adding the `TC.VISDISCOUNT` integer NBT tag to the ItemStack tag compound
- Added helper method for adding Warping to items `ThaumicAPI#addVisDiscountToStack(ItemStack, int)`

---

## [1.0.2]
### Fixed
- Fixed edge case Warp Event crash

---

## [1.0.1]
### Fixed
- Fixed JEI crash with Modular Machinery: Community Edition

---

## [1.0.0]
### Added
- Initial Release