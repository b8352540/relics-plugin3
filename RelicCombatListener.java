package com.relics;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

/**
 * Marca o inventário do /relics como um inventário customizado (não é um baú real),
 * permitindo aos listeners identificá-lo com segurança.
 */
public class RelicsMenuHolder implements InventoryHolder {

    private Inventory inventory;

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
}
