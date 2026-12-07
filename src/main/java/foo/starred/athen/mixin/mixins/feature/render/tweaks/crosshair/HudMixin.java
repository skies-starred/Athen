package foo.starred.athen.mixin.mixins.feature.render.tweaks.crosshair;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import foo.starred.athen.modules.impl.render.RenderTweaks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//~ if >= 26.2 'Gui' -> 'Hud'
@Mixin(net.minecraft.client.gui.Gui.class)
public class HudMixin {
    @ModifyExpressionValue(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
    private boolean athen$extractCrosshair(boolean original) {
        return original || RenderTweaks.getCrosshair();
    }
}
