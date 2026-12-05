package com.friendswine.mixin;

import com.friendswine.client.ClientDeathFlash;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** 在本帧 GUI 收尾时绘制死亡闪屏。 */
@Mixin(Gui.class)
public abstract class DeathFlashGuiMixin {
    @WrapOperation(
        method = "extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;applyCursor(Lcom/mojang/blaze3d/platform/Window;)V"
        )
    )
    private void friendswine$deathFlash(GuiGraphicsExtractor graphics, Window window, Operation<Void> original) {
        ClientDeathFlash.render(graphics);
        original.call(graphics, window);
    }
}
