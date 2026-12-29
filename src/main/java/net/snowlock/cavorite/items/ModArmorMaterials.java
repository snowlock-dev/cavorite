package net.snowlock.cavorite.items;

import net.snowlock.cavorite.Cavorite;
import net.snowlock.cavorite.tags.ModTags;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAsset;


public class ModArmorMaterials {
    public static final ResourceKey<? extends Registry<EquipmentAsset>> REGISTRY_KEY = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

    public static final ResourceKey<EquipmentAsset> CAVORITE_KEY = ResourceKey.create(REGISTRY_KEY, Identifier.fromNamespaceAndPath(Cavorite.MOD_ID, "cavorite"));

    public static final ArmorMaterial CAVORITE_ARMOR_MATERIAL = new ArmorMaterial(
        200, ArmorMaterials.makeDefense(2, 6, 4, 4, 6), 20, SoundEvents.ARMOR_EQUIP_IRON, 0, 0, ModTags.Items.CAVORITE_REPAIR, CAVORITE_KEY
    );

}