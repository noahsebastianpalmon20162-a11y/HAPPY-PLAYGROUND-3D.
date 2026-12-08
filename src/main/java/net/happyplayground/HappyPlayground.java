package net.happyplayground;

import net.happyplayground.registry.ModBlocks;
import net.happyplayground.registry.ModCreativeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(HappyPlayground.MOD_ID)
public final class HappyPlayground {
    public static final String MOD_ID = "happyplayground";

    public HappyPlayground(IEventBus modBus) {
        ModBlocks.BLOCKS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
    }
}
