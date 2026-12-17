# Configuration and troubleshooting

AgriCraft stores its settings in **`config/agricraft.jsonc`**, using [Resourceful Config](https://github.com/Vivoxti/AgriCraft-ReReloaded/wiki/Resourceful-Config). Names below are `category.entry` paths into that file, not command names. Defaults refer to **4.0.31**; a server or modpack may intentionally change them. Restart after changes to integration activation, stat bounds or automatic pack registration.

## Crop activation and conversion

| Setting | Default | Effect |
|---|---|---|
| `core.register_packs_by_default` | `true` | Enables automatic compatibility packs when their source mod is present |
| `core.load_default_plants` | `true` | When false, AgriCraft's built-in plants and mutations (vanilla crops and AgriCraft resource crops) are not loaded; soils, weeds, fertilizers, compatibility packs and datapack plants still load. Applies on world load |
| `core.override_vanilla_farming` | `true` | Allows the native-seed planting interception/conversion path |
| `core.converts_seed_only_in_analyzer` | `false` | When override is active, limits that conversion path to the analyzer if set true |
| `core.plant_off_crop_sticks` | `true` | Allows AgriCraft seeds to be planted outside existing sticks |
| `core.only_mature_seed_drops` | `false` | When true, only mature ordinary crops drop seeds |
| `core.clipping_uses_gain` | `true` | Added in 4.0.29. Gain raises the clipper's chance to yield: Gain 1 keeps the plant's own clipping chance, Gain 10 always yields at least one item. `false` restores the original AgriCraft behaviour, where Gain does not affect clipping |

Analyzer conversion remains the clearest way to obtain a known AgriCraft seed before planting. A supported native Starfield seed follows the separate native module and retains its item identity; it is not an ordinary conversion-pack seed.

## Breeding and speed

| Setting | Default | Balance role |
|---|---|---|
| `core.only_fertile_crops_spread` | `false` | If true, parent candidates must also pass fertility conditions |
| `core.allow_fertilizer_mutation` | `true` | Allows an applicable fertilizer to trigger breeding on cross crops |
| `core.clone_mutations` | `false` | Clones preserve both alleles unless enabled |
| `core.mutation_chance_multiplier` | `1.2` | Multiplies the parent-selection threshold based on Fertility |
| `core.growth_multiplier` | `1.0` | Scales the Growth-stat bonus in ordinary crop growth rolls |

The growth formula is `soil × (base + Growth × bonus × multiplier)`. Setting the multiplier to zero removes that bonus; it does not remove the base growth chance. The mutation multiplier is not a blanket multiplication of every species recipe chance. See [Genes and Balance](https://github.com/Vivoxti/AgriCraft-ReReloaded/wiki/Genes-and-Balance) for exact rolls.

Each of `gain`, `growth`, `strength`, `resistance`, `fertility` and `mutativity` has `stats.<name>_min=1`, `stats.<name>_max=10` and `stats.<name>_hidden=false`. Hiding affects displayed information, not whether the gene exists. Equal bounds freeze breeding at that value. Native Starfield normalizes bonuses against the bounds; ordinary formulas use the expressed value directly where specified.

## Weeds and handling

| Setting | Default |
|---|---|
| `core.disable_weeds` | `false` |
| `core.mature_weeds_kill_plants` | `true` |
| `core.weeds_spreading` | `true` |
| `core.weeds_destroy_crop_sticks` | `false` |
| `core.disable_fertilizer_weeds` | `true` |
| `core.raking_drops_items` | `true` |
| `core.crop_sticks_prevent_trampling` | `true` |
| `core.crop_sticks_collide` | `true` |
| `core.fluidloggable_fluids` | `[]` |
| `core.seed_compost_value` | `0.3` |

Since 4.0.30 crop sticks can be submerged in other mods' fluids, not only water and lava. List the fluid ids in **`core.fluidloggable_fluids`** (for example `["somemod:quicksilver"]`), pour a bucket of that fluid into the crop sticks and require it in a plant's `fluid_condition`. The list is read at game start, so changes need a restart, and the server and every client must use the same list: a client with a different list is disconnected with a message naming both lists. Each listed fluid adds 816 crop block states. Removing a fluid later leaves crops that held it dry. See [Crops in water, lava and other fluids](https://github.com/Vivoxti/AgriCraft-ReReloaded/wiki/Fluid-Crops) for a full example.

`core.seed_compost_value` is the chance that one AgriCraft seed adds a layer to a composter; `0` makes seeds non-compostable.

The actual raking option is **`core.raking_drops_items`**. Crop-stick trampling protection does not promise that the underlying farmland itself cannot turn to dirt. These ordinary weed settings do not create weeds on native Starfield crops.

Ordinary seed bags default to 64 seeds and an enchantment cost of 10 levels. The file key is spelled **`core.seed_bag_capactity`** in this release, with that existing spelling. Do not silently substitute `capacity` when editing the file. Native Starfield seeds are not supported as converted seed-bag contents. Hold a seed bag in the main hand, sneak and scroll the mouse wheel to change how its contents are sorted; the bag plants and releases its first seed under the current sorter.

## Native compatibility switches

| Setting | Default | Relevant scope |
|---|---|---|
| `compat.starfield` | `true` | Verified Starfield 0.6.3fix1 on NeoForge |
| `compat.mysticalagriculture` | `true` | Mystical Agriculture activation and NeoForge native farmland checks |
| `compat.mysticalagriculture_cloning` | `false` | Added in 4.0.24. Allows one-parent cloning for Mystical Agriculture crops when compatibility is enabled; retains maturity, Fertility and spread chance checks |
| `compat.industrialforegoing` | `true` | NeoForge Plant Gatherer adapter |
| `compat.pneumaticcraft` | `true` | NeoForge harvesting-drone adapter |
| `compat.create_harvester_reverts_growth` | `true` | Added in 4.0.26. NeoForge Create harvesters set unripe ordinary crops back one stage; `false` leaves them untouched |

There is no active `compat.create` on/off switch, `compat.botania` or REI integration switch. A setting's existence alone does not add a loader-specific implementation to Fabric. The separate [irrigation and greenhouse guide](https://github.com/Vivoxti/AgriCraft-ReReloaded/wiki/Soil-Irrigation-and-Greenhouses) documents capacities, actual sprinkler water use and enclosure defaults.

## Commands

Both commands need operator permission (level 2).

| Command | Effect |
|---|---|
| `/agricraft_seed <plant>` | Gives a seed of that plant with every stat at 1, e.g. `/agricraft_seed minecraft:wheat` |
| `/agricraft_seed <plant> all <1-10>` | Gives a seed with every stat at the given value |
| `/agricraft_seed <plant> distinct <values>` | Gives a seed with separate stat values joined by `-`, in the order fertility, gain, growth, mutativity, resistance, strength, e.g. `distinct 5-10-8-1-1-3`; missing values are 1 |
| `/agricraft_dump <plants\|soils\|mutations\|fertilizers\|complexities>` | Prints the loaded ids of that registry to the game console output, useful when writing datapacks |

## Diagnose by symptom

| Symptom | Check first |
|---|---|
| Source seed does not convert | Exact supported seed item, loaded source mod, enabled crop data, analyzer input; BOP flowers may have no native seed input |
| Compatible crop is missing from a viewer | Loaded plant registry, required native items/addons and viewer plugin; native Starfield is outside ordinary custom categories |
| Ordinary plant does not grow | Soil, light, weeds and special block/tier requirements; Growth cannot bypass them |
| Ordinary crops regress under Create | Harvest passes are reaching immature crops; schedule passes for maturity or set `compat.create_harvester_reverts_growth` to `false` |
| Native Starfield has no genes | NeoForge, exact verified Starfield release, `compat.starfield`, restart; inspect with the actual native tool/provider |
| Native plant has water but no extra immediate stage | Irrigation waters; it does not advance Starfield's daily calendar |
| Drone harvests but chest is empty | Ground drops, pickup step, delivery/export step, filters and cargo capacity |
| Gatherer ignores a crop | Maturity, range, power, storage, compatibility switch and native access gates |
| Seasonal tags appear ineffective | Serene Seasons/Fabric Seasons adapters are unrestricted in this release |
| A harvest is missing one product and the log warns about an empty tag | A datapack or unification mod emptied that item tag (for example `#agricraft:nuggets/copper`). Since 4.0.28 the product is skipped instead of crashing; put an item back into the tag or override the plant |
| A plant in submerged crop sticks withers | Its requirement doesn't match the fluid around it; see [Crops in water, lava and other fluids](https://github.com/Vivoxti/AgriCraft-ReReloaded/wiki/Fluid-Crops) |
| JEI's **+** button says a seed is missing | Update to 4.0.30 or newer; older versions didn't match AgriCraft seeds to "any seed" recipe slots |
| With FTB Ultimine, the clipper or a rake harvests a mature crop instead | Update to 4.0.31 or newer; check that a datapack does not replace the `ftbultimine:single_crop_harvesting_blacklist` block tag without `agricraft:crop` |
| Occultism's farmer ignores AgriCraft crops | Update to 4.0.31 or newer (NeoForge); the crop must be mature, inside the work area and have a free side to stand on; see [Occultism](https://github.com/Vivoxti/AgriCraft-ReReloaded/wiki/Occultism) |

Back up the world before changing installed mods or native integration versions. If reporting a problem, include AgriCraft/source-mod versions, loader, relevant settings, the exact crop/item, the action taken and what happened. For native plants, include the season, soil/location and whether it was a tall crop, forage or giant. Logs help distinguish missing data from an actual harvest failure.

## Basis of this guide

Defaults refer to AgriCraft ReReloaded **4.0.31**, Minecraft **1.21.1**. Modpacks can override data and settings. [Core defaults](https://github.com/Vivoxti/AgriCraft-ReReloaded/blob/6d6935f09e749923566ff0de3d0c76e0da5b3c4c/common/src/main/java/com/agricraft/agricraft/api/config/CoreConfig.java) · [Compatibility switches](https://github.com/Vivoxti/AgriCraft-ReReloaded/blob/6d6935f09e749923566ff0de3d0c76e0da5b3c4c/common/src/main/java/com/agricraft/agricraft/api/config/CompatConfig.java) · [Stat options](https://github.com/Vivoxti/AgriCraft-ReReloaded/blob/6d6935f09e749923566ff0de3d0c76e0da5b3c4c/common/src/main/java/com/agricraft/agricraft/api/config/StatsConfig.java).
