package teste.modid
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item
import net.minecraft.world.item.Rarity
import net.minecraft.world.item.ToolMaterial

object ModItems {
    //criar o item "frostbite_greatsword"
    private val frostbite_greatsword = ResourceKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath("teste", "frostbite_greatsword")
    )
    //propriedades da espada "frostbite greatsword"
    val FROSTBITE_GREATSWORD: Item = Registry.register(
        BuiltInRegistries.ITEM, frostbite_greatsword, Item(
            Item.Properties()
                .setId(frostbite_greatsword)
                .rarity(Rarity.COMMON)
                .sword(ToolMaterial.DIAMOND, 14.0f, -5.0f)
        )
    )


    //criar o item "frosted sword"
    private val frosted_sword = ResourceKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath("teste", "frosted_sword")
    )
    //propriedades da espada "frosted sword"
    val FROSTED_SWORD: Item = Registry.register(
        BuiltInRegistries.ITEM, frosted_sword, Item(
            Item.Properties()
                .setId(frosted_sword)
                .rarity(Rarity.COMMON)
                .sword(ToolMaterial.STONE,3.5f, 1.3f)
        )
    )


    //criar o item "ice stick)
    private val ice_stick = ResourceKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath("teste", "ice_stick")
    )
    //propriedades do "ice stick"
    val ICE_STICK: Item = Registry.register(
        BuiltInRegistries.ITEM, ice_stick, Item(
            Item.Properties()
                .setId(ice_stick)
                .stacksTo(64)
        )
    )
    fun initiate() {}
}