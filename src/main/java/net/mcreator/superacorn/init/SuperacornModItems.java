/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.superacorn.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.superacorn.item.BbcItem;
import net.mcreator.superacorn.SuperacornMod;

import java.util.function.Function;

public class SuperacornModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(SuperacornMod.MODID);
	public static final DeferredItem<Item> BBC;
	static {
		BBC = register("bbc", BbcItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}
}