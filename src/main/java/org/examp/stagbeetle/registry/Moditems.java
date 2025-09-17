package org.examp.stagbeetle.registry;

import net.minecraftforge.registries.RegistryObject;
import org.examp.stagbeetle.Stagbeetle;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class Moditems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Stagbeetle.MOD_ID);

    // 여기에 여러분의 아이템을 등록할 코드를 추가합니다.
    // ModItems.java

    public static final RegistryObject<Item> STAG_BEETLE_FRAGMENT = ITEMS.register("stag_beetle_fragment",
            () -> new Item(new Item.Properties()));
}
// 사슴이 붐 아이템 등록
public static final RegistryObject<Item> STAG_BEETLE_BOOM = ITEMS.register("stag_beetle_boom",
        () -> new Item(new Item.Properties()));

// 갑옷 재질(Armor Material) 정의
public static final ArmorMaterial STAG_BEETLE_ARMOR = new ArmorMaterial(
        "stag_beetle_armor", // 재질 이름
        45, // 내구도 배율 (다이아몬드는 33)
        new int[] { 10, 25, 11 , 5 }, // 방어력 (투구, 흉갑, 각반, 부츠)
        15, // 인챈트 가능성
        SoundEvents.ARMOR_EQUIP_GENERIC, // 착용 사운드
        0.0F, // 인성 (Toughness)
        0.0F, // 방어력 감소율 (Knockback resistance)
        () -> Ingredient.of(STAG_BEETLE_FRAGMENT.get()) // 수리 재료
);

// 각 갑옷 아이템 등록
public static final RegistryObject<Item> STAG_BEETLE_HELMET = ITEMS.register("stag_beetle_helmet",
        () -> new ArmorItem(STAG_BEETLE_ARMOR, ArmorItem.Type.HELMET, new Item.Properties()));

public static final RegistryObject<Item> STAG_BEETLE_CHESTPLATE = ITEMS.register("stag_beetle_chestplate",
        () -> new ArmorItem(STAG_BEETLE_ARMOR, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

public static final RegistryObject<Item> STAG_BEETLE_LEGGINGS = ITEMS.register("stag_beetle_leggings",
        () -> new ArmorItem(STAG_BEETLE_ARMOR, ArmorItem.Type.LEGGINGS, new Item.Properties()));

public static final RegistryObject<Item> STAG_BEETLE_BOOTS = ITEMS.register("stag_beetle_boots",
        () -> new ArmorItem(STAG_BEETLE_ARMOR, ArmorItem.Type.BOOTS, new Item.Properties()));