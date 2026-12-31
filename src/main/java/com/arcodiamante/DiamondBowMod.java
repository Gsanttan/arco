package com.arcodiamante;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public class DiamondBowMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath("diamondbow", "diamond_bow"));
        Item bow = new DiamondBowItem(new Item.Properties()
                .setId(key)
                .durability(1561)
                .enchantable(10)
                .repairable(Items.DIAMOND));
        Registry.register(BuiltInRegistries.ITEM, key, bow);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)
                .register(tab -> tab.accept(bow));
    }
}
