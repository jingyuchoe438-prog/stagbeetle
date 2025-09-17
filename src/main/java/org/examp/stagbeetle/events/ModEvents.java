package org.examp.stagbeetle.events;

import net.minecraft.server.level.ServerPlayer;
import org.examp.stagbeetle.Stagbeetle;
import org.examp.stagbeetle.entity.Deerentity;
import org.examp.stagbeetle.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.List;

@Mod.EventBusSubscriber(modid = Stagbeetle.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {
    private static final int SPAWN_INTERVAL = 3600000;
    private static int spawnTimer = 0;

    @SubscribeEvent
    public static void onWorldTick(TickEvent.LevelTickEvent event) {
        if (event.level == null || event.level.isClientSide) {
            return;
        }

        if (!(event.level instanceof ServerLevel)) {
            return;
        }

        spawnTimer++;

        if (spawnTimer >= SPAWN_INTERVAL) {
            spawnTimer = 0;
            if (event.level.getRandom().nextFloat() < 0.00005f) {
                ServerLevel serverLevel = (ServerLevel) event.level;
                List<ServerPlayer> players = serverLevel.players();
                if (!players.isEmpty()) {
                    Player targetPlayer = players.get(event.level.getRandom().nextInt(players.size()));
                    BlockPos playerPos = targetPlayer.blockPosition();
                    BlockPos spawnPos = new BlockPos(
                            playerPos.getX() + event.level.getRandom().nextInt(100) - 50,
                            playerPos.getY() + event.level.getRandom().nextInt(50) - 25,
                            playerPos.getZ() + event.level.getRandom().nextInt(100) - 50
                    );
                    Deerentity deer = new Deerentity(ModEntities.DEER.get(), serverLevel);
                    deer.setPos(spawnPos.getX(), spawnPos.getY(), spawnPos.getZ());
                    serverLevel.addFreshEntity(deer);
                }
            }
        }
    }
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.DEER.get(), Deerentity.createAttributes().build());
    }
}
@SubscribeEvent
public static void onAnvilUpdate(AnvilUpdateEvent event) {
    if (event.getLeft().getItem() instanceof ArmorItem) {
        if (event.getRight().getItem() == ModItems.STAG_BEETLE_FRAGMENT.get() && event.getRight().getCount() >= 50) {
            ItemStack resultStack = event.getLeft().copy();

            // 갑옷의 방어력을 증가시킵니다 (ArmorItem 클래스에 직접 구현하는 것이 더 좋습니다)
            // 여기서는 예시로 인챈트를 추가합니다.
            resultStack.enchant(Enchantments.BLOCK_PROTECTION, 4);
            resultStack.enchant(Enchantments.MENDING, 1);

            event.setOutput(resultStack);
            event.setCost(30);
            event.setMaterialCost(50);
        }
    }
}