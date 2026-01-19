package net.nebulabyte.components;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.nebulabyte.Skill;
import org.ladysnake.cca.api.v3.component.Component;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;

public interface SkillComponent extends AutoSyncedComponent, Component {
    Skill getSkill();
    void setSkill(Skill skill);
    void update_attributes_based_on_skill();
    void readFromNbt(NbtCompound tag, RegistryWrapper.WrapperLookup wrapperLookup);
    void writeToNbt(NbtCompound tag, RegistryWrapper.WrapperLookup wrapperLookup);
}
