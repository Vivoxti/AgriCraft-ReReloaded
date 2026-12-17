# Occultism: Foliot Farmer fields

Since 4.0.31 this **NeoForge** module lets Occultism's **Foliot Farmer** harvest ready AgriCraft crops. It applies automatically when Occultism is installed; there is no setting to turn it off. The verified release environment used Occultism **1.21.1-neoforge-1.228.0**.

## Farm setup

Summon the farmer with Occultism's own ritual and give it a work area that covers the crop beds, as for vanilla crops. AgriCraft crops count wherever AgriCraft accepts them: on crop sticks or planted directly, and on any soil the plant grows on, not only farmland. Each crop needs at least one free side so the farmer can walk up to it, so leave paths or irrigation channels between rows.

A crop is ready for the farmer when it is ready for a player's right click. The farmer uses AgriCraft's harvest action rather than breaking the block: mature plants drop the same [Gain trials](https://github.com/Vivoxti/AgriCraft-ReReloaded/wiki/Genes-and-Balance) as a manual harvest and return to their authored post-harvest stage, while the crop sticks, the seed and its genome stay in place. Unripe plants and empty crop sticks are skipped. Like with vanilla crops, the farmer harvests every ready crop within two blocks of the one it walked to.

## Collecting the produce

Harvested items drop on the ground. Occultism's farmer only picks up items tagged as seeds or crops (`c:seeds`, `c:crops`) and delivers them to its deposit target. Other products, such as the Pitcher Plant's cyan dye or flowers from mutation crops, stay on the ground: catch them with hoppers or another collection setup.

## Limits

The farmer does not plant, breed, clip, rake weeds or water crops; it only harvests. Native [Starfield](https://github.com/Vivoxti/AgriCraft-ReReloaded/wiki/Starfield-Pastoral) crops keep their own blocks and are not harvested by this route. Spirit lifetime, work area size and deposit handling remain Occultism's own mechanics.

If a ready crop is ignored, check that it is inside the work area, that one of its four sides is free to stand on, and that it is actually mature (a tall crop can look large before its last stage). See [Configuration and Troubleshooting](https://github.com/Vivoxti/AgriCraft-ReReloaded/wiki/Configuration-and-Troubleshooting).

An automated client run let a farmer work AgriCraft wheat on crop sticks and planted directly, and a Pitcher Plant, next to vanilla wheat; see the [4.0.31 release verification](https://github.com/Vivoxti/AgriCraft-ReReloaded/blob/4.0.31/docs/releases/4.0.31-VALIDATION.md).

## Basis of this guide

Defaults refer to AgriCraft ReReloaded **4.0.31**, Minecraft **1.21.1**. Modpacks can override data and settings. [Farmer crop check](https://github.com/Vivoxti/AgriCraft-ReReloaded/blob/c7d3c29278ba0cce30337ae6fd544c8a6c3274b4/neoforge/src/main/java/com/agricraft/agricraft/mixin/neoforge/occultism/NearestCropSensorMixin.java) · [Farmer harvest](https://github.com/Vivoxti/AgriCraft-ReReloaded/blob/c7d3c29278ba0cce30337ae6fd544c8a6c3274b4/neoforge/src/main/java/com/agricraft/agricraft/mixin/neoforge/occultism/HarvestCropBehaviourMixin.java).
