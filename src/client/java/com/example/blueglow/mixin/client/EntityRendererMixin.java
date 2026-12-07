package com.example.blueglow.mixin.client;

import com.example.blueglow.BlueGlowClient;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {

    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void blueglow$outlineItems(Entity entity, EntityRenderState state, float tickProgress, CallbackInfo ci) {
        if (entity instanceof ItemEntity) {
            state.outlineColor = BlueGlowClient.GLOW_COLOR;
        }
    }
}
