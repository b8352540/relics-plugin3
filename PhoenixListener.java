package com.relics;

import com.relics.listeners.GUIListener;
import com.relics.listeners.PhoenixListener;
import com.relics.listeners.RelicCombatListener;
import com.relics.listeners.RelicInteractListener;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public final class RelicsPlugin extends JavaPlugin {

    private NamespacedKey relicKey;
    private CooldownManager cooldownManager;

    @Override
    public void onEnable() {
        this.relicKey = new NamespacedKey(this, "relic_id");
        this.cooldownManager = new CooldownManager();

        // Comando
        RelicsCommand command = new RelicsCommand(this);
        getCommand("relics").setExecutor(command);

        // Listeners
        getServer().getPluginManager().registerEvents(new GUIListener(), this);
        getServer().getPluginManager().registerEvents(new RelicInteractListener(this), this);
        getServer().getPluginManager().registerEvents(new RelicCombatListener(this), this);
        getServer().getPluginManager().registerEvents(new PhoenixListener(this), this);

        getLogger().info("RelicsPlugin ativado! Use /relics para abrir o menu de relíquias.");
    }

    @Override
    public void onDisable() {
        getLogger().info("RelicsPlugin desativado.");
    }

    public NamespacedKey getRelicKey() {
        return relicKey;
    }

    public CooldownManager getCooldownManager() {
        return cooldownManager;
    }
}
