package foo.starred.athen.mixin.mixins.event.render.gui.container;

import foo.starred.athen.events.GuiEvent;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if <= 26.3
import net.minecraft.world.inventory.Slot;
//? if >= 26.4
//import org.spongepowered.asm.mixin.Shadow;

@Mixin(AbstractContainerScreen.class)
public class AbstractContainerScreenMixin {
    //? if >= 26.4 {
    /*@Shadow
    protected int leftPos;

    @Shadow
    protected int topPos;
    *///?}

    @Inject(method = "extractSlots", at = @At("HEAD"), cancellable = true)
    //~ if >= 26.4 'GuiGraphicsExtractor graphics, int mouseX, int mouseY, CallbackInfo ci' -> 'GuiGraphicsExtractor graphics, CallbackInfo ci'
    private void athen$extractSlots$pre(GuiGraphicsExtractor graphics, int mouseX, int mouseY, CallbackInfo ci) {
        //? if >= 26.4 {
        /*graphics.pose().pushMatrix();
        graphics.pose().translate(this.leftPos, this.topPos);
        boolean cancel = new GuiEvent.Slots.Render.Menu.Start(graphics).post();
        graphics.pose().popMatrix();
        if (cancel) ci.cancel();
        *///?} else {
        if (new GuiEvent.Slots.Render.Menu.Start(graphics).post()) ci.cancel();
        //?}
    }

    @Inject(method = "extractSlots", at = @At("HEAD"))
    //~ if >= 26.4 'GuiGraphicsExtractor graphics, int mouseX, int mouseY, CallbackInfo ci' -> 'GuiGraphicsExtractor graphics, CallbackInfo ci'
    private void athen$extractSlots$post(GuiGraphicsExtractor graphics, int mouseX, int mouseY, CallbackInfo ci) {
        //? if >= 26.4 {
        /*graphics.pose().pushMatrix();
        graphics.pose().translate(this.leftPos, this.topPos);
        new GuiEvent.Slots.Render.Menu.End(graphics).post();
        graphics.pose().popMatrix();
        *///?} else {
        new GuiEvent.Slots.Render.Menu.End(graphics).post();
        //?}
    }

    //? if <= 26.3 {
    @Inject(method = "extractSlot", at = @At("HEAD"), cancellable = true)
    private void athen$extractSlot$pre(GuiGraphicsExtractor graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        if (new GuiEvent.Slots.Render.Any.Pre(graphics, slot).post()) ci.cancel();
    }

    @Inject(method = "extractSlot", at = @At("RETURN"))
    private void athen$extractSlot$post(GuiGraphicsExtractor graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        new GuiEvent.Slots.Render.Any.Post(graphics, slot).post();
    }
    //?}
}
