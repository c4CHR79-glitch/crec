package fr.c4chr79glitch.thewatcher.registry;

import fr.c4chr79glitch.thewatcher.TheWatcher;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, TheWatcher.MOD_ID);
    public static final RegistryObject<Item> CURSED_SANCTUARY_ITEM = ITEMS.register("cursed_sanctuary",
            () -> new BlockItem(ModBlocks.CURSED_SANCTUARY.get(), new Item.Properties()));

    private ModItems() { }
}
