package com.npstra.tinkerbetweenlands.content.modifiers;

import net.minecraft.item.ItemStack;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.library.modifiers.ModifierTrait;
import thebetweenlands.common.registries.ItemRegistry;

public class ModSilkThread extends ModifierTrait {

    private static final ItemStack SILK_THREAD = new ItemStack(ItemRegistry.ITEMS_MISC, 1, 63);

    public ModSilkThread() {
        super("silk_thread", 0xD4C9A8, 1, 1);
        addRecipeMatch(new RecipeMatch.ItemCombination(1,
                SILK_THREAD, SILK_THREAD, SILK_THREAD, SILK_THREAD, SILK_THREAD
        ));
    }
}