package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.fpsmax.Config;

@Mixin(targets = "net.minecraft.client.gui.components.BossHealthOverlay")
public class BossHealthOverlayHookMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_boss(CallbackInfo ci) { if (Config.on("hud_boss")) ci.cancel(); }
}
