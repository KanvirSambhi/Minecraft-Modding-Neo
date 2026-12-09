package net.kenbennington.aspmod.item;

import net.kenbennington.aspmod.ASPMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ASPMod.MOD_ID);

    public static final DeferredItem<Item> AZURITE = ITEMS.registerSimpleItem("azurite");

    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }
}
