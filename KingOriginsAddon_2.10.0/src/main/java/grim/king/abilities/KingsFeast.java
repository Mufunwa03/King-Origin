package grim.king.abilities;

import grim.king.KingPlugin;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class KingsFeast implements Listener {
    private final KingPlugin plugin;

    public KingsFeast(KingPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onConsume(PlayerItemConsumeEvent e) {
        Player p = e.getPlayer();
        if (!plugin.isKing(p.getUniqueId())) return;
        Material m = e.getItem().getType();
        boolean golden = (m == Material.GOLDEN_APPLE || m == Material.ENCHANTED_GOLDEN_APPLE || m == Material.GOLDEN_CARROT);
        if (!golden) return;
        int baseRegen = 5;
        int baseAbs = 120;
        int regen = plugin.getConfig().getInt("king.kings_feast.regen_seconds", baseRegen) * 2;
        int absorb = plugin.getConfig().getInt("king.kings_feast.abs_seconds", baseAbs) * 2;
        p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, regen * 20, 1, true, false));
        p.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, absorb * 20, 1, true, false));
    }
}
