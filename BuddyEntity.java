package com.mura.aibuddies;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.PathfinderMob;
import net.minecraft.world.World;

public class BuddyEntity extends PathfinderMob {
    private BuddyProfile profile = BuddyProfile.LEAFXUP;

    public BuddyEntity(EntityType<? extends PathfinderMob> entityType, World world) {
        super(entityType, world);
    }

    public void setProfile(BuddyProfile profile) {
        this.profile = profile;
        // TODO: задать кастомное отображаемое имя по профилю
    }

    public BuddyProfile getProfile() {
        return profile;
    }

    public static DefaultAttributeContainer.Builder createBuddyAttributes() {
        return PathfinderMob.createMobAttributes()
            .add(EntityAttributes.MAX_HEALTH, 30.0D)
            .add(EntityAttributes.MOVEMENT_SPEED, 0.30D)
            .add(EntityAttributes.ATTACK_DAMAGE, 5.0D);
    }

    @id86240433 (@Override)
    protected void initGoals() {
        // TODO: добавить цели следования за игроком, сбора ресурсов, крафта/плавки и боя
    }

    @id86240433 (@Override)
    public void tick() {
        super.tick();
        // TODO: добавить реакцию на события (урон, руда, портал в Энд, реплики в чат)
    }
}