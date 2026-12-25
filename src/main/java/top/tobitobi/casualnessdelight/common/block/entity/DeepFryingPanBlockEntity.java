package top.tobitobi.casualnessdelight.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import top.tobitobi.casualnessdelight.common.block.DeepFryingPanBlock;
import top.tobitobi.casualnessdelight.common.crafting.DeepFryingRecipe;
import top.tobitobi.casualnessdelight.common.registry.ModBlockEntityTypes;
import top.tobitobi.casualnessdelight.common.registry.ModItems;
import top.tobitobi.casualnessdelight.common.registry.ModRecipeTypes;
import vectorwing.farmersdelight.common.block.entity.HeatableBlockEntity;
import vectorwing.farmersdelight.common.block.entity.SyncedBlockEntity;
import vectorwing.farmersdelight.common.registry.ModParticleTypes;
import vectorwing.farmersdelight.common.registry.ModSounds;
import vectorwing.farmersdelight.common.utility.ItemUtils;
import vectorwing.farmersdelight.common.utility.TextUtils;

import javax.annotation.Nullable;
import java.util.Optional;

public class DeepFryingPanBlockEntity extends SyncedBlockEntity implements HeatableBlockEntity {
    private final ItemStackHandler inventory = this.createHandler();
    private int cookingTime;
    private int cookingTimeTotal;
    private ItemStack deepFryingPanStack;
    private int fireAspectLevel;
    private final RecipeManager.CachedCheck<SingleRecipeInput, DeepFryingRecipe> quickCheck;

    public DeepFryingPanBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntityTypes.DEEP_FRYING_PAN.get(), pos, state);
        this.deepFryingPanStack = new ItemStack((ItemLike) ModItems.DEEP_FRYING_PAN.get());
        this.quickCheck = RecipeManager.createCheck(ModRecipeTypes.DEEP_FRYING.get());
    }

    public static void cookingTick(Level level, BlockPos pos, BlockState state, DeepFryingPanBlockEntity deepFryingPan) {
        boolean isHeated = deepFryingPan.isHeated(level, pos);
        if ((Boolean)state.getValue(DeepFryingPanBlock.WATERLOGGED)) {
            if (ItemUtils.doesInventoryHaveItems(deepFryingPan.inventory)) {
                ItemUtils.dropItems(level, pos, deepFryingPan.inventory);
                deepFryingPan.inventoryChanged();
            }
        } else if (isHeated) {
            ItemStack cookingStack = deepFryingPan.getStoredStack();
            if (cookingStack.isEmpty()) {
                deepFryingPan.cookingTime = 0;
            } else {
                deepFryingPan.cookAndOutputItems(cookingStack, level);
            }
        } else if (deepFryingPan.cookingTime > 0) {
            deepFryingPan.cookingTime = Mth.clamp(deepFryingPan.cookingTime - 2, 0, deepFryingPan.cookingTimeTotal);
        }
    }

    public static void animationTick(Level level, BlockPos pos, BlockState state, DeepFryingPanBlockEntity deepFryingPan) {
        if (deepFryingPan.isHeated(level, pos) && deepFryingPan.hasStoredStack()) {
            RandomSource random = level.random;
            if (random.nextFloat() < 0.2F) {
                double x = (double) pos.getX() + 0.5D + (random.nextDouble() * 0.4D - 0.2D);
                double y = (double) pos.getY() + 0.1D;
                double z = (double) pos.getZ() + 0.5D + (random.nextDouble() * 0.4D - 0.2D);
                double motionY = random.nextBoolean() ? 0.015D : 0.005D;
                level.addParticle(ModParticleTypes.STEAM.get(), x, y, z, 0.0D, motionY, 0.0D);
            }

            if (deepFryingPan.fireAspectLevel > 0 && random.nextFloat() < deepFryingPan.fireAspectLevel * 0.05F) {
                double x = (double) pos.getX() + 0.5D + (random.nextDouble() * 0.4D - 0.2D);
                double y = (double) pos.getY() + 0.1D;
                double z = (double) pos.getZ() + 0.5D + (random.nextDouble() * 0.4D - 0.2D);
                double motionX = level.random.nextFloat() - 0.5F;
                double motionY = level.random.nextFloat() * 0.5F + 0.2f;
                double motionZ = level.random.nextFloat() - 0.5F;
                level.addParticle(ParticleTypes.ENCHANTED_HIT, x, y, z, motionX, motionY, motionZ);
            }
        }

    }

    private void cookAndOutputItems(ItemStack cookingStack, Level level) {
        ++cookingTime;
        if (cookingTime >= cookingTimeTotal) {
            Optional<RecipeHolder<DeepFryingRecipe>> recipe = this.getMatchingRecipe(cookingStack);
            if (recipe.isPresent()) {
                ItemStack resultStack = recipe.get().value().assemble(new SingleRecipeInput(cookingStack),level.registryAccess());
                Direction direction = getBlockState().getValue(DeepFryingPanBlock.FACING).getClockWise();
                ItemUtils.spawnItemEntity(level, resultStack.copy(),
                        worldPosition.getX() + 0.5, worldPosition.getY() + 0.3, worldPosition.getZ() + 0.5,
                        direction.getStepX() * 0.08F, 0.25F, direction.getStepZ() * 0.08F);

                cookingTime = 0;
                inventory.extractItem(0, 1, false);
            }
        }
    }

    public boolean isCooking() {
        return isHeated() && hasStoredStack();
    }

    public boolean isHeated() {
        if (level != null) {
            return isHeated(level, worldPosition);
        }
        return false;
    }


    private Optional<RecipeHolder<DeepFryingRecipe>> getMatchingRecipe(ItemStack stack) {
        if (this.level == null) {
            return Optional.empty();
        }

        Optional<RecipeHolder<DeepFryingRecipe>> result =
                this.quickCheck.getRecipeFor(
                        new SingleRecipeInput(stack),
                        this.level
                );

        return result;
    }

    @Override
    public void loadAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.loadAdditional(compound, registries);
        inventory.deserializeNBT(registries, compound.getCompound("Inventory"));
        cookingTime = compound.getInt("CookTime");
        cookingTimeTotal = compound.getInt("CookTimeTotal");
        deepFryingPanStack = ItemStack.parseOptional(registries, compound.getCompound("DeepFryingPan"));
        fireAspectLevel = EnchantmentHelper.getTagEnchantmentLevel(registries.holder(Enchantments.FIRE_ASPECT).get(), deepFryingPanStack);
    }

    @Override
    public void saveAdditional(CompoundTag compound, HolderLookup.Provider registries) {
        super.saveAdditional(compound, registries);
        compound.put("Inventory", inventory.serializeNBT(registries));
        compound.putInt("CookTime", cookingTime);
        compound.putInt("CookTimeTotal", cookingTimeTotal);
        if (!this.deepFryingPanStack.isEmpty()) {
            compound.put("DeepFryingPan", this.deepFryingPanStack.save(registries));
        }
    }

    public ItemStack getDeepFryingPanAsItem() {
        return this.deepFryingPanStack;
    }

    public void setDeepFryingPanItem(ItemStack stack) {
        this.deepFryingPanStack = stack.copy();
        this.fireAspectLevel = EnchantmentHelper.getTagEnchantmentLevel(this.level.registryAccess().holderOrThrow(Enchantments.FIRE_ASPECT), stack);
        this.inventoryChanged();
    }

    public ItemStack addItemToCook(ItemStack addedStack, @Nullable Player player) {
        Optional<RecipeHolder<DeepFryingRecipe>> recipe = this.getMatchingRecipe(addedStack);
        if (recipe.isPresent() && this.getStoredStack().isEmpty()) {
            if ((Boolean)this.getBlockState().getValue(DeepFryingPanBlock.WATERLOGGED)) {
                player.displayClientMessage(TextUtils.getTranslation("block.deep_frying_pan.underwater", new Object[0]), true);
                return addedStack;
            }

            boolean wasEmpty = this.getStoredStack().isEmpty();
            ItemStack remainderStack = this.inventory.insertItem(0, addedStack.copy(), false);
            if (!ItemStack.matches(remainderStack, addedStack)) {
                this.cookingTimeTotal = DeepFryingPanBlock.getDeepFryingCookingTime(((DeepFryingRecipe)((RecipeHolder)recipe.get()).value()).getCookingTime(), this.fireAspectLevel);
                this.cookingTime = 0;
                if (wasEmpty && this.level != null && this.isHeated(this.level, this.worldPosition)) {
                    this.level.playSound((Player)null, (double)((float)this.worldPosition.getX() + 0.5F), (double)((float)this.worldPosition.getY() + 0.5F), (double)((float)this.worldPosition.getZ() + 0.5F), (SoundEvent)ModSounds.BLOCK_SKILLET_ADD_FOOD.get(), SoundSource.BLOCKS, 0.8F, 1.0F);
                }

                return remainderStack;
            }
        } else {
            player.displayClientMessage(TextUtils.getTranslation("block.deep_frying_pan.invalid_item", new Object[0]), true);
        }

        return addedStack;
    }

    public ItemStack removeItem() {
        return inventory.extractItem(0, getStoredStack().getMaxStackSize(), false);
    }

    public IItemHandler getInventory() {
        return inventory;
    }

    public ItemStack getStoredStack() {
        return inventory.getStackInSlot(0);
    }

    public boolean hasStoredStack() {
        return !getStoredStack().isEmpty();
    }

    private ItemStackHandler createHandler() {
        return new ItemStackHandler() {
            protected void onContentsChanged(int slot) {
                DeepFryingPanBlockEntity.this.inventoryChanged();
            }
        };
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
    }
}