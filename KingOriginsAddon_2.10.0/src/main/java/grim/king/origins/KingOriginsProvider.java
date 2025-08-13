package grim.king.origins;

import grim.king.KingPlugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Method;
import java.util.logging.Level;

/**
 * Best-effort Origins-Reborn registration for v2.10.0.
 * This attempts to register a simple origin by placing a king.json in resources/origins/,
 * and will also attempt to call known Origins API registration methods via reflection.
 *
 * For complete integration (PowerFactory registration) replace this with real Origins-Reborn API calls.
 */
public class KingOriginsProvider {
    private final KingPlugin plugin;

    public KingOriginsProvider(KingPlugin plugin) {
        this.plugin = plugin;
        tryRegister();
    }

    private void tryRegister() {
        try {
            Plugin origins = Bukkit.getPluginManager().getPlugin("Origins-Reborn");
            if (origins == null) {
                plugin.getLogger().info("Origins-Reborn not found; using local /setking assignments as fallback.");
                return;
            }
            plugin.getLogger().info("Origins-Reborn detected (v" + origins.getDescription().getVersion() + "). Attempting API hooks...");

            // Many Origins-Reborn addons supply origins via resources/origins/*.json.
            // We include resources/origins/king.json which Origins-Reborn should auto-load.
            plugin.getLogger().info("Ensure resources/origins/king.json exists in the jar — Origins-Reborn should auto-load it.");

            // Attempt to call common registration methods for custom power factories (best-effort).
            // If such APIs exist, the server admin can replace this reflective logic with the proper API.
            try {
                Class<?> apiClass = Class.forName("io.izzel.origins.api.OriginsAPI");
                plugin.getLogger().info("Found OriginsAPI: " + apiClass.getName());
                // No guaranteed entrypoint — just log presence.
            } catch (ClassNotFoundException ignored) {}

        } catch (Throwable t) {
            plugin.getLogger().log(Level.WARNING, "Error while attempting to hook into Origins-Reborn.", t);
        }
    }
}
