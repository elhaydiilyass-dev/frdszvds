package com.danan.blackedition.registry;

import com.danan.blackedition.DananBlackEdition;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DananBlackEdition.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.danan_black_edition"))
                    .icon(() -> new ItemStack(ModItems.DANANE_ENGINE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.BANAN_ORE.get());
                        output.accept(ModItems.DEEPSLATE_BANAN_ORE.get());
                        output.accept(ModItems.BANANIUM.get());
                        output.accept(ModItems.BANANIUM_NUGGET.get());
                        output.accept(ModItems.BANANIUM_SHEET.get());
                        output.accept(ModItems.BANANIUM_BLOCK.get());
                        output.accept(ModItems.TIRIRUM.get());
                        output.accept(ModItems.BANAN_OIL_BUCKET.get());
                        output.accept(ModItems.DANON_BANAN_BUCKET.get());
                        output.accept(ModItems.DANON_BANAN_BOTTLE.get());
                        output.accept(ModItems.DANANE_ENGINE.get());
                        output.accept(ModItems.ROTARY_DANAN_ENGINE.get());
                        output.accept(ModItems.TIRIR_CHARGER.get());
                        output.accept(ModItems.TIRIRUM_TURBINE.get());
                    }).build());

    private ModCreativeTabs() {}
}
