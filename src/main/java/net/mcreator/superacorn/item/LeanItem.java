package net.mcreator.superacorn.item;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.superacorn.procedures.LeanRightclickedProcedure;

public class LeanItem extends Item {
	public LeanItem(Item.Properties properties) {
		super(properties.rarity(Rarity.EPIC).durability(5).fireResistant().food((new FoodProperties.Builder()).nutrition(77).saturationModifier(7.7f).alwaysEdible().build(), Consumables.DEFAULT_DRINK));
	}

	@Override
	public boolean isCorrectToolForDrops(ItemStack itemstack, BlockState state) {
		return true;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		LeanRightclickedProcedure.execute(entity);
		return retval;
	}
}