package foo.starred.athen.mixin.mixins.feature.render.optimiser.effects.ui;

import foo.starred.athen.modules.impl.render.RenderOptimiser;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if <= 26.3
import net.minecraft.client.DeltaTracker;

@Mixin(Hud.class)
public abstract class HudMixin {
    @Inject(method = "extractEffects", at = @At("HEAD"), cancellable = true)
    //~ if >= 26.4 'GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci' -> 'GuiGraphicsExtractor graphics, CallbackInfo ci'
    private void athen$renderEffects(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (!RenderOptimiser.getEffects()) return;

        ci.cancel();
    }
}
