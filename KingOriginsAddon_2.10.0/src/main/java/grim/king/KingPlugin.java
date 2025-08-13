package grim.king;

import com.starshootercity.abilities.types.Ability;
import com.starshootercity.OriginsAddon;
import grim.king.utils.CooldownManager;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.jetbrains.annotations.NotNull;
import grim.king.abilities.*;
import java.io.File;
import java.io.IOException;
import java.util.*;


public class KingPlugin extends OriginsAddon {

    private FileConfiguration playerData;
    private File playerDataFile;
    private final Map<UUID, Long> immortalCooldowns = new HashMap<>();
    private CooldownManager cooldownManager;

    private void createPlayerDataFile() {
        playerDataFile = new File(getDataFolder(), "playerdata.yml");

        if (!playerDataFile.exists()) {
            playerDataFile.getParentFile().mkdirs();
            saveResource("playerdata.yml", false); // Optional, only if you have a default file
        }

        playerData = YamlConfiguration.loadConfiguration(playerDataFile);
    }

    public void savePlayerData() {
        try {
            playerData.save(playerDataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public @NotNull String getNamespace() {

        return "king";
    }

    @Override
    public @NotNull List<Ability> getRegisteredAbilities() {
        List<Ability> abilities = new ArrayList(List.of(
                new KingsDomain(this),
                new Dignity(this),
                new ImmortalKing(this),
                new LostGrace(this),
                new Tax(this),
                new KingsFeast(this),
                new ThronesReach(this)

        ));
        return abilities;
    }

    @Override
    public void onRegister() {
        getLogger().info("King Origin Addon registered!");
        createPlayerDataFile();

    }

    public boolean isKing(UUID uuid) {
        return playerData.getBoolean("kings." + uuid + ".isKing", false);
    }
    public CooldownManager getCooldownManager() {
        return cooldownManager;
    }

    public long getImmortalUsed(UUID uuid) {
        return immortalCooldowns.getOrDefault(uuid, 0L);
    }

    public void setImmortalUsed(UUID uuid, long time) {
        immortalCooldowns.put(uuid, time);
    }


}