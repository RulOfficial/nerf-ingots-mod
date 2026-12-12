package rul.nerfingotsmod;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NerfIngotsMod implements ModInitializer {
	
	public static final String MOD_ID = "nerfingotsmod";
	
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
		ModItemGroups.registerItemGroups();
	}
}