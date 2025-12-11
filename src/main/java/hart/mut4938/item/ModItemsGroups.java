package hart.mut4938.item;

import hart.mut4938.Hartmuts;
import hart.mut4938.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemsGroups {

    public static final ItemGroup SVL_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            new Identifier(Hartmuts.MOD_ID, "svl_group"),
            FabricItemGroup.builder()
                    .displayName(Text.translatable("itemgroup.svl"))
                    .icon(() -> new ItemStack(ModItems.LEON_THOMA))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.LEON_THOMA);
                        entries.add(ModItems.NICO_SCHUTT);
                        entries.add(Items.DIAMOND_BLOCK);
                        entries.add(ModBlocks.LEON_BLOCK);
                    })
                    .build()
    );
}

