package com.example.coinbow;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class CoinItem extends Item {
    public CoinItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (level instanceof ServerLevel serverLevel) {
            CoinEntity coin = new CoinEntity(ModEntities.COIN, serverLevel);
            coin.setItem(stack.copyWithCount(1));
            coin.setOwner(player);
            coin.setPos(player.getX(), player.getEyeY() - 0.2, player.getZ());

            Vec3 look = player.getLookAngle();
            Vec3 move = player.getDeltaMovement();
            coin.setDeltaMovement(
                    look.x * 0.2 + move.x,
                    0.42 + move.y,
                    look.z * 0.2 + move.z);

            serverLevel.addFreshEntity(coin);
            serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.8f, 1.6f);
        }

        // Монетка не расходуется: она бесконечная
        return InteractionResult.SUCCESS;
    }
}
