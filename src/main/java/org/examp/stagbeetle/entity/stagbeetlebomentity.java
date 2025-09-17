
package org.examp.stagbeetle.entity;

import org.examp.stagbeetle.registry.ModEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

public class stagbeetleboomentity extends ThrowableItemProjectile {

    public stagbeetleboomentity(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public stagbeetleboomentity(EntityType<? extends ThrowableItemProjectile> entityType, LivingEntity livingEntity, Level level) {
        super(entityType, livingEntity, level);
    }

    @Override
    protected Item getDefaultItem() {
        // 이 투척체가 던져지기 전에 어떤 아이템으로 보이는지 설정합니다.
        // 나중에 사슴이 붐 아이템으로 교체해야 합니다.
        return null;
    }

    @Override
    protected void onHit(HitResult pResult) {
        super.onHit(pResult);

        if (!this.level().isClientSide) {
            this.level().explode(this, this.getX(), this.getY(), this.getZ(), 4.0f, Level.ExplosionInteraction.BLOCK);
            this.discard();
        }
    }
}
