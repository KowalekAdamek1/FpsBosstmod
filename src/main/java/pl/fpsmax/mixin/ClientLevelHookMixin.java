package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.fpsmax.Config;

@Mixin(targets = "net.minecraft.client.multiplayer.ClientLevel")
public class ClientLevelHookMixin {
    @Inject(method = "animateTick", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$w_ambient(CallbackInfo ci) { if (Config.on("w_ambient")) ci.cancel(); }
}
