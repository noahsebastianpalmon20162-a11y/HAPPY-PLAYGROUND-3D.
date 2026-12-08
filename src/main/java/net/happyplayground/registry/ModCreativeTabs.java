package net.happyplayground.registry;

import net.happyplayground.HappyPlayground;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HappyPlayground.MOD_ID);

    public static final Supplier<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.happyplayground.main"))
                    .icon(() -> new ItemStack(ModBlocks.PLAY_PLATFORM.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.PLAY_PLATFORM.get());
                        output.accept(ModBlocks.PADDED_PANEL.get());
                        output.accept(ModBlocks.PADDED_TUBE.get());
                        output.accept(ModBlocks.NET_PANEL.get());
                        output.accept(ModBlocks.BALL_PIT.get());
                        output.accept(ModBlocks.SPIRAL_CLOSED_SLIDE.get());
                        output.accept(ModBlocks.STRAIGHT_OPEN_SLIDE.get());
                        output.accept(ModBlocks.STRAIGHT_CLOSED_SLIDE.get());
                    }).build());

    private ModCreativeTabs() {}
}
