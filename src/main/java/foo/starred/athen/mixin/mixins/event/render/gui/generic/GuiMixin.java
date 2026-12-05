package foo.starred.athen.mixin.mixins.event.render.gui.generic;

import foo.starred.athen.events.GuiEvent;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if <= 26.3
import net.minecraft.client.DeltaTracker;

//~ if >= 26.2 'gui.Gui.class' -> 'gui.Hud.class'
@Mixin(net.minecraft.client.gui.Gui.class)
public abstract class GuiMixin {
    @Inject(method = "extractRenderState", at = @At("HEAD"))
    //~ if >= 26.4 'GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci' -> 'GuiGraphicsExtractor graphics, CallbackInfo ci'
    private void athen$render$pre(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        new GuiEvent.Render.Any.Pre(graphics).post();
    }

    @Inject(
        method = "extractRenderState",
        at = @At(
            value = "INVOKE",
            //? if >= 26.4 {
            /*target = "Lnet/minecraft/client/gui/Hud;extractSleepOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V"
            *///?} elif >= 26.2 {
            /*target = "Lnet/minecraft/client/gui/Hud;extractSleepOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
            *///?} else {
            target = "Lnet/minecraft/client/gui/Gui;extractSleepOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/DeltaTracker;)V"
            //?}
        )
    )
    //~ if >= 26.4 'GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci' -> 'GuiGraphicsExtractor graphics, CallbackInfo ci'
    private void athen$render$main(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        new GuiEvent.Render.Any.Main(graphics).post();
    }

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    //~ if >= 26.4 'GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci' -> 'GuiGraphicsExtractor graphics, CallbackInfo ci'
    private void athen$render$post(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        new GuiEvent.Render.Any.Post(graphics).post();
    }

    @Inject(method = "extractSlot", at = @At("HEAD"), cancellable = true)
    //~ if >= 26.4 'GuiGraphicsExtractor graphics, int x, int y, DeltaTracker deltaTracker, Player player, ItemStack itemStack, int seed, CallbackInfo ci' -> 'GuiGraphicsExtractor graphics, int x, int y, Player player, ItemStack itemStack, int seed, CallbackInfo ci'
    private void athen$renderSlot$pre(GuiGraphicsExtractor graphics, int x, int y, DeltaTracker deltaTracker, Player player, ItemStack itemStack, int seed, CallbackInfo ci) {
        if (new GuiEvent.Slots.Render.Hotbar.Pre(graphics, itemStack, x, y).post()) ci.cancel();
    }

    @Inject(method = "extractSlot", at = @At("TAIL"), cancellable = true)
    //~ if >= 26.4 'GuiGraphicsExtractor graphics, int x, int y, DeltaTracker deltaTracker, Player player, ItemStack itemStack, int seed, CallbackInfo ci' -> 'GuiGraphicsExtractor graphics, int x, int y, Player player, ItemStack itemStack, int seed, CallbackInfo ci'
    private void athen$renderSlot$post(GuiGraphicsExtractor graphics, int x, int y, DeltaTracker deltaTracker, Player player, ItemStack itemStack, int seed, CallbackInfo ci) {
        if (new GuiEvent.Slots.Render.Hotbar.Post(graphics, itemStack, x, y).post()) ci.cancel();
    }
}
