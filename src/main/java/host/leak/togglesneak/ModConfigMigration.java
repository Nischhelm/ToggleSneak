package host.leak.togglesneak;

import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.fml.common.Loader;

import java.io.File;
import java.util.Locale;

/**
 * Makes the display settings of older config files readable, including those of the original ToggleSneak mod.
 * Invalid values are removed so they fall back to the default, since Forge crashes on unknown enum names.
 */
public class ModConfigMigration {

    public static void migrate() {
        File file = new File(Loader.instance().getConfigDir(), ToggleSneak.MODID + ".cfg");
        if (!file.exists()) return;

        Configuration config = new Configuration(file);
        ConfigCategory general = config.getCategory(Configuration.CATEGORY_GENERAL);

        boolean changed = migrateEnum(general, "statusDisplay", "Status Display", ModConfig.DisplayStyle.values());
        changed |= migrateEnum(general, "displayHPosition", "Display Horiz Position", ModConfig.HPos.values());
        changed |= migrateEnum(general, "displayVPosition", "Display Vert Position", ModConfig.VPos.values());
        if (changed) config.save();
    }

    private static boolean migrateEnum(ConfigCategory category, String oldName, String newName, Enum<?>[] validValues) {
        Property old = category.remove(oldName);
        Property current = category.get(newName);
        Property source = current != null ? current : old;
        if (source == null) return false;

        String value = convertValue(source.getString());
        for (Enum<?> valid : validValues) {
            if (!valid.name().equals(value)) continue;
            if (old == null && value.equals(source.getString())) return false;
            category.put(newName, new Property(newName, value, Property.Type.STRING));
            return true;
        }
        category.remove(newName);
        return true;
    }

    private static String convertValue(String value) {
        String name = value.trim().toUpperCase(Locale.ENGLISH).replace(' ', '_');
        switch (name) {
            case "NO_DISPLAY":
            case "DISABLED":
                return "HIDE";
            case "TEXT_ONLY":
                return "TEXT";
            default:
                return name;
        }
    }
}
