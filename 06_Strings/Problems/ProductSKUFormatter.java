// Topic - 3 : Product SKU Formatter

/*
 * PRODUCT SKU FORMATTER
 *
 * This program normalizes product codes and creates a consistent SKU.
 */

public class ProductSKUFormatter {
    public static void main(String[] args) {
        String category = " electronics ";
        String product = " wireless mouse ";
        int productNumber = 42;

        // Normalizing Product Details
        String categoryCode = category.strip().substring(0, 3).toUpperCase();
        String productCode = product.strip().replace(" ", "-").toUpperCase();

        // Generating the SKU
        String sku = String.format("%s-%s-%04d", categoryCode, productCode, productNumber);
        System.out.println("Product SKU : " + sku);
    }
}
