/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.superacorn.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.superacorn.SuperacornMod;

@EventBusSubscriber
public class SuperacornModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SuperacornMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(SuperacornModItems.STEELINGOT.get());
			tabData.accept(SuperacornModItems.INSIGNIFICANTMAGICSTONE.get());
			tabData.accept(SuperacornModItems.WEAKMAGICSTONE.get());
			tabData.accept(SuperacornModItems.MAGICSTONE.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
			tabData.accept(SuperacornModItems.LEAN.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(SuperacornModItems.RODOFEMBERS.get());
			tabData.accept(SuperacornModItems.STAFFOFINSTANTTRANSMISSION.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(SuperacornModItems.RODOFEMBERS.get());
		}
	}
}