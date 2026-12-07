package com.example.blueglow;

import net.fabricmc.api.ClientModInitializer;

public class BlueGlowClient implements ClientModInitializer {
    public static final int GLOW_COLOR = 0xFF3FA9FF;

    @Override
    public void onInitializeClient() {
        // Mixin handles the glow.
    }
}
