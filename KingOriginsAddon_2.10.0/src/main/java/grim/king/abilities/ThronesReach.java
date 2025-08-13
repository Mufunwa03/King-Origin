package grim.king.abilities;

import grim.king.KingPlugin;
import grim.king.utils.CooldownManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

public class ThronesReach implements Listener, CommandExecutor {
    private final KingPlugin plugin;

    public ThronesReach(KingPlugin plugin) {
        this.plugin = plugin;
        if (Bukkit.getPluginCommand("thronereach") != null) {
            Bukkit.getPluginCommand("thronereach").setExecutor(this);
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this.");
            return true;
        }
        Player p = (Player) sender;
        if (!plugin.isKing(p.getUniqueId())) {
            p.sendMessage("You are not the King origin.");
            return true;
        }
        CooldownManager cd = plugin.getCooldownManager();
        long now = System.currentTimeMillis();
        long ready = cd.getCooldown(p.getUniqueId(), "thronereach");
        if (ready > now) {
            p.sendMessage("Throne's Reach on cooldown.");
            return true;
        }
        String raw = plugin.getConfig().getString("throne.location");
        String[] parts = raw.split(",");
        if (parts.length < 6) {
            p.sendMessage("Throne location not configured.");
            return true;
        }
        String world = parts[0];
        double x = Double.parseDouble(parts[1]);
        double y = Double.parseDouble(parts[2]);
        double z = Double.parseDouble(parts[3]);
        float yaw = Float.parseFloat(parts[4]);
        float pitch = Float.parseFloat(parts[5]);
        Location loc = new Location(Bukkit.getWorld(world), x, y, z, yaw, pitch);
        p.teleport(loc);
        long delay = plugin.getConfig().getLong("cooldowns.thronereach", 60*60*1000);
        cd.setCooldown(p.getUniqueId(), "thronereach", System.currentTimeMillis() + delay);
        p.sendMessage("Teleported to your throne. Cooldown started.");
        return true;
    }
}
