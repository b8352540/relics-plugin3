package com.relics;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Controla cooldowns individuais por jogador e por tipo de relíquia.
 */
public class CooldownManager {

    private final Map<UUID, Map<RelicType, Long>> cooldowns = new ConcurrentHashMap<>();

    /** Retorna true se a habilidade ainda está em cooldown. */
    public boolean isOnCooldown(UUID playerId, RelicType type) {
        Map<RelicType, Long> playerMap = cooldowns.get(playerId);
        if (playerMap == null) {
            return false;
        }
        Long expiresAt = playerMap.get(type);
        return expiresAt != null && expiresAt > System.currentTimeMillis();
    }

    /** Segundos restantes de cooldown (arredondado para cima), ou 0 se pronto. */
    public long getRemainingSeconds(UUID playerId, RelicType type) {
        Map<RelicType, Long> playerMap = cooldowns.get(playerId);
        if (playerMap == null) {
            return 0;
        }
        Long expiresAt = playerMap.get(type);
        if (expiresAt == null) {
            return 0;
        }
        long remainingMs = expiresAt - System.currentTimeMillis();
        if (remainingMs <= 0) {
            return 0;
        }
        return (remainingMs + 999) / 1000;
    }

    /** Coloca a habilidade em cooldown pelo tempo (em segundos) informado. */
    public void setCooldown(UUID playerId, RelicType type, long seconds) {
        cooldowns.computeIfAbsent(playerId, k -> new HashMap<>())
                .put(type, System.currentTimeMillis() + (seconds * 1000L));
    }

    public void clearPlayer(UUID playerId) {
        cooldowns.remove(playerId);
    }
}
