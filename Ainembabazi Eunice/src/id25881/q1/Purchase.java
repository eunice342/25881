package id25881.q1;

import java.util.Date;
import java.util.Scanner;

public class Purchase extends StockItem {
    private Date purchaseDate;
    private int purchasedQuantity;
    private String supplierName;

    public Purchase(int id, java.util.Date createdDate, java.util.Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supName, String supEmail, String supPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    Date purchaseDate, int purchasedQuantity, String supplierName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supName, supEmail, supPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        this.purchaseDate = (purchaseDate == null) ? new Date() : purchaseDate;
        this.purchasedQuantity = (purchasedQuantity > 0) ? purchasedQuantity : 0;
        this.supplierName = supplierName.isEmpty() ? supName : supplierName;
        if (purchasedQuantity <= 0) System.out.println("Error: Quantity must be > 0 25881");
    }

    public Date getPurchaseDate() { return purchaseDate; }
    public int getPurchasedQuantity() { return purchasedQuantity; }
    public String getSupplierName() { return supplierName; }

    public static Purchase createFromInput(Scanner sc) {
        StockItem si = StockItem.createFromInput(sc);
        System.out.println("Enter Purchase Date (yyyy-mm-dd):");
        Date date = new Date(); // Simplified for demo
        System.out.println("Enter Purchased Quantity:");
        int qty = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Supplier Name:");
        String supName = sc.nextLine();
        return new Purchase(si.getId(), si.getCreatedDate(), si.getUpdatedDate(),
                si.getWarehouseName(), si.getLocation(), si.getContactNumber(),
                si.getCategoryName(), si.getCategoryCode(),
                si.getSupplierName(), si.getSupplierEmail(), si.getSupplierPhone(),
                si.getProductName(), si.getUnitPrice(), si.getStockLimit(),
                si.getQuantityAvailable(), si.getReorderLevel(),
                date, qty, supName);
    }
}
