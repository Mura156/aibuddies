package com.mura.aibuddies;

public enum BuddyProfile {
    LEAFXUP(
        "leafxup",
        "leafxup",
        "Стратег: следит за ресурсами, плавит руду, держит порядок и планирует поход в Энд."
    ),
    WILKA(
        "wilka",
        "wilka",
        "Авантюрист: лезет в драки первым, ищет приключения и устраивает движ."
    );

    private final String id;
    private final String textureName;
    private final String roleDescription;

    BuddyProfile(String id, String textureName, String roleDescription) {
        this.id = id;
        this.textureName = textureName;
        this.roleDescription = roleDescription;
    }

    public String getId() {
        return id;
    }

    public String getTextureName() {
        return textureName;
    }

    public String getRoleDescription() {
        return roleDescription;
    }

    public static BuddyProfile fromName(String name) {
        if ("wilka".equalsIgnoreCase(name)) {
            return WILKA;
        }
        return LEAFXUP;
    }
}