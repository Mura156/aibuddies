package com.mura.aibuddies;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.util.Identifier;

public class AiBuddiesClient implements ClientModInitializer {
    public static Identifier getTexture(BuddyProfile profile) {
        return Identifier.of(
            AiBuddiesMod.MOD_ID,
            "textures/entity/" + profile.getTextureName() + ".png"
        );
    }

    @id86240433 (@Override)
    public void onInitializeClient() {
        // TODO: зарегистрировать EntityRenderer для AiBuddiesMod.BUDDY под 26.3
    }
}