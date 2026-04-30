package fyi.floo.hueshift.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Debug(export = true)
@Mixin(targets = "net.minecraft.client.gui.font.glyphs.BakedSheetGlyph$EffectInstance")
public class EffectMixin {
    @ModifyVariable(
            method = "<init>",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0
    )
    private static int modifyColor(int orig) {
        return orig & 0xff000000 | 0xffff00;
    }

    @ModifyReturnValue(
            method = "shadowColor",
            at = @At("RETURN")
    )
    public int modifyShadowColor(int orig) {
        return orig & 0xff000000 | 0x00ffff;
    }
}
