package io.github.csclubuaa.clothing

import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item

object ModItemIds {
    fun create(name: String): ResourceKey<Item> {
        return ResourceKey.create(Registries.ITEM, Clothing.id(name))
    }

    val SUSPICIOUS_SUBSTANCE: ResourceKey<Item> = create("suspicious_substance")
    val FABRIC: ResourceKey<Item> = create("fabric")
}