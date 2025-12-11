package hart.mut4938.item;

import hart.mut4938.Hartmuts;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item LEON_THOMA = registerItem("leon_thoma",
            new Item(new Item.Settings()));
    public static final Item NICO_SCHUTT = registerItem("nico_schutt",
            new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(
                Registries.ITEM,
                new Identifier(Hartmuts.MOD_ID, name),
                item
        );
    }

    public static void registerModItems() {
        Hartmuts.LOGGER.info("Registering ModItems for " + Hartmuts.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register(entries -> {
                    entries.add(LEON_THOMA);
                    entries.add(NICO_SCHUTT);
                });
    }
}
