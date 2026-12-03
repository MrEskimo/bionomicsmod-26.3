package net.mreskimo.bionomicsmod.block;


import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.mreskimo.bionomicsmod.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.mreskimo.bionomicsmod.Bionomics;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Bionomics.MOD_ID);

    public static final DeferredBlock<Block> BLOCK_OF_SMILE = registerBlock("block_of_smile",
            properties -> new Block(properties
                    .strength(1f).requiresCorrectToolForDrops().sound(SoundType.BASALT)));

    public static final DeferredBlock<Block> ORANGE_MOSS = registerBlock("orange_moss",
            properties -> new Block(properties.strength(1f)));

    public static final DeferredBlock<Block> YELLOW_MOSS = registerBlock("yellow_moss",
            properties -> new Block(properties.strength(1f)));

    public static final DeferredBlock<Block> RED_MOSS = registerBlock("red_moss",
            properties -> new Block(properties.strength(1f)));

    public static final DeferredBlock<Block> BANDED_IRON = registerBlock("banded_iron",
            properties -> new Block(properties.strength(1f)));

    public static final DeferredBlock<Block> WHITE_ICE = registerBlock("white_ice",
            properties -> new Block(properties.strength(1f).friction(0.99999999999999999999999999999999999999999999999f)));

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function, Component... components) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn, components);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block, Component... components) {
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()) {
            @Override
            public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                for(var component : components) {
                    builder.accept(component);
                }
                super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
            }
        });
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}