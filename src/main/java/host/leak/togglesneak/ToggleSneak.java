package host.leak.togglesneak;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(
        modid = Tags.MODID,
        name = Tags.NAME,
        version = Tags.VERSION,
        clientSideOnly = true
)
public class ToggleSneak {
    public ToggleSneak() {
        // Forge reads the @Config class right after the mod is constructed
        ModConfigMigration.migrate();
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        ModEventHandler.initKeybinds();
    }
}
