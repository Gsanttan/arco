package com.arcodiamante;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

public class DiamondBowItem extends BowItem {
    // 20 ticks = arco totalmente puxado
    private static final int FULL_DRAW = 20;
    // Intervalo entre disparos (20 ticks = 1 segundo)
    private static final int COOLDOWN = 8;

    public DiamondBowItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        player.startUsingItem(hand);
        // super: dispara agora, sem passar pelo releaseUsing vazio abaixo
        boolean shot = super.releaseUsing(stack, level, player, getUseDuration(stack, player) - FULL_DRAW);
        if (!shot) {
            player.stopUsingItem();
            return InteractionResult.FAIL;
        }
        player.getCooldowns().addCooldown(stack, COOLDOWN);
        // O item continua "em uso" até soltar o botão, então segurar não repete o tiro
        return InteractionResult.CONSUME;
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int remainingTime) {
        // Soltar o botão não dispara outra flecha
        return false;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }

    // Evita que o arco abaixe e suba na mão quando o desgaste muda, escondendo a animação
    @Override
    public boolean allowComponentsUpdateAnimation(Player player, InteractionHand hand, ItemStack oldStack, ItemStack newStack) {
        return false;
    }
}
