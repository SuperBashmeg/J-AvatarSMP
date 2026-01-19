package net.nebulabyte.components;

import net.minecraft.util.Identifier;
import net.nebulabyte.J_AvatarSMP;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentInitializer;
import org.ladysnake.cca.api.v3.entity.RespawnCopyStrategy;

public class MyComponents implements EntityComponentInitializer {
    public static final ComponentKey<SkillComponent> SKILL = ComponentRegistry.getOrCreate(Identifier.of(J_AvatarSMP.MOD_ID, "skill"), SkillComponent.class);

    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerForPlayers(SKILL, PlayerSkillComponent::new, RespawnCopyStrategy.ALWAYS_COPY);
    }
}
