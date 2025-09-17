package org.examp.stagbeetle.registry;

import org.examp.stagbeetle.Stagbeetle;
import org.examp.stagbeetle.entity.Deerentity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Stagbeetle.MOD_ID);

    public static final RegistryObject<EntityType<Deerentity>> DEER =
            ENTITIES.register("deer", () -> EntityType.Builder.of(Deerentity::new, MobCategory.CREATURE)
                    .sized(0.6f, 1.8f)
                    .build(ResourceLocation.fromNamespaceAndPath(Stagbeetle.MOD_ID, "deer").toString()));
}