package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.lwjgl.glfw.GLFW;
import net.minecraft.client.Minecraft;
import pl.fpsmax.MenuScreen;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void fpsmax$key(CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.screen == null && GLFW.glfwGetKey(GLFW.glfwGetCurrentContext(), GLFW.GLFW_KEY_O) == GLFW.GLFW_PRESS) {
            mc.setScreen(new MenuScreen());
        }
    }
}
