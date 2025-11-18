package id25881.q1;

import java.util.Scanner;

public class StockItem extends Product {
    private int quantityAvailable;
    private int reorderLevel;

    public StockItem(int id, java.util.Date createdDate, java.util.Date updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit);

        this.quantityAvailable = (quantityAvailable >= 0) ? quantityAvailable : 0;
        this.reorderLevel = (reorderLevel >= 0) ? reorderLevel : 0;
    }

    public int getQuantityAvailable() { return quantityAvailable; }
    public int getReorderLevel() { return reorderLevel; }

    public static StockItem createFromInput(Scanner sc) {
        Product prod = Product.createFromInput(sc);
        System.out.println("Enter Quantity Available:");
        int qty = sc.nextInt();
        System.out.println("Enter Reorder Level:");
        int reorder = sc.nextInt(); sc.nextLine();
        return new StockItem(prod.getId(), prod.getCreatedDate(), prod.getUpdatedDate(),
                prod.getWarehouseName(), prod.getLocation(), prod.getContactNumber(),
                prod.getCategoryName(), prod.getCategoryCode(),
                prod.getSupplierName(), prod.getSupplierEmail(), prod.getSupplierPhone(),
                prod.getProductName(), prod.getUnitPrice(), prod.getStockLimit(),
                qty, reorder);
    }
}
