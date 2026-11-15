package com.sevensix.armor;

import com.sevensix.SevensixMod;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;

import static com.sevensix.items.Items.REPAIRS_CHOCOLATE_TOOL;

public class ChocolateArmor {
    public static final int BASE_DURABILITY = 37;
    public static final ResourceKey<EquipmentAsset> CHOCOLATE_ARMOR_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, SevensixMod.id("chocolate_armor"));
    public static final ArmorMaterial INSTANCE = new ArmorMaterial(BASE_DURABILITY, Map.of(ArmorType.HELMET,91, ArmorType.CHESTPLATE,91,ArmorType.LEGGINGS, 91, ArmorType.BOOTS,91,ArmorType.BODY, 91), 91, SoundEvents.ARMOR_EQUIP_NETHERITE, 91.0F, 1.0F, REPAIRS_CHOCOLATE_TOOL, CHOCOLATE_ARMOR_KEY);

}
