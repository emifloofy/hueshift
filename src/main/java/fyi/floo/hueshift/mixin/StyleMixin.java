package fyi.floo.hueshift.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Debug(export = true)
@Mixin(targets = "net.minecraft.client.gui.font.glyphs.BakedSheetGlyph$GlyphInstance")
public class StyleMixin {
    @ModifyReturnValue(
            method = "color",
            at = @At("RETURN")
    )
    public int modifyColor(int orig) {
        return orig & 0xff000000 | 0xff0000;
    }

    @ModifyReturnValue(
        method = "shadowColor",
        at = @At("RETURN")
    )
    public int modifyShadowColor(int orig) {
        return orig & 0xff000000 | 0x00ff00;
    }
}
