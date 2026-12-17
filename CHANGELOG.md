# Changelog

## 1.21.1-4.0.31

### Added

- Pitcher Plant: the vanilla pitcher plant is now an AgriCraft crop, planted on crop sticks from a Pitcher Pod. It has 8 growth stages, yields cyan dye (1 to 2, 75% chance), and the Plant Clipper gives a Pitcher Plant flower 50% of the time. It grows in summer, at light 10 or higher, on wet, slightly acidic, nutrient-rich soil. It can also be bred by crossing a Torchflower with a Blue Orchid (50% mutation chance).
- Occultism compatibility (NeoForge) ([#10](https://github.com/Vivoxti/AgriCraft-ReReloaded/issues/10)): the Foliot Farmer now harvests AgriCraft crops, on crop sticks or planted directly. Mature plants give their normal genetic harvest products and return to the species' post-harvest stage; crop sticks, seeds and unripe plants are left untouched. Before, the farmer ignored AgriCraft crops entirely.

### Fixed

- With FTB Ultimine installed, the Plant Clipper and the rakes work on fully grown AgriCraft crops again. Ultimine's single-crop harvesting took every right click on a mature crop, whatever the player held, so the clipper harvested instead of clipping and the rakes harvested instead of removing weeds. AgriCraft crops are now in Ultimine's `ftbultimine:single_crop_harvesting_blacklist` tag; an empty-hand right click still harvests through AgriCraft, and Ultimine's mass harvesting with its key held is unchanged.

## 1.21.1-4.0.30

### Added

- Crop sticks can be submerged in fluids from other mods, not only water and lava. List the fluid ids in the new `core.fluidloggable_fluids` option (for example `["somemod:quicksilver"]`), pour a bucket of that fluid into the crop sticks, and require it in a plant's `fluid_condition`, so a magical crop can grow only in quicksilver. The list is read at game start, so changes need a restart, and the server and clients must use the same list: a client with a different list is disconnected with a message naming both lists. Each listed fluid adds 816 crop block states. With the list empty (the default) the crop block is unchanged. Removing a fluid from the list later leaves crops that held it dry.

### Fixed

- A plant that requires a fluid no longer counts as fertile while standing in lava; it burns, as in the original AgriCraft.
- A bucket poured into crop sticks that already hold a fluid is no longer emptied into nothing; it pours next to them. A bucket of a fluid the crop sticks can't hold also pours next to them instead of breaking them.
- A Create open-ended pipe drains crop sticks submerged in lava (or an extra fluid) instead of pulling from them endlessly.
- JEI's recipe transfer ("+" button) now uses AgriCraft seeds for recipes that take any seed, such as the Journal or other recipes with `#c:seeds`. Before, JEI reported the seed as missing even with AgriCraft seeds in the inventory. Looking up a seed's recipes in JEI still shows only that plant's recipes.

## 1.21.1-4.0.29

### Changed

- The Gain stat now improves the Plant Clipper ([#8](https://github.com/Vivoxti/AgriCraft-ReReloaded/issues/8)). When a clipping roll yields nothing, Gain gives it a second chance of `(Gain − 1) / 9`: Gain 1 keeps the plant's own chance (about 25% for vanilla flowers), Gain 4 gives 50%, Gain 7 gives 75% and Gain 10 always yields at least one item. The crop still returns to its first stage after every clip. Controlled by the new `core.clipping_uses_gain` option (default `true`); set it to `false` for the original AgriCraft behaviour, where Gain does not affect clipping.

## 1.21.1-4.0.28

### Added

- Create: Integrated Farming compatibility (NeoForge, Create: Integrated Farming 1.3.0+): the Vacuum Harvester, both placed as a block and mounted on a contraption, now harvests AgriCraft crops, on crop sticks or planted directly. Mature plants give their normal genetic harvest products and return to the species' post-harvest stage; unripe plants, crop sticks and empty sticks are left untouched. Before, the Vacuum Harvester ignored AgriCraft crops entirely.

### Fixed

- Harvesting, clipping or raking no longer crashes the server when a plant or weed product points to an empty item tag (for example a modpack that emptied `#agricraft:nuggets/copper` while unifying nuggets) or to an unknown item. That product is skipped, the rest of the harvest works normally, and AgriCraft logs one warning naming the empty tag.

## 1.21.1-4.0.27

### Added

- Added `core.load_default_plants` (default `true`). Set it to `false` to stop AgriCraft from loading its built-in plants and mutations (vanilla crops and AgriCraft's own resource crops), so modpacks can ship a fully custom crop set from a datapack. Soils, weeds, fertilizers and the mod compatibility packs are unaffected, and datapack files that override a built-in plant id still load. The option is read when a world loads.

## 1.21.1-4.0.26

### Added

- Added `compat.create_harvester_reverts_growth` (default `true`, NeoForge with Create). When a Create Mechanical Harvester passes over an AgriCraft crop that is not mature yet, it sets the crop and its weeds back one growth stage, as before. Set the option to `false` to leave unripe crops untouched; mature crops are harvested either way.

### Fixed

- Create harvesters no longer stall in front of crops on crop sticks while `core.crop_sticks_collide` is enabled. Harvesters now move through AgriCraft crop blocks, including empty sticks, without breaking them; players and mobs still collide with the sticks.

## 1.21.1-4.0.25

### Fixed

- AgriCraft seeds can be fed to animals again. They count as their vanilla seed item for animal food and tempt tags: chickens breed on wheat, beetroot, melon, pumpkin and torchflower seeds, parrots can be tamed, and sniffers, pigs, rabbits, foxes, pandas, turtles, camels, striders and hoglins accept their matching seeds. Villagers and recipes still see the AgriCraft seed item.
- The seed bag stores seeds again instead of deleting them. Inserting, extracting, planting from the bag and changing its sorter are now saved on the bag, and identical seeds share one entry.
- Sneak + scroll with a seed bag in the main hand changes its sorter again, on both NeoForge and Fabric. The choice is saved on the server and shown in the action bar; all seven sorters are available from the start.
- `/agricraft_seed` no longer disconnects the player after giving the seed. Its chat reply now uses the plant's name.

## 1.21.1-4.0.24

### Added

- Added `compat.mysticalagriculture_cloning` (default `false`) to allow Mystical Agriculture crops to spread from one mature parent when enabled. Normal Fertility selection and spread chance still apply.

### Fixed

- Clippers no longer reset a plant's growth when it has no clipping products. Immature plants now display a separate message explaining that they need to mature first.

## 1.21.1-4.0.23

### Fixed

- NeoForge: AgriCraft seeds can be composted again. The compostable data map now uses `seed_compost_value`, including disabling composting at zero, and retains the configured value after a data-pack reload.

## 1.21.1-4.0.22

### Fixed

- Crop-stick selection and collision shapes now match the updated models, including the shifted crossbars and the depth of the vertical posts.

### Changed

- Updated wooden, iron and obsidian crop-stick models, block textures and item icons using the revised artwork based on [12lewisFTW's contribution](https://github.com/Vivoxti/AgriCraft-ReReloaded/pull/6).
- Revised the crafting recipes for clippers, both hand rakes, hollow irrigation channels, magnifying glasses, seed analyzers, sprinklers and gardening trowels. Hollow channels now craft in batches of three; magnifying glasses and trowels fit the inventory crafting grid.

### Credits

- Thanks to [12lewisFTW](https://github.com/12lewisFTW) for the crop-stick model and texture redesign, updated crafting recipes, and earlier sprinkler artwork. Their original PR commits are preserved in the project history.

## 1.21.1-4.0.21

### Fixed

- Clippers in the offhand now clip AgriCraft plants instead of triggering ordinary harvesting with the main hand. Main-hand planting, fertilizer and rake actions retain priority, and empty-handed harvesting remains available.

### Changed

- Updated the sprinkler body, rotating blades and inventory model to use the model and texture contributed by [12lewisFTW](https://github.com/Vivoxti/AgriCraft-ReReloaded/issues/3). Blade geometry and UVs now come from a resource-pack model on both NeoForge and Fabric.

## 1.21.1-4.0.20

### Added

- Optional NeoForge integration with **Starfield Pastoral 0.6.3fix1**, covering all 50 supported native seed types while preserving Starfield's crop models, daily calendar, watering, seasons, quality and farming rules.
- Native seeds can be planted into single crop sticks. Wooden, iron and obsidian sticks can be attached to existing native crops, rendered around their roots and removed with sneak + empty hand. One-shot harvesting retains empty sticks; removal and giant formation return materials once.
- All six AgriCraft genes work with native crops: growth, gain, strength, resistance, fertility and mutativity. Maximum growth halves positive phase/regrow durations with upward rounding; maximum gain doubles primary produce. Maximum strength removes infertile-soil growth delays; maximum resistance grants three days of out-of-season survival with growth paused.
- Native crop breeding on empty double sticks, seed analysis, trowel transfers and inspection through the magnifying glass, Jade and The One Probe. Native seeds and their components remain intact. Different species require explicit mutation recipes; no new species recipes are shipped.
- AgriCraft irrigation for native farmland and garden pots, using the existing water budget, range and obstacle rules.
- Genome inheritance through native produce and the seed maker, including direct replanting of harvested coffee beans. Native mixed/ancient/foreign seed outcomes and artisan goods retain their original behavior.
- Native crop harvesting through AgriCraft automation, Create, Industrial Foregoing and PneumaticCraft, preserving quality, side products and crop transitions without duplicate rewards.
- Support for native multipart crops, seasonal wild-seed forage and all five native giants. Giant formation chance and giant harvest rewards retain Starfield's original rules.
- English and Russian translations for native crop inspection and compatibility settings.

### Fixed

- Sprinklers now save consumed water and partial sweep progress, and avoid loading neighbouring chunks during irrigation.
- Seed Analyzer validates menu access and seed transfers while retaining native genomes and item components.
- Native crop snapshots clear correctly after distant teleports, chunk unloads and reconnects.
- Stick materials returned by native giants spawn above the full giant shape, so they remain collectible after cutting it.
- Fixed missing Jade setting translations when returning to the menu after disconnecting.
- Mod links and the NeoForge update checker now point to this fork and its Minecraft 1.21.1 releases.

### Compatibility and limits

- Minecraft **1.21.1**, **NeoForge** and **Fabric**. Starfield integration is NeoForge-only and activates only for the verified **0.6.3fix1** release with `compat.starfield` enabled. Missing or unverified Starfield installs no native gameplay, tick, rendering or inspection callbacks.
- Native Starfield-to-AgriSeed conversion, native seed-bag storage, unsupported rake/clipper actions and automated forage/giant harvesting remain unavailable. An external inventory that accepts produce and then throws cannot be rolled back by AgriCraft.
- Starfield and its assets are not bundled. Development tests, diagnostics and test resources are excluded from the release JARs.

## 1.21.1-4.0.19

### Added

- Built-in Croptopia compatibility for all 58 farmland crops on NeoForge and Fabric, enabled automatically when Croptopia is installed. Seeds support conversion, analysis, AgriCraft genes, planting, and harvesting using Croptopia's crop models and produce. No new species mutation recipes are included; fruit trees are outside this pack's scope.
- Optional The One Probe integration on NeoForge. AgriCraft plants, including datapack crops, now show their growth percentage; extended mode also shows species and visible gene stats.

## 1.21.1-4.0.18

### Added

- Added Simplified Chinese (`zh_cn`) localization for the base mod and all crop translations in the Biomes O' Plenty, Farmer's Delight, Immersive Engineering, Mystical Agriculture, and Pam's HarvestCraft 2 compatibility packs.

### Fixed

- Fixed the Pam's HarvestCraft 2 eggplant seed translation key and duplicated "Seeds" in mustard and sesame seed names.

## 1.21.1-4.0.17

### Fixed

- Clippers now perform plant clipping instead of triggering the crop's normal right-click harvest. Supported mature flowers once again drop their configured clipping product and return to their initial growth stage.
- Disabling Mystical Agriculture compatibility now prevents Mystical Agriculture seeds from being converted into AgriCraft seeds on both NeoForge and Fabric.

### Mystical Agriculture compatibility

- Added a dedicated `compat.mysticalagriculture` configuration option.
- AgriCraft crops now respect Mystical Agriculture's `requiresEffectiveFarmland` setting. When enabled, Mystical Agriculture crops require farmland matching their tier.

## 1.21.1-4.0.15

- ADDED: Iron and obsidian crop sticks now resist weeds taking root (30% and 60% less likely respectively), on top of their existing lava fire-resistance; shown as an item tooltip

## 1.21.1-4.0.14

- FIXED: Trowel silently failing to store a picked-up plant's genome/growth stage (and `AgriGenomeProviderItem.setGenome` in general), because the NBT tag mutation was applied to a detached copy that was never written back onto the item stack — the trowel would report success on pickup but say "there is nothing here to plant" afterwards

## 1.21.1-4.0.13

- ADDED: `mutation_chance_multiplier` config option, scaling the fertility-based base chance for a crop to be picked as a cross-breeding/cloning parent (default 1.2, i.e. +20%)

## 1.21.1-4.0.12

- CHANGED: Seed Analyzer stat labels now keep a 5px safety margin from the panel edge once shrunk to fit

## 1.21.1-4.0.11

- CHANGED: Magnifying glass tooltip max width increased by 30% to fit longer condition messages
- CHANGED: The "needs a specific block" condition line now always renders last among unmet growth conditions, and its intro line is shown before the block riddle instead of the riddle alone
- FIXED: Seed Analyzer stat labels (e.g. "Mutativity") overflowing past the GUI panel on longer translations by shrinking them to fit instead
- FIXED: Journal introduction pages — "Newly Ported Features" moved from page 2 to page 3, to declutter page 2
- FIXED: Journal "Plant Breeding Genetics" title overflowing on a single line on longer translations; it now wraps
- FIXED: Mutation page showing a pink/black missing-texture icon for undiscovered parents/results on Fabric instead of the proper unknown-plant icon

## 1.21.1-4.0.10

- ADDED: Magnifying glass now tells you whether a soil property needs to be higher or lower (e.g. "too dry, needs more moisture") instead of a generic mismatch message
- ADDED: Ore-requiring plants now show a short riddle hinting at the required block instead of a generic "needs a specific block" message
- ADDED: Line wrapping for the magnifying glass overlay tooltip so longer condition messages no longer run off-screen
- ADDED: Full Russian (ru_ru) and Ukrainian (uk_ua) translations
- ADDED: Irrigation system ported to 1.21.1 (tanks, channels, hollow channels, channel valves, sprinklers), with fluid capability support on NeoForge
- ADDED: Greenhouses ported to 1.21.1 (greenhouse monitor, season bypass and configurable growth bonus inside greenhouses)
- ADDED: Decorative grates ported to 1.21.1 (three positions per block, waterlogging, vines, climbable)
- ADDED: Grass loot modifier ported from the official 1.21 branch (grass has a chance to drop agricraft seeds, NeoForge)
- ADDED: Re-enabled Mystical Agriculture, Industrial Foregoing and PneumaticCraft: Repressurized compat plugins against their 1.21.1 builds
- ADDED: Irrigation and greenhouse config categories
- FIXED: datagen aborting on missing textures of optional compat mods, which left the built jar without plants/soils/mutations data
- FIXED: maintains_farmland block tag was in the pre-1.21 `tags/blocks` folder and was silently ignored

## 1.20.1-4.0.6

- ADDED: PNC:R Harvesting Drones support (PiotrO15)
- ADDED: Industrial Foregoing support (PiotrO15)
- FIXED: annotate emi plugin with EmiEntrypoint (unilock)
- FIXED: reduce particles when breaking crop sticks (PiotrO15)
- FIXED: crop blocks not being horn harvestable in forge (PiotrO15)
- FIXED: typos in mutations jsons (Wyrdix)
- FIXED: Crash when using the clipper via automation (joakime)
- FIXED: typos in pamhc2crops mutations jsons (Minerofmillions)

## 1.20.1-4.0.5

- FIXED: crash when mystical agriculture is not present

## 1.20.1-4.0.4

- FIXED: server crash because client only code is called
- FIXED: crash when fertilizing empty crop sticks

## 1.20.1-4.0.3

- ADDED: Config option to toggle enabling Agricraft's mod compatibility datapacks/resourcepacks by default (unilock)
- ADDED: Allow lavalogging of crops (unilock)
- ADDED: allow marking plants as fireproof (unilock)
- ADDED: Botania plants datapack (PiotrO15)
- ADDED: Mystical Agriculture plants compatibility (PiotrO15, Ketheroth)
- ADDED: Farmer's Delight plants compatibility (PiotrO15)
- ADDED: Botania compat (unilock, Ketheroth)
- CHANGED: iron and obsidian crop sticks are now fireproof and wooden crop sticks brun in lava (unilock)
- CHANGED: renamed clipProducts to clip_products in plant json
- FIXED: wrong light level used (unilock)
- FIXED: unmet growth conditions are not displayed in the tooltips
- FIXED: the vanilla seed conversion doesn't respect the seed.override_planting field in the plant json
- FIXED: plant modifiers are not used
- FIXED: seed analyzer interactions bugs (oitsjustjose)

## 1.20.1-4.0.2-beta

- ADDED: WTHIT plugin (unilock)
- CHANGED: allow harvesting crops with items in hand (unilock)
- FIXED: crash bonemealing empty crops (unilock)
- FIXED: only add nbt to item produces when it's not empty (unilock)
- FIXED: item tags for recipes (unilock)
- FIXED: crash when accessing server side registry from client (unilock)
- FIXED: crop sticks block translation key (unilock)

## 1.20.1-4.0.1-beta

- backport 1.20.4-4.0.1-beta to minecraft 1.20.1 (unilock)
