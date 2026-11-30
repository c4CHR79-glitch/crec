package fr.c4chr79glitch.thewatcher;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TheWatcher.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class ClientAtmosphere {
    private ClientAtmosphere() { }

    @SubscribeEvent
    public static void tintNightFog(ViewportEvent.ComputeFogColor event) {
        if (event.getCamera().getEntity().level().isNight()) {
            event.setRed(event.getRed() * 0.68F);
            event.setGreen(event.getGreen() * 0.72F);
            event.setBlue(event.getBlue() * 0.82F);
        }
    }
}
