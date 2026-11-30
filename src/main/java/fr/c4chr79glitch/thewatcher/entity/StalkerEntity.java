package fr.c4chr79glitch.thewatcher.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

/** A zombie-like hunter that vanishes while stalking from a distance. */
public class StalkerEntity extends Zombie {
    public StalkerEntity(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide) {
            boolean stalking = getTarget() != null && distanceToSqr(getTarget()) > 64.0D;
            setInvisible(stalking);
        }
    }

    @Override
    protected boolean isSunSensitive() {
        return false;
    }
}
