package io.github.csclubuaa.clothing

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item


object ModItems {
    fun register(
        itemKey: ResourceKey<Item>,
        itemFactory: (Item.Properties) -> Item,
        settings: Item.Properties
    ): Item {
        val item = itemFactory(settings.setId(itemKey))
        return Registry.register(BuiltInRegistries.ITEM, itemKey, item)
    }

    val SUSPICIOUS_SUBSTANCE: Item = register(
        ModItemIds.SUSPICIOUS_SUBSTANCE,
        ::Item, // Equivalent to Item::new in Java
        Item.Properties()
    )
    val FABRIC: Item = register(
        ModItemIds.FABRIC,
        ::Item, // Equivalent to Item::new in Java
        Item.Properties()
    )

    fun initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register { creativeTab ->
            creativeTab.accept(SUSPICIOUS_SUBSTANCE)
            creativeTab.accept(FABRIC)
        }
    }
}