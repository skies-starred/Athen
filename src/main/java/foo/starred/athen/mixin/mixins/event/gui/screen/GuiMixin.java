package foo.starred.athen.mixin.mixins.event.gui.screen;

import foo.starred.athen.events.GuiEvent;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class GuiMixin {
    @Shadow
    @Nullable
    private Screen screen;

    @Inject(method = "setScreen", at = @At("HEAD"))
    private void athen$setScreen(Screen screen, CallbackInfo ci) {
        Screen old = this.screen;
        if (old == screen) return;

        if (old != null) {
            new GuiEvent.Close.Any(old).post();
            if (old instanceof AbstractContainerScreen<?> c) new GuiEvent.Close.Container(c).post();
        }

        if (screen != null) {
            new GuiEvent.Open.Any(screen).post();
            if (screen instanceof AbstractContainerScreen<?> c) new GuiEvent.Open.Container(c).post();
        }
    }
}
