package grim.king.abilities;

import grim.king.KingPlugin;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class ImmortalKing implements Listener {
    private final KingPlugin plugin;
    public ImmortalKing(KingPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDamage(EntityDamageEvent e) {
        if (!(e.getEntity() instanceof Player)) return;
        Player p = (Player) e.getEntity();
        if (!plugin.isKing(p.getUniqueId())) return;
        double dmg = e.getFinalDamage();
        double health = p.getHealth();
        if (dmg < health) return;
        long lastUsed = plugin.getImmortalUsed(p.getUniqueId());
        long now = System.currentTimeMillis();
        long dayMs = plugin.getConfig().getLong("cooldowns.immortal_ms", 24*60*60*1000);
        if (lastUsed > now) {
            return;
        }
        plugin.setImmortalUsed(p.getUniqueId(), now + dayMs);
        e.setCancelled(true);
        p.setHealth(Math.max(1.0, p.getMaxHealth() * 0.6));
        p.sendMessage(ChatColor.GOLD + "A royal blessing saves you from death!");
        p.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 200, 4, true, false));
        p.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 200, 2, true, false));
    }
}
