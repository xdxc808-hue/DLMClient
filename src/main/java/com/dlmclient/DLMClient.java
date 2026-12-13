
package com.dlmclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class DLMClient implements ClientModInitializer {
    private static KeyBinding toggleKey;
    private static boolean reducedParticles = false;
    private static ParticlesMode previousParticles;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.dlmclient.toggle_particles",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_N,
                "category.dlmclient.general"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                if (client.player == null || client.options == null) return;

                if (!reducedParticles) {
                    previousParticles = client.options.getParticles().getValue();
                    client.options.getParticles().setValue(ParticlesMode.MINIMAL);
                    reducedParticles = true;
                    client.player.sendMessage(
                            Text.literal("§aDLMClient: Reduced particles ON"), true);
                } else {
                    if (previousParticles != null) {
                        client.options.getParticles().setValue(previousParticles);
                    }
                    reducedParticles = false;
                    client.player.sendMessage(
                            Text.literal("§eDLMClient: Reduced particles OFF"), true);
                }
            }
        });
    }
    }
