package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.fpsmax.Config;

@Mixin(targets = "net.minecraft.client.renderer.GameRenderer")
public class GameRendererHookMixin {
    @Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$a_bobhurt(CallbackInfo ci) { if (Config.on("a_bobhurt")) ci.cancel(); }

    @Inject(method = "bobView", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$a_bob(CallbackInfo ci) { if (Config.on("a_bob")) ci.cancel(); }
}
