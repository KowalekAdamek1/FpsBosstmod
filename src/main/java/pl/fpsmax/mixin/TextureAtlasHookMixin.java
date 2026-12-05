package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.fpsmax.Config;

@Mixin(targets = "net.minecraft.client.renderer.texture.TextureAtlas")
public class TextureAtlasHookMixin {
    @Inject(method = "cycleAnimationFrames", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$a_tex(CallbackInfo ci) { if (Config.on("a_tex")) ci.cancel(); }
}
