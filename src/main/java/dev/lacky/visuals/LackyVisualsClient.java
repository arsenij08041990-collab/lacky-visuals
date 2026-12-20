package dev.lacky.visuals;

import net.fabricmc.api.ClientModInitializer;

public class LackyVisualsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        System.out.println("Lacky Visuals loaded!");
    }
}
