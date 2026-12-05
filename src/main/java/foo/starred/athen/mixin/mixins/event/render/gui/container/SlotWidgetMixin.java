//? if >= 26.4 {
/*package foo.starred.athen.mixin.mixins.event.render.gui.container;

import foo.starred.athen.events.GuiEvent;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin {
    @Shadow
    @Final
    private Slot slot;

    @Inject(method = "extractWidgetRenderState", at = @At("HEAD"), cancellable = true)
    private void athen$extractSlot$pre(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (!this.slot.isActive()) return;

        AbstractWidget self = (AbstractWidget) (Object) this;
        graphics.pose().pushMatrix();
        graphics.pose().translate(self.getX() + 1 - this.slot.x, self.getY() + 1 - this.slot.y);
        boolean cancel = new GuiEvent.Slots.Render.Any.Pre(graphics, this.slot).post();
        graphics.pose().popMatrix();
        if (cancel) ci.cancel();
    }

    @Inject(method = "extractWidgetRenderState", at = @At("RETURN"))
    private void athen$extractSlot$post(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (!this.slot.isActive()) return;

        AbstractWidget self = (AbstractWidget) (Object) this;
        graphics.pose().pushMatrix();
        graphics.pose().translate(self.getX() + 1 - this.slot.x, self.getY() + 1 - this.slot.y);
        new GuiEvent.Slots.Render.Any.Post(graphics, this.slot).post();
        graphics.pose().popMatrix();
    }
}
*///?}
