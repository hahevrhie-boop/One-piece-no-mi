package com.example.onepiecenomi.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class HitoHitoItem extends Item {
    public HitoHitoItem(Properties props) { super(props); }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof Player player && !level.isClientSide) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 6000, 1));
            player.addEffect(new MobEffectInstance(MobEffects.JUMP, 6000, 1));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 6000, 0));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 6000, 0));
        }
        return super.finishUsingItem(stack, level, entity);
    }
}
