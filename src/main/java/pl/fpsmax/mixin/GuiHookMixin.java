package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.fpsmax.Config;

@Mixin(targets = "net.minecraft.client.gui.Gui")
public class GuiHookMixin {
    @Inject(method = "renderEffects", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_effects(CallbackInfo ci) { if (Config.on("hud_effects")) ci.cancel(); }

    @Inject(method = "displayScoreboardSidebar", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_score(CallbackInfo ci) { if (Config.on("hud_score")) ci.cancel(); }

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_cross(CallbackInfo ci) { if (Config.on("hud_cross")) ci.cancel(); }

    @Inject(method = "renderVignette", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_vig(CallbackInfo ci) { if (Config.on("hud_vig")) ci.cancel(); }

    @Inject(method = "renderPortalOverlay", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_portal(CallbackInfo ci) { if (Config.on("hud_portal")) ci.cancel(); }

    @Inject(method = "renderConfusionOverlay", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_nausea(CallbackInfo ci) { if (Config.on("hud_nausea")) ci.cancel(); }

    @Inject(method = "renderTitle", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_title(CallbackInfo ci) { if (Config.on("hud_title")) ci.cancel(); }

    @Inject(method = "renderOverlayMessage", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_action(CallbackInfo ci) { if (Config.on("hud_action")) ci.cancel(); }

    @Inject(method = "renderSelectedItemName", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_itemname(CallbackInfo ci) { if (Config.on("hud_itemname")) ci.cancel(); }

    @Inject(method = "renderSpyglassOverlay", at = @At("HEAD"), cancellable = true, require = 0)
    private void fpsmax$hud_spy(CallbackInfo ci) { if (Config.on("hud_spy")) ci.cancel(); }
}
