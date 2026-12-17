# FTB Ultimine compatibility probe

FTB Ultimine's single-crop harvesting (`single_crop_harvesting`, on by default) handles right clicks on fully grown AgriCraft crops through its built-in AgriCraft integration. It harvests the crop and cancels the click no matter what the player holds, so the clipper and the rakes never get to run. AgriCraft opts out by adding `agricraft:crop` to the block tag `ftbultimine:single_crop_harvesting_blacklist` (`common/src/main/resources/data/ftbultimine/tags/block/`). Mass harvesting with the Ultimine key held is unaffected.

Compile `UltimineProbe.java` against the NeoForge development classpath and the AgriCraft production jar under test, then package it as a separate mod with ID `ultimineprobe`. Run in a disposable Minecraft 1.21.1 / NeoForge 21.1.226 instance (integrated server is fine) with Resourceful Config 3.0.11, FTB Ultimine 2101.1.16, FTB Library 2101.1.41 and Architectury 13.0.12.

On server start a survival fake player right-clicks a mature Gain 10 poppy through `ServerPlayerGameMode.useItemOn` with the clipper, with the iron rake (crop with weeds), and with an empty hand. A lowest-priority listener records whether the `RightClickBlock` event ended up canceled. The probe writes `ultimine-results.txt` and halts the server.

- With the tag (normal run): no click is canceled; the clipper clips and drops the flower, the rake removes the weeds and leaves the mature plant, the empty hand harvests through AgriCraft.
- Control run: a world datapack replaces the tag with an empty list. Ultimine must cancel every click and harvest the plant (the rake leaves the weeds), which proves the probe detects the conflict.

Test classes must remain outside production source sets.
