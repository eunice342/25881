package id25881.q1;

import java.util.Date;
import java.util.Scanner;

public class Sale extends Purchase {
    private Date saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, java.util.Date createdDate, java.util.Date updatedDate,
                String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supName, String supEmail, String supPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                Date purchaseDate, int purchasedQuantity, String supplierName,
                Date saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supName, supEmail, supPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, supplierName);

        this.saleDate = (saleDate == null) ? new Date() : saleDate;
        this.soldQuantity = (soldQuantity > 0) ? soldQuantity : 0;
        this.customerName = customerName.isEmpty() ? "Unknown" : customerName;

        if (soldQuantity <= 0) System.out.println("Error: Sold quantity must be > 0 25881");
    }

    public Date getSaleDate() { return saleDate; }
    public int getSoldQuantity() { return soldQuantity; }
    public String getCustomerName() { return customerName; }

    public static Sale createFromInput(Scanner sc) {
        Purchase pur = Purchase.createFromInput(sc);
        System.out.println("Enter Sale Date (yyyy-mm-dd):");
        Date date = new Date(); // Simplified for demo
        System.out.println("Enter Sold Quantity:");
        int soldQty = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Customer Name:");
        String customer = sc.nextLine();
        return new Sale(pur.getId(), pur.getCreatedDate(), pur.getUpdatedDate(),
                pur.getWarehouseName(), pur.getLocation(), pur.getContactNumber(),
                pur.getCategoryName(), pur.getCategoryCode(),
                pur.getSupplierName(), pur.getSupplierEmail(), pur.getSupplierPhone(),
                pur.getProductName(), pur.getUnitPrice(), pur.getStockLimit(),
                pur.getQuantityAvailable(), pur.getReorderLevel(),
                pur.getPurchaseDate(), pur.getPurchasedQuantity(), pur.getSupplierName(),
                date, soldQty, customer);
    }
}
