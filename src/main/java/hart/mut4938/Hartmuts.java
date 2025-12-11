package hart.mut4938;

import hart.mut4938.block.ModBlocks;
import hart.mut4938.item.ModItems;
import hart.mut4938.item.ModItemsGroups;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hartmuts implements ModInitializer {

    public static final String MOD_ID = "hartmuts";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing " + MOD_ID);
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModItemsGroups.SVL_GROUP.toString();
    }
}
