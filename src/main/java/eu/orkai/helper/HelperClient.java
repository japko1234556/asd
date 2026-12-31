package eu.orkai.helper;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.lwjgl.glfw.GLFW;

public class HelperClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyBinding signSwap = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.orkai.signswap",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F8,
                "category.orkai"
        ));

        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            // Skrót działa również w trybie wieloosobowym
            ScreenKeyboardEvents.afterKeyPress(screen).register((s, key, scancode, modifiers) -> {
                if (signSwap.matchesKey(key, scancode)) {
                    client.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(
                            PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND,
                            BlockPos.ORIGIN,
                            Direction.DOWN
                    ));
                }
            });
        });
    }
}