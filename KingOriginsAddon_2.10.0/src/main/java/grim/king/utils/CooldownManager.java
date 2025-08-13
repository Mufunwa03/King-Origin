package grim.king.utils;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CooldownManager {
    private final Map<UUID, Map<String, Long>> data = new ConcurrentHashMap<>();

    public long getCooldown(UUID u, String key) {
        Map<String, Long> m = data.get(u);
        if (m == null) return 0L;
        return m.getOrDefault(key, 0L);
    }

    public void setCooldown(UUID u, String key, long untilMs) {
        Map<String, Long> m = data.computeIfAbsent(u, k -> new ConcurrentHashMap<>());
        m.put(key, untilMs);
    }
    public boolean isOnCooldown(UUID player, String key) {
        return getCooldown(player, key) > System.currentTimeMillis();
    }
}
