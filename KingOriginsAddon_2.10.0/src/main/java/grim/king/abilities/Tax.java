package grim.king.abilities;

import grim.king.KingPlugin;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Tax implements Listener {
    private final KingPlugin plugin;

    public Tax(KingPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent e) {
        Entity damager = e.getDamager();
        if (!(damager instanceof Player)) return;
        Player p = (Player) damager;
        if (!plugin.isKing(p.getUniqueId())) return;
        double dealt = e.getFinalDamage();
        double heal = dealt * 0.5;
        double newHealth = Math.min(p.getMaxHealth(), p.getHealth() + heal);
        p.setHealth(newHealth);
    }
}
