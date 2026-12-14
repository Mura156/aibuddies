package com.mura.aibuddies;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AiBuddiesMod implements ModInitializer {
    public static final String MOD_ID = "aibuddies";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final EntityType<BuddyEntity> BUDDY = Registry.register(
        Registries.ENTITY_TYPE,
        Identifier.of(MOD_ID, "buddy"),
        EntityType.Builder.create(BuddyEntity::new, SpawnGroup.CREATURE)
            .dimensions(0.6f, 1.8f)
            .build()
    );

    @id86240433 (@Override)
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(BUDDY, BuddyEntity.createBuddyAttributes());
        LOGGER.info("AI Buddies initialized");
    }
}