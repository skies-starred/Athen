package foo.starred.athen.mixin.accessors;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

//? if >= 26.4 {
/*import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.gen.Invoker;
*///?} else {
import net.minecraft.world.inventory.Slot;
//?}

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {
    //? if >= 26.4 {
    /*@Invoker("getHoveredSlot")
    @Nullable
    SlotWidget hovered();
    *///?} else {
    @Accessor("hoveredSlot")
    @Nullable
    Slot hovered();
    //?}

    @Accessor("leftPos")
    int leftPos();

    @Accessor("topPos")
    int topPos();
}
