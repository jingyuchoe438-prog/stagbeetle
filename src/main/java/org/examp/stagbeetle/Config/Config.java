package org.examp.stagbeetle.Config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec.IntValue;

public class Config {

    public static final ForgeConfigSpec COMMON_SPEC;
    public static Common COMMON;

    static {
        COMMON_SPEC = new ForgeConfigSpec.Builder().configure(Common::new).getValue();
    }

    public static class Common {

        public final IntValue DEER_SPAWN_INTERVAL;
        public final ForgeConfigSpec.DoubleValue DEER_SPAWN_CHANCE;

        public Common(ForgeConfigSpec.Builder builder) {
            builder.push("Spawning"); // 섹션 시작

            DEER_SPAWN_INTERVAL = builder
                    .comment("Interval in ticks between deer spawn attempts (20 ticks = 1 second, 50 hours = 3600000 ticks)")
                    .defineInRange("deerSpawnInterval", 3600000, 1, Integer.MAX_VALUE);

            DEER_SPAWN_CHANCE = builder
                    .comment("Chance for the deer to spawn after each interval (0.0 = 0%, 1.0 = 100%)")
                    .defineInRange("deerSpawnChance", 0.00005, 0.0, 1.0);

            builder.pop(); // 섹션 종료
        }
    }
}