package grim.king.abilities;

import grim.king.KingPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class LostGrace implements Listener {
    private final KingPlugin plugin;

    public LostGrace(KingPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent e) {
        Player p = e.getPlayer();
        if (!plugin.isKing(p.getUniqueId())) return;
        int seconds = plugin.getConfig().getInt("king.lost_grace.duration_seconds", 20*60);
        p.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, seconds * 20, 3, true, false));
        p.sendMessage("You suffer Lost Grace: Weakness IV for " + seconds + " seconds.");
    }
}
