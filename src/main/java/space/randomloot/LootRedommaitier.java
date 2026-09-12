package space.randomloot;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Random;

public class LootRedommaitier implements ModInitializer {
	public static final String MOD_ID = "loot-redommaitier";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static ArrayList<ItemStack> ITEMS = null;
	public static Random RANDOM = new Random();

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LootTableEvents.MODIFY_DROPS.register(id("randomize"), (lootTable, context, drops) -> {
			if (drops.isEmpty()) return;
			drops.clear();
			drops.add(getRandomItem());
		});
	}

	public static ItemStack getRandomItem() {
		if (ITEMS == null) {
			ITEMS = new ArrayList<>();
			BuiltInRegistries.ITEM.forEach(item -> {
				ITEMS.add(item.getDefaultInstance());
			});
		}

		int index = RANDOM.nextInt(0, ITEMS.size() - 1);
		return ITEMS.get(index);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
