package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.fpsmax.Config;

@Mixin(targets = "net.minecraft.client.renderer.WeatherEffectRenderer")
public class WeatherEffectRendererHookMixin {
    @Inject(method = "tickRainParticles", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$w_rain(CallbackInfo ci) { if (Config.on("w_rain")) ci.cancel(); }
}
