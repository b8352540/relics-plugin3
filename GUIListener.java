package com.relics;

import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class RelicsCommand implements CommandExecutor {

    private final RelicsPlugin plugin;
    private final RelicsItems items;

    public RelicsCommand(RelicsPlugin plugin) {
        this.plugin = plugin;
        this.items = new RelicsItems(plugin);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Apenas jogadores podem usar este comando.");
            return true;
        }

        Player player = (Player) sender;

        RelicsMenuHolder holder = new RelicsMenuHolder();
        Inventory menu = Bukkit.createInventory(holder, 27, ChatColor.DARK_PURPLE + "✦ Relíquias Mágicas ✦");
        holder.setInventory(menu);

        List<ItemStack> relics = items.createAll();
        int[] slots = {10, 11, 12, 13, 14, 15, 16}; // fileira do meio, centralizado
        for (int i = 0; i < relics.size(); i++) {
            menu.setItem(slots[i], relics.get(i));
        }

        player.openInventory(menu);
        return true;
    }
}
