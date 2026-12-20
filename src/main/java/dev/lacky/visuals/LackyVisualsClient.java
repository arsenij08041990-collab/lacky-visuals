
package dev.lacky.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class LackyVisualsClient implements ClientModInitializer {

    private static boolean wasPressed = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getWindow() == null) return;

            boolean pressed = GLFW.glfwGetKey(
                client.getWindow().getHandle(),
                GLFW.GLFW_KEY_RIGHT_SHIFT
            ) == GLFW.GLFW_PRESS;

            if (pressed && !wasPressed && client.currentScreen == null) {
                client.setScreen(new LackyMenu());
            }

            wasPressed = pressed;
        });
    }

    private static class LackyMenu extends Screen {

        protected LackyMenu() {
            super(Text.literal("Lacky Visuals"));
        }

        @Override
        public void render(DrawContext context, int mouseX,
                           int mouseY, float delta) {
            this.renderBackground(context, mouseX, mouseY, delta);

            int centerX = width / 2;
            int centerY = height / 2;

            context.fill(centerX - 150, centerY - 100,
                         centerX + 150, centerY + 100, 0xEE071426);

            context.fill(centerX - 150, centerY - 100,
                         centerX + 150, centerY - 97, 0xFF00BFFF);

            context.drawCenteredTextWithShadow(
                textRenderer, "LACKY VISUALS",
                centerX, centerY - 80, 0xFF00BFFF
            );

            context.drawTextWithShadow(
                textRenderer, "Visuals",
                centerX - 120, centerY - 35, 0xFFFFFFFF
            );

            context.drawTextWithShadow(
                textRenderer, "Particles",
                centerX - 120, centerY - 10, 0xFF00BFFF
            );

            context.drawTextWithShadow(
                textRenderer, "Animations",
                centerX - 120, centerY + 15, 0xFFFFFFFF
            );

            context.drawCenteredTextWithShadow(
                textRenderer, "Right Shift to close",
                centerX, centerY + 75, 0xFF00BFFF
            );

            super.render(context, mouseX, mouseY, delta);
        }

        @Override
        public boolean shouldPause() {
            return false;
        }

        @Override
        public boolean keyPressed(int keyCode, int scanCode,
                                  int modifiers) {
            if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) {
                close();
                return true;
            }
            return super.keyPressed(keyCode, scanCode, modifiers);
        }
    }
}

