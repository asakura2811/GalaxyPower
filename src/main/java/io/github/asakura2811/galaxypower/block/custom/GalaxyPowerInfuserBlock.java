package io.github.asakura2811.galaxypower.block.custom;

import io.github.asakura2811.galaxypower.block.entity.ModBlockEntities;
import io.github.asakura2811.galaxypower.block.entity.custom.GalaxyPowerInfuserBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import static net.minecraft.sounds.SoundEvents.ITEM_PICKUP;
import static net.minecraft.sounds.SoundSource.BLOCKS;
import static net.minecraft.world.Containers.dropItemStack;

public class GalaxyPowerInfuserBlock extends BaseEntityBlock {
    public GalaxyPowerInfuserBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.or(box(2, 0, 2, 14, 8, 14), box(0, 8, 0, 16, 16, 16));
    }

    @Override
    public RenderShape getRenderShape(BlockState pState) {
        return RenderShape.MODEL;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new GalaxyPowerInfuserBlockEntity(pPos, pState);
    }

    @Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pMovedByPiston) {
        if(pState.getBlock() != pNewState.getBlock()) {
            if(pLevel.getBlockEntity(pPos) instanceof GalaxyPowerInfuserBlockEntity galaxyPowerInfuserBlockEntity) {
                galaxyPowerInfuserBlockEntity.drops();
                pLevel.updateNeighbourForOutputSignal(pPos, this);
            }
        }
        super.onRemove(pState, pLevel, pPos, pNewState, pMovedByPiston);
    }

    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos, Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {
        if (pLevel.isClientSide()) {
            return InteractionResult.sidedSuccess(true);
        }

        BlockEntity entity = pLevel.getBlockEntity(pPos);
        if (!(entity instanceof GalaxyPowerInfuserBlockEntity blockEntity)) {
            return InteractionResult.sidedSuccess(false);
        }

        var held = pPlayer.getItemInHand(pHand);

        if (!held.isEmpty() && blockEntity.itemHandler.getStackInSlot(0).isEmpty() && blockEntity.itemHandler.getStackInSlot(1).isEmpty()) {
            var toInsert = held.copy();
            toInsert.setCount(1);
            var remainder = blockEntity.itemHandler.insertItem(0, toInsert, false);
            if (remainder.isEmpty()) {
                held.shrink(1);
                pPlayer.setItemInHand(pHand, held);
                pLevel.playSound(null, pPos, ITEM_PICKUP, BLOCKS, 0.8f, 1.0f);
                blockEntity.setChanged();
                pLevel.sendBlockUpdated(pPos, pState, pState, 3);
                return InteractionResult.sidedSuccess(true);
            }
            return InteractionResult.sidedSuccess(false);
        }

        var extractedOutput = blockEntity.itemHandler.extractItem(1, 1, false);
        if (!extractedOutput.isEmpty()) {
            if (!pPlayer.getInventory().add(extractedOutput)) {
                dropItemStack(pLevel, pPos.getX(), pPos.getY(), pPos.getZ(), extractedOutput);
            }
            pLevel.playSound(null, pPos, ITEM_PICKUP, BLOCKS, 0.8f, 1.0f);
            blockEntity.setChanged();
            pLevel.sendBlockUpdated(pPos, pState, pState, 3);
            return InteractionResult.sidedSuccess(true);
        }

        var extractedInput = blockEntity.itemHandler.extractItem(0, 1, false);
        if (!extractedInput.isEmpty()) {
            if (!pPlayer.getInventory().add(extractedInput)) {
                dropItemStack(pLevel, pPos.getX(), pPos.getY(), pPos.getZ(), extractedInput);
            }
            pLevel.playSound(null, pPos, ITEM_PICKUP, BLOCKS, 0.8f, 1.0f);
            blockEntity.setChanged();
            pLevel.sendBlockUpdated(pPos, pState, pState, 3);
            return InteractionResult.sidedSuccess(true);
        }

        return InteractionResult.sidedSuccess(false);
    }


    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
        if(pLevel.isClientSide()) {
            return null;
        }

        return createTickerHelper(pBlockEntityType, ModBlockEntities.GALAXY_POWER_INFUSER_BLOCK_ENTITY.get(), (pLevel1, pPos, pState1, pBlockEntity) -> pBlockEntity.tick(pLevel1, pPos, pState1));
    }
}
