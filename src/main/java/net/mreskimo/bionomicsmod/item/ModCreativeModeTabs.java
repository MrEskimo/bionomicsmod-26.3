package net.mreskimo.bionomicsmod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.mreskimo.bionomicsmod.Bionomics;
import net.mreskimo.bionomicsmod.block.ModBlocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Bionomics.MOD_ID);

    public static final Supplier<CreativeModeTab> END_STUFF = CREATIVE_MODE_TAB.register("end_stuff",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SMILE.get()))
                    .title(Component.translatable("creativetab.voiditemod.end_stuff"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.BLOCK_OF_SMILE.get());

                        output.accept(ModItems.SMILE.get());



                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
