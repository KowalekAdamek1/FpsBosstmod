package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.fpsmax.Config;

@Mixin(targets = "net.minecraft.client.renderer.LevelRenderer")
public class LevelRendererHookMixin {
    @Inject(method = "addWeatherPass", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$w_weather(CallbackInfo ci) { if (Config.on("w_weather")) ci.cancel(); }

    @Inject(method = "addCloudsPass", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$w_clouds(CallbackInfo ci) { if (Config.on("w_clouds")) ci.cancel(); }

    @Inject(method = "addSkyPass", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$w_sky(CallbackInfo ci) { if (Config.on("w_sky")) ci.cancel(); }
}
