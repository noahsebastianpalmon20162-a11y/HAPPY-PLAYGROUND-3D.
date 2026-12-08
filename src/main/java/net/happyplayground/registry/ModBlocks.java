package net.happyplayground.registry;

import net.happyplayground.HappyPlayground;
import net.happyplayground.block.SlideBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Supplier;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(HappyPlayground.MOD_ID);

    private static BlockBehaviour.Properties soft() {
        return BlockBehaviour.Properties.of().strength(1.2F).sound(SoundType.WOOL);
    }

    public static final DeferredBlock<Block> PADDED_PANEL = BLOCKS.registerSimpleBlock("padded_panel", soft());
    public static final DeferredBlock<Block> PADDED_TUBE = BLOCKS.registerSimpleBlock("padded_tube", soft());
    public static final DeferredBlock<Block> NET_PANEL = BLOCKS.registerSimpleBlock("net_panel",
            BlockBehaviour.Properties.of().strength(0.8F).noOcclusion().sound(SoundType.WOOL));
    public static final DeferredBlock<Block> PLAY_PLATFORM = BLOCKS.registerSimpleBlock("play_platform", soft());
    public static final DeferredBlock<Block> BALL_PIT = BLOCKS.registerSimpleBlock("ball_pit",
            BlockBehaviour.Properties.of().strength(1.0F).noOcclusion().sound(SoundType.WOOL));
    public static final DeferredBlock<Block> SPIRAL_CLOSED_SLIDE = BLOCKS.registerSimpleBlock("spiral_closed_slide",
            BlockBehaviour.Properties.of().strength(1.0F).noOcclusion().sound(SoundType.METAL));
    public static final DeferredBlock<Block> STRAIGHT_OPEN_SLIDE = BLOCKS.register("straight_open_slide",
            () -> new SlideBlock(0.55, soft()));
    public static final DeferredBlock<Block> STRAIGHT_CLOSED_SLIDE = BLOCKS.register("straight_closed_slide",
            () -> new SlideBlock(0.55, BlockBehaviour.Properties.of().strength(1.0F).noOcclusion().sound(SoundType.METAL)));

    private ModBlocks() {}
}
