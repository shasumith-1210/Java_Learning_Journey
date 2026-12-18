// Topic - 8 : Inventory Manager

/*
 * INVENTORY MANAGER
 *
 * Store product names and quantities, then update stock levels.
 */

import java.util.ArrayList;

public class InventoryManager {
    static class Item {
        String name;
        int quantity;

        Item(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }

        public String toString() {
            return name + " (Stock: " + quantity + ")";
        }
    }

    public static void main(String[] args) {
        ArrayList<Item> inventory = new ArrayList<>();
        inventory.add(new Item("Keyboard", 12));
        inventory.add(new Item("Mouse", 20));
        inventory.add(new Item("Monitor", 5));

        String target = "Mouse";
        int addedStock = 8;

        for (Item item : inventory) {
            if (item.name.equalsIgnoreCase(target)) {
                item.quantity += addedStock;
                break;
            }
        }

        for (Item item : inventory) System.out.println(item);
    }
}
