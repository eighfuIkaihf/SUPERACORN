/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.superacorn.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.superacorn.item.*;
import net.mcreator.superacorn.SuperacornMod;

import java.util.function.Function;

public class SuperacornModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(SuperacornMod.MODID);
	public static final DeferredItem<Item> STEELINGOT;
	public static final DeferredItem<Item> INSIGNIFICANTMAGICSTONE;
	public static final DeferredItem<Item> LEAN;
	public static final DeferredItem<Item> COCAINE;
	public static final DeferredItem<Item> WEAKMAGICSTONE;
	public static final DeferredItem<Item> MAGICSTONE;
	public static final DeferredItem<Item> RODOFEMBERS;
	public static final DeferredItem<Item> STAFFOFINSTANTTRANSMISSION;
	static {
		STEELINGOT = register("steelingot", SteelingotItem::new);
		INSIGNIFICANTMAGICSTONE = register("insignificantmagicstone", InsignificantmagicstoneItem::new);
		LEAN = register("lean", LeanItem::new);
		COCAINE = register("cocaine", CocaineItem::new);
		WEAKMAGICSTONE = register("weakmagicstone", WeakmagicstoneItem::new);
		MAGICSTONE = register("magicstone", MagicstoneItem::new);
		RODOFEMBERS = register("rodofembers", RodofembersItem::new);
		STAFFOFINSTANTTRANSMISSION = register("staffofinstanttransmission", StaffofinstanttransmissionItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}
}