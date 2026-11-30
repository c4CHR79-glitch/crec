package fr.c4chr79glitch.thewatcher.registry;

import fr.c4chr79glitch.thewatcher.TheWatcher;
import fr.c4chr79glitch.thewatcher.world.CursedSanctuaryBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = TheWatcher.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, TheWatcher.MOD_ID);
    public static final RegistryObject<Block> CURSED_SANCTUARY = BLOCKS.register("cursed_sanctuary",
            () -> new CursedSanctuaryBlock(Block.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS)));

    private ModBlocks() { }

    @SubscribeEvent
    public static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.DECORATIONS) {
            event.accept(ModItems.CURSED_SANCTUARY_ITEM);
        }
    }
}
