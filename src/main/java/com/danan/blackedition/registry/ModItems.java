package com.danan.blackedition.registry;

import com.danan.blackedition.DananBlackEdition;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DananBlackEdition.MOD_ID);

    public static final DeferredItem<Item> BANANIUM = ITEMS.registerSimpleItem("bananium", new Item.Properties());
    public static final DeferredItem<Item> BANANIUM_NUGGET = ITEMS.registerSimpleItem("bananium_nugget", new Item.Properties());
    public static final DeferredItem<Item> BANANIUM_SHEET = ITEMS.registerSimpleItem("bananium_sheet", new Item.Properties());
    public static final DeferredItem<Item> DANON_BANAN_BOTTLE = ITEMS.registerSimpleItem("danon_banan_bottle",
            new Item.Properties().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16));

    public static final DeferredItem<BucketItem> BANAN_OIL_BUCKET = ITEMS.register("banan_oil_bucket",
            () -> new BucketItem(ModFluids.BANAN_OIL.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final DeferredItem<BucketItem> DANON_BANAN_BUCKET = ITEMS.register("danon_banan_bucket",
            () -> new BucketItem(ModFluids.DANON_BANAN.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static final DeferredItem<BlockItem> BANAN_ORE = ITEMS.registerSimpleBlockItem("banan_ore", ModBlocks.BANAN_ORE);
    public static final DeferredItem<BlockItem> DEEPSLATE_BANAN_ORE = ITEMS.registerSimpleBlockItem("deepslate_banan_ore", ModBlocks.DEEPSLATE_BANAN_ORE);
    public static final DeferredItem<BlockItem> BANANIUM_BLOCK = ITEMS.registerSimpleBlockItem("bananium_block", ModBlocks.BANANIUM_BLOCK);
    public static final DeferredItem<BlockItem> TIRIRUM = ITEMS.registerSimpleBlockItem("tirirum", ModBlocks.TIRIRUM);
    public static final DeferredItem<BlockItem> DANANE_ENGINE = ITEMS.registerSimpleBlockItem("danane_engine", ModBlocks.DANANE_ENGINE);
    public static final DeferredItem<BlockItem> ROTARY_DANAN_ENGINE = ITEMS.registerSimpleBlockItem("rotary_danan_engine", ModBlocks.ROTARY_DANAN_ENGINE);
    public static final DeferredItem<BlockItem> TIRIR_CHARGER = ITEMS.registerSimpleBlockItem("tirir_charger", ModBlocks.TIRIR_CHARGER);
    public static final DeferredItem<BlockItem> TIRIRUM_TURBINE = ITEMS.registerSimpleBlockItem("tirirum_turbine", ModBlocks.TIRIRUM_TURBINE);

    private ModItems() {}
}
