package pl.fpsmax.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Slice;
import net.minecraft.client.Options;

@Mixin(Options.class)
public class OptionsMixin {
    // Minimum suwaka Simulation Distance: 5 -> 1
    @ModifyConstant(method = "<init>",
        slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=options.simulationDistance")),
        constant = @Constant(intValue = 5, ordinal = 0), require = 0)
    private int fpsmax$minSim(int original) { return 1; }
}
