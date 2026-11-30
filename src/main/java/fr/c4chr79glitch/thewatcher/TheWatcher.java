package fr.c4chr79glitch.thewatcher;

import fr.c4chr79glitch.thewatcher.registry.ModBlocks;
import fr.c4chr79glitch.thewatcher.registry.ModEntities;
import fr.c4chr79glitch.thewatcher.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TheWatcher.MOD_ID)
public final class TheWatcher {
    public static final String MOD_ID = "thewatcher";

    public TheWatcher() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModEntities.ENTITY_TYPES.register(modBus);
    }
}
