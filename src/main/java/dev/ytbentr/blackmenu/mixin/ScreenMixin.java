package dev.ytbentr.blackmenu.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class ScreenMixin {
    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void blackmenu$renderBlackBackground(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        blackmenu$fillBlack(context);
        ci.cancel();
    }

    @Inject(method = "renderPanoramaBackground", at = @At("HEAD"), cancellable = true)
    private void blackmenu$disablePanorama(DrawContext context, float delta, CallbackInfo ci) {
        blackmenu$fillBlack(context);
        ci.cancel();
    }

    private void blackmenu$fillBlack(DrawContext context) {
        context.fill(0, 0, context.getScaledWindowWidth(), context.getScaledWindowHeight(), 0xFF000000);
    }
}
