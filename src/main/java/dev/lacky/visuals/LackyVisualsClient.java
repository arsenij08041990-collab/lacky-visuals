

package dev.lacky.visuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class LackyVisualsClient implements ClientModInitializer {

    private static boolean wasPressed = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean pressed = GLFW.glfwGetKey(
                client.getWindow().getHandle(),
                GLFW.GLFW_KEY_RIGHT_SHIFT
            ) == GLFW.GLFW_PRESS;

            if (pressed && !wasPressed && client.screen == null) {
                client.setScreen(new LackyMenu());
            }

            wasPressed = pressed;
        });
    }

    private static class LackyMenu extends Screen {

        private String selected = "Graphics";

        protected LackyMenu() {
            super(Component.literal("Lacky Visuals"));
        }

        @Override
        protected void init() {
            int x = width / 2;
            int y = height / 2;

            String[] names = {
                "Graphics",
                "Particles",
                "Animations",
                "Target HUD",
                "Armor & Totem",
                "Keystrokes",
                "Crosshair Editor",
                "Colors & Interface"
            };

            for (int i = 0; i < names.length; i++) {
                final String name = names[i];

                int bx = x - 145 + (i % 2) * 150;
                int by = y - 45 + (i / 2) * 32;

                addRenderableWidget(Button.builder(
                    Component.literal(name),
                    button -> selected = name
                ).bounds(bx, by, 140, 25).build());
            }

            addRenderableWidget(Button.builder(
                Component.literal("CLOSE"),
                button -> onClose()
            ).bounds(x - 70, y + 100, 140, 22).build());
        }

        @Override
        public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float delta
        ) {
            graphics.fill(
                0, 0, width, height,
                0xCC050B18
            );

            int x = width / 2;
            int y = height / 2;

            graphics.fill(
                x - 160, y - 115,
                x + 160, y + 135,
                0xFF101E35
            );

            graphics.fill(
                x - 160, y - 115,
                x + 160, y - 111,
                0xFF00BFFF
            );

            graphics.drawCenteredString(
                font,
                "LACKY VISUALS",
                x,
                y - 98,
                0xFF00BFFF
            );

            graphics.drawCenteredString(
                font,
                "SELECTED: " + selected,
                x,
                y + 82,
                0xFFFFFFFF
            );

            super.render(graphics, mouseX, mouseY, delta);
        }

        @Override
        public boolean isPauseScreen() {
            return false;
        }
    }
}
