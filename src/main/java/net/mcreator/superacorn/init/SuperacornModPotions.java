/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.superacorn.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.core.registries.Registries;

import net.mcreator.superacorn.SuperacornMod;

public class SuperacornModPotions {
	public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, SuperacornMod.MODID);
	public static final DeferredHolder<Potion, Potion> LEAN = REGISTRY.register("lean",
			() -> new Potion("lean", new MobEffectInstance(MobEffects.RESISTANCE, -1, 10, false, true), new MobEffectInstance(MobEffects.SPEED, -1, 10, false, true), new MobEffectInstance(MobEffects.STRENGTH, -1, 10, false, true),
					new MobEffectInstance(MobEffects.SATURATION, 10, 99, false, true), new MobEffectInstance(MobEffects.REGENERATION, 3600, 10, false, true), new MobEffectInstance(MobEffects.NIGHT_VISION, -1, 10, false, true)));
}