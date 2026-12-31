package ru.yourname.visuals.client.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.ParticleTypes;

public class ParticlesModule extends Module {
    private boolean wasOnGround = true;

    public ParticlesModule() {
        super("Jump Particles", "Visuals");
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        boolean onGround = client.player.isOnGround();

        // Простая демонстрация: частицы когда игрок только что приземлился
        if (onGround && !wasOnGround) {
            for (int i = 0; i < 8; i++) {
                double ox = (client.player.getRandom().nextDouble() - 0.5) * 0.6;
                double oz = (client.player.getRandom().nextDouble() - 0.5) * 0.6;
                client.world.addParticle(
                        ParticleTypes.CLOUD,
                        client.player.getX() + ox,
                        client.player.getY() + 0.1,
                        client.player.getZ() + oz,
                        0, 0.05, 0
                );
            }
        }

        wasOnGround = onGround;
    }
}
