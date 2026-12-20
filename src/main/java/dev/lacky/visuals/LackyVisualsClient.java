

package dev.lacky.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class LackyVisualsClient implements ClientModInitializer {

    private static boolean wasPressed = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean pressed = GLFW.glfwGetKey(
                client.getWindow().getWindow(),
                GLFW.GLFW_KEY_RIGHT_SHIFT
            ) == GLFW.GLFW_PRESS;

            if (pressed && !wasPressed && client.screen == null) {
                client.setScreen(new LackyMenu());
            }

            wasPressed = pressed;
        });
    }

    private static class LackyMenu extends Screen {

        protected LackyMenu() {
            super(Component.literal("Lacky Visuals"));
        }

        @Override
        public void render(GuiGraphics graphics, int mouseX,
                           int mouseY, float delta) {
            graphics.fill(0, 0, width, height, 0xCC050B18);

            int x = width / 2;
            int y = height / 2;

            graphics.fill(x - 155, y - 105, x + 155,
                          y + 105, 0xFF101E35);

            graphics.fill(x - 155, y - 105, x + 155,
                          y - 101, 0xFF00BFFF);

            graphics.drawCenteredString(
                font, "LACKY VISUALS", x, y - 80, 0xFF00BFFF
            );

            graphics.drawString(font, "VISUALS",
                x - 120, y - 35, 0xFFFFFFFF);

            graphics.drawString(font, "PARTICLES",
                x - 120, y - 10, 0xFF00BFFF);

            graphics.drawString(font, "ANIMATIONS",
                x - 120, y + 15, 0xFFFFFFFF);

            graphics.drawCenteredString(
                font, "Press ESC to close",
                x, y + 75, 0xFF00BFFF
            );

            super.render(graphics, mouseX, mouseY, delta);
        }

        @Override
        public boolean isPauseScreen() {
            return false;
        }
    }
}
