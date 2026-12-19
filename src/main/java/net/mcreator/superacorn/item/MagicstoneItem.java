package net.mcreator.superacorn.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class MagicstoneItem extends Item {
	public MagicstoneItem(Item.Properties properties) {
		super(properties.rarity(Rarity.UNCOMMON));
	}
}