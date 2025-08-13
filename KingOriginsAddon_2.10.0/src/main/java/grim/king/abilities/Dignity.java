package grim.king.abilities;

import grim.king.KingPlugin;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Dignity implements Listener {
    private final KingPlugin plugin;

    public Dignity(KingPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        if (!plugin.isKing(p.getUniqueId())) return;
        applyDignity(p);
    }

    public void applyDignity(Player p) {
        p.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, Integer.MAX_VALUE, 0, true, false));
        p.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, Integer.MAX_VALUE, 0, true, false));
        double base = p.getAttribute(Attribute.MAX_HEALTH).getBaseValue();
        double extra = 10.0;
        p.getAttribute(Attribute.MAX_HEALTH).setBaseValue(base + extra);
        if (p.getHealth() > p.getMaxHealth()) p.setHealth(p.getMaxHealth());
    }
}
