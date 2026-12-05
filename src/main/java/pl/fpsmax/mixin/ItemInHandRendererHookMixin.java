package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.fpsmax.Config;

@Mixin(targets = "net.minecraft.client.renderer.ItemInHandRenderer")
public class ItemInHandRendererHookMixin {
    @Inject(method = "renderHandsWithItems", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$a_hand(CallbackInfo ci) { if (Config.on("a_hand")) ci.cancel(); }
}
