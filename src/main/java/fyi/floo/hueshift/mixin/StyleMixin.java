package fyi.floo.hueshift.mixin;

import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import net.minecraft.util.ARGB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(BakedSheetGlyph.class)
public class StyleMixin {
    @ModifyArg(
            method = "renderChar",
            index = 6,
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/font/glyphs/BakedSheetGlyph;render(ZFFFLorg/joml/Matrix4f;Lcom/mojang/blaze3d/vertex/VertexConsumer;IZI)V",
                    ordinal = 2
            )
    )
    private static int modifyColor(int i) {
        return 0xffff0000;
    }

    @ModifyArg(
            method = "renderChar",
            index = 6,
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/font/glyphs/BakedSheetGlyph;render(ZFFFLorg/joml/Matrix4f;Lcom/mojang/blaze3d/vertex/VertexConsumer;IZI)V",
                    ordinal = 3
            )
    )
    private static int modifyColor2(int i) {
        return 0xffff0000;
    }

    @ModifyArg(
            method = "renderChar",
            index = 6,
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/font/glyphs/BakedSheetGlyph;render(ZFFFLorg/joml/Matrix4f;Lcom/mojang/blaze3d/vertex/VertexConsumer;IZI)V",
                    ordinal = 0
            )
    )
    private static int modifyColor3(int i) {
        return ARGB.scaleRGB(0xffff0000, 0.25F);
    }
}
