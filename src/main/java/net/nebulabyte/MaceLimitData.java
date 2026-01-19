package net.nebulabyte;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;
import net.minecraft.world.World;
import net.nebulabyte.config.WorldConfig;

public class MaceLimitData extends PersistentState {
    private int macesCrafted = 0;

    // Key for saving data
    private static final String ID = "mace_limit_tracker";

    public static MaceLimitData getServerState(ServerWorld world) {
        // Data is always stored in the Overworld's PersistentStateManager
        return world.getServer().getWorld(World.OVERWORLD).getPersistentStateManager()
                .getOrCreate(getType(), ID);
    }

    public static Type<MaceLimitData> getType() {
        return new Type<>(MaceLimitData::new, MaceLimitData::createFromNbt, null);
    }

    // Default constructor
    public MaceLimitData() {}

    // Method to read NBT
    public static MaceLimitData createFromNbt(NbtCompound tag, RegistryWrapper.WrapperLookup registryLookup) {
        MaceLimitData state = new MaceLimitData();
        state.macesCrafted = tag.getInt("macesCrafted");
        return state;
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        nbt.putInt("macesCrafted", macesCrafted);
        return nbt;
    }

    public boolean isLimitReached() {
        return macesCrafted >= WorldConfig.get().maceLimit;
    }

    public void incrementMaceCount(int amount) {
        this.macesCrafted += amount;
        this.markDirty(); // Tells the game to save this data to disk
    }

    public void incrementMaceCount() {
        this.macesCrafted++;
        this.markDirty(); // Tells the game to save this data to disk
    }


    public void decrementMaceCount(int amount) {
        if (this.macesCrafted-amount >= 0) {
            this.macesCrafted -= amount;
            this.markDirty(); // Tells the game to save this data to disk
        }
        else {
            this.macesCrafted = 0;
            this.markDirty();
        }
    }

    public void decrementMaceCount() {
        if (this.macesCrafted > 0) {
            this.macesCrafted--;
            this.markDirty(); // Tells the game to save this data to disk
        }
    }

    public int getCount() {
        return macesCrafted;
    }
}
