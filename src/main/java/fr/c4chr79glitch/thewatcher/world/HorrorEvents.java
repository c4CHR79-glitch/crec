
package fr.c4chr79glitch.thewatcher.world;

import fr.c4chr79glitch.thewatcher.TheWatcher;
import fr.c4chr79glitch.thewatcher.registry.ModEntities;
import fr.c4chr79glitch.thewatcher.entity.StalkerEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TheWatcher.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class HorrorEvents {
    private HorrorEvents() { }

    @SubscribeEvent
    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel level) || level.players().isEmpty()) return;

        RandomSource random = level.getRandom();
        long dayTime = level.getDayTime() % 24000L;
        boolean night = dayTime >= 13000L && dayTime < 23000L;

        for (Player player : level.players()) {
            // Harmless hallucinations
            if (random.nextInt(2400) == 0) {
                BlockPos pos = player.blockPosition();

                level.playSound(null, pos, SoundEvents.AMBIENT_CAVE.value(), SoundSource.AMBIENT, 0.75F, 0.75F + random.nextFloat() * 0.5F);
                        SoundSource.AMBIENT, 0.75F,
                        0.75F + random.nextFloat() * 0.5F);

                level.sendParticles(ParticleTypes.SMOKE,
                        player.getX(), player.getY() + 1.0D, player.getZ(),
                        7, 0.3D, 0.5D, 0.3D, 0.01D);
            }

            if (!night || level.getDifficulty().getId() == 0 || random.nextInt(1200) != 0) continue;

            if (!level.getEntitiesOfClass(StalkerEntity.class,
                    player.getBoundingBox().inflate(48.0D)).isEmpty()) continue;

            double angle = random.nextDouble() * Math.PI * 2.0D;
            int radius = 20 + random.nextInt(13);

            int x = (int) Math.floor(player.getX() + Math.cos(angle) * radius);
            int z = (int) Math.floor(player.getZ() + Math.sin(angle) * radius);

            int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            BlockPos spawnPos = new BlockPos(x, y, z);

            if (!level.getBlockState(spawnPos).isAir() ||
                !level.getBlockState(spawnPos.above()).isAir()) continue;

            if (level.getBlockState(spawnPos.below()).isAir()) continue;

            StalkerEntity stalker = ModEntities.STALKER.get().create(level);

            if (stalker != null) {
                stalker.moveTo(x + 0.5D, y, z + 0.5D,
                        random.nextFloat() * 360.0F, 0.0F);
                stalker.setTarget(player);
                level.addFreshEntity(stalker);
            }
        }
    }
}
