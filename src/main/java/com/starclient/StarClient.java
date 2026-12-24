
package com.starclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public final class StarClient implements ClientModInitializer {
    public static final String MOD_ID = "starclient";
    public static int cps = 8;
    public static boolean enabled = false;
    private static long nextHitAt = 0L;

    @Override
    public void onInitializeClient() {
        var category = KeyBinding.Category.create(
            Identifier.of(MOD_ID, "main")
        );

        KeyBinding openMenu = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.starclient.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
            )
        );

        KeyBinding toggleMacro = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.starclient.toggle_macro",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                category
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                client.setScreen(new StarScreen());
            }

            while (toggleMacro.wasPressed()) {
                enabled = !enabled;
            }

            if (!enabled || client.player == null
                || client.world == null
                || client.currentScreen != null
                || client.isPaused()) return;

            long now = System.currentTimeMillis();

            if (now >= nextHitAt) {
                client.doAttack();
                nextHitAt = now + Math.max(
                    50L, 1000L / Math.max(1, Math.min(20, cps))
                );
            }
        });
    }
}
