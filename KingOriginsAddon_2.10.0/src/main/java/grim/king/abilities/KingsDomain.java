package grim.king.abilities;


import grim.king.KingPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class KingsDomain implements Listener {
    private final KingPlugin plugin;
    private final ConcurrentHashMap<UUID, Long> lastApplied = new ConcurrentHashMap<>();

    public KingsDomain(KingPlugin plugin) {
        this.plugin = plugin;
        Bukkit.getScheduler().runTaskTimer(plugin, this::applyToAllKings, 20L, 20L);
    }

    private void applyToAllKings() {
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (!plugin.isKing(p.getUniqueId())) continue;
            applyEffects(p);
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        if (!plugin.isKing(p.getUniqueId())) return;
        long last = lastApplied.getOrDefault(p.getUniqueId(), 0L);
        if (System.currentTimeMillis() - last < 1000) return;
        applyEffects(p);
        lastApplied.put(p.getUniqueId(), System.currentTimeMillis());
    }

    private void applyEffects(Player p) {
        int radius = plugin.getConfig().getInt("king.kings_domain.radius", 20);
        int count = 0;
        for (Player other : p.getWorld().getPlayers()) {
            if (other.equals(p)) continue;
            if (other.getLocation().distance(p.getLocation()) <= radius) count++;
        }
        if (count <= 0) {
            p.removePotionEffect(PotionEffectType.STRENGTH);
            p.removePotionEffect(PotionEffectType.RESISTANCE);
            return;
        }
        int strengthLevel = Math.min(3, count);
        int resistanceLevel = Math.min(2, count/2);
        p.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, 40, Math.max(0, strengthLevel-1), true, false));
        p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 40, resistanceLevel, true, false));
    }
}
