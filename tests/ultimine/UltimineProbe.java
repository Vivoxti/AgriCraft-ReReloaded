package ultimineprobe;

import com.agricraft.agricraft.api.AgriApi;
import com.agricraft.agricraft.api.crop.AgriCrop;
import com.agricraft.agricraft.api.crop.AgriGrowthStage;
import com.agricraft.agricraft.api.genetic.AgriGenome;
import com.agricraft.agricraft.common.block.CropBlock;
import com.agricraft.agricraft.common.block.CropState;
import com.agricraft.agricraft.common.registry.ModBlocks;
import com.agricraft.agricraft.common.registry.ModItems;
import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Separate test mod for FTB Ultimine compatibility. Never included in a production source set.
 * <p>
 * FTB Ultimine's single-crop harvesting cancels right clicks on fully grown AgriCraft crops before the block or the
 * held item can react, which breaks the clipper and the rakes. AgriCraft ships the block tag
 * {@code ftbultimine:single_crop_harvesting_blacklist} to opt out. The probe checks both states of that tag:
 * with the tag, clipper/rake/empty hand behave as in plain AgriCraft; without it (control run, tag wiped by a
 * datapack), Ultimine must intercept the clicks again, which proves the probe detects the conflict.
 */
@Mod("ultimineprobe")
public final class UltimineProbe {
	private static final BlockPos POS = new BlockPos(0, 101, 0);
	private static final TagKey<Block> BLACKLIST = TagKey.create(Registries.BLOCK,
			ResourceLocation.fromNamespaceAndPath("ftbultimine", "single_crop_harvesting_blacklist"));
	private static final List<String> REPORT = new ArrayList<>();
	private static boolean lastCanceled;

	public UltimineProbe() {
		NeoForge.EVENT_BUS.addListener(UltimineProbe::run);
		// Sees the final state of the event after every other listener, FTB Ultimine (via Architectury) included.
		NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, true, PlayerInteractEvent.RightClickBlock.class,
				event -> lastCanceled = event.isCanceled());
	}

	private static void check(boolean condition, String message) {
		if (!condition) throw new AssertionError(message);
		REPORT.add("PASS " + message);
	}

	/** Mature poppy with Gain 10, so a successful clip always drops a flower. */
	private static AgriCrop setup(ServerLevel level, boolean weeds) throws Exception {
		clearDrops(level);
		level.setBlock(POS, Blocks.AIR.defaultBlockState(), 3);
		level.setBlock(POS.below(), Blocks.FARMLAND.defaultBlockState(), 3);
		level.setBlock(POS, ModBlocks.CROP.get().defaultBlockState().setValue(CropBlock.CROP_STATE, CropState.SINGLE_STICKS), 3);
		AgriCrop crop = AgriApi.getCrop(level, POS).orElseThrow();
		StringBuilder genes = new StringBuilder("species:{dom:\"minecraft:poppy\",rec:\"minecraft:poppy\"}");
		for (String stat : List.of("gain", "growth", "strength", "resistance", "fertility", "mutativity")) {
			int value = stat.equals("gain") ? 10 : 1;
			genes.append(',').append(stat).append(":{dom:").append(value).append(",rec:").append(value).append('}');
		}
		crop.plantGenome(AgriGenome.fromNBT(TagParser.parseTag("{genes:{" + genes + "}}")));
		crop.setGrowthStage(new AgriGrowthStage(7, 8));
		if (weeds) {
			crop.setWeed("agricraft:weed", AgriApi.getWeed("agricraft:weed", level.registryAccess()).orElseThrow());
		}
		if (!crop.isFullyGrown() || crop.hasWeeds() != weeds) throw new AssertionError("crop setup failed");
		return crop;
	}

	private static void clearDrops(ServerLevel level) {
		level.getEntitiesOfClass(ItemEntity.class, new AABB(POS).inflate(4)).forEach(ItemEntity::discard);
	}

	private static int drops(ServerLevel level) {
		return level.getEntitiesOfClass(ItemEntity.class, new AABB(POS).inflate(4)).stream()
				.mapToInt(item -> item.getItem().getCount()).sum();
	}

	private static InteractionResult click(FakePlayer player, ServerLevel level, ItemStack held) {
		lastCanceled = false;
		player.setItemInHand(InteractionHand.MAIN_HAND, held);
		return player.gameMode.useItemOn(player, level, player.getMainHandItem(), InteractionHand.MAIN_HAND,
				new BlockHitResult(Vec3.atCenterOf(POS), Direction.UP, POS, false));
	}

	private static void run(ServerStartedEvent event) {
		var server = event.getServer();
		try {
			var level = server.overworld();
			level.getChunk(POS);
			var player = new FakePlayer(level, new GameProfile(UUID.nameUUIDFromBytes("ultimineprobe".getBytes()), "UltimineProbe"));
			player.setGameMode(GameType.SURVIVAL);
			player.setPos(0.5, 101, 2.5);

			check(ModList.get().isLoaded("ftbultimine"), "FTB Ultimine is loaded");
			boolean tagged = ModBlocks.CROP.get().defaultBlockState().is(BLACKLIST);
			REPORT.add("MODE " + (tagged ? "TAGGED (agricraft:crop is in the blacklist)" : "CONTROL (blacklist tag wiped)"));

			// 1. Clipper on a mature flower.
			AgriCrop crop = setup(level, false);
			InteractionResult result = click(player, level, new ItemStack(ModItems.CLIPPER.get()));
			REPORT.add("INFO clipper: result=" + result + " canceled=" + lastCanceled + " stage=" + crop.getGrowthStage().index() + " drops=" + drops(level));
			if (tagged) {
				check(!lastCanceled, "clipper: right click is not canceled by Ultimine");
				check(result.consumesAction() && crop.getGrowthStage().index() == 0 && drops(level) > 0,
						"clipper: flower is clipped, crop reset, flower dropped");
			} else {
				check(lastCanceled, "control: Ultimine cancels the clipper click");
			}

			// 2. Iron rake on a mature crop with weeds.
			crop = setup(level, true);
			result = click(player, level, new ItemStack(ModItems.IRON_RAKE.get()));
			REPORT.add("INFO iron rake: result=" + result + " canceled=" + lastCanceled + " weeds=" + crop.hasWeeds() + " stage=" + crop.getGrowthStage().index());
			if (tagged) {
				check(!lastCanceled, "iron rake: right click is not canceled by Ultimine");
				check(result.consumesAction() && !crop.hasWeeds() && crop.getGrowthStage().index() == 7,
						"iron rake: weeds removed, mature plant left untouched");
			} else {
				check(lastCanceled && crop.getGrowthStage().index() != 7,
						"control: Ultimine harvests the plant instead of raking");
			}

			// 3. Empty hand on a mature crop: harvesting must keep working with the tag (via AgriCraft itself).
			crop = setup(level, false);
			result = click(player, level, ItemStack.EMPTY);
			REPORT.add("INFO empty hand: result=" + result + " canceled=" + lastCanceled + " stage=" + crop.getGrowthStage().index() + " drops=" + drops(level));
			check(crop.getGrowthStage().index() != 7 && drops(level) > 0, "empty hand: mature crop is harvested");
			if (tagged) {
				check(!lastCanceled, "empty hand: harvested by AgriCraft, not by Ultimine");
			} else {
				check(lastCanceled, "control: empty-hand harvest is done by Ultimine");
			}

			REPORT.add("RESULT all checks passed");
		} catch (Throwable failure) {
			REPORT.add("FAIL " + failure);
			failure.printStackTrace();
		} finally {
			try {
				Files.write(Path.of("ultimine-results.txt"), REPORT);
			} catch (Exception failure) {
				failure.printStackTrace();
			}
			REPORT.forEach(System.out::println);
			server.halt(false);
		}
	}
}
