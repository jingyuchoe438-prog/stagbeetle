package org.examp.stagbeetle.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import org.examp.stagbeetle.registry.Moditems;

public class Deerentity extends PathfinderMob {

    public Deerentity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return LivingEntity.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 1.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D);
    }
}
@Override
protected void dropCustomDeathLoot(DamageSource pSource, int pLooting, boolean pKilledByPlayer) {
    super.dropCustomDeathLoot(pSource, pLooting, pKilledByPlayer);

    // 플레이어에 의해 죽었을 경우에만 드롭
    if (pKilledByPlayer) {
        // 사슴이 조각 1개 드롭
        this.spawnAtLocation(ModItems.STAG_BEETLE_FRAGMENT.get());
    }
}
