package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import pl.fpsmax.Config;

@Mixin(EntityRenderDispatcher.class)
public class EntityMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void fpsmax$cull(Entity e, Frustum f, double x, double y, double z, CallbackInfoReturnable<Boolean> cir) {
        if (e == Minecraft.getInstance().player) return;
        String id = Config.path(BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()));
        double d = e.distanceToSqr(x, y, z);
        if (Config.on("e_" + id)
                || (!id.equals("player") && (Config.on("d_64") && d > 64 * 64
                    || Config.on("d_32") && d > 32 * 32
                    || Config.on("d_16") && d > 16 * 16))) {
            cir.setReturnValue(false);
        }
    }
}
