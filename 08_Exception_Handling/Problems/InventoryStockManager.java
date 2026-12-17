// Topic - 5 : Inventory Stock Manager
/*
 * INVENTORY STOCK MANAGER
 * Prevent invalid stock updates and sales beyond available stock.
 */
class StockException extends Exception {
    StockException(String message) { super(message); }
}
public class InventoryStockManager {
    static int stock = 15;

    static void sell(int quantity) throws StockException {
        if (quantity <= 0) throw new StockException("Quantity must be positive.");
        if (quantity > stock) throw new StockException("Not enough stock.");
        stock -= quantity;
    }

    public static void main(String[] args) {
        try {
            sell(20);
        } catch (StockException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Available stock: " + stock);
    }
}
