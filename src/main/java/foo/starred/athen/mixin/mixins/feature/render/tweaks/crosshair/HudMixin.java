package foo.starred.athen.mixin.mixins.feature.render.tweaks.crosshair;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import foo.starred.athen.modules.impl.render.RenderTweaks;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Hud.class)
public class HudMixin {
    @ModifyExpressionValue(method = "extractCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/CameraType;isFirstPerson()Z"))
    private boolean athen$extractCrosshair(boolean original) {
        return original || RenderTweaks.getCrosshair();
    }
}
