package id25881.q1;

import java.util.Date;
import java.util.Scanner;

public final class StockReport extends Inventory {
    private Date reportDate;
    private String remarks;

    public StockReport(int id, java.util.Date createdDate, java.util.Date updatedDate,
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supName, String supEmail, String supPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       java.util.Date purchaseDate, int purchasedQuantity, String supplierName,
                       java.util.Date saleDate, int soldQuantity, String customerName,
                       Date reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supName, supEmail, supPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, supplierName, saleDate, soldQuantity, customerName);
        this.reportDate = (reportDate == null) ? new Date() : reportDate;
        this.remarks = remarks.isEmpty() ? "No remarks" : remarks;
    }

    public void generateReport() {
        System.out.println("===== STOCK REPORT 25881 =====");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Warehouse: " + getWarehouseName());
        System.out.println("Category: " + getCategoryName() + " (" + getCategoryCode() + ")");
        System.out.println("Supplier: " + getSupplierName() + " | Contact: " + getSupplierPhone());
        System.out.println("Product: " + getProductName() + " | Unit Price: " + getUnitPrice() + " 25881");
        System.out.println("Total Items: " + getTotalItems() + " 25881");
        System.out.println("Stock Value: " + getStockValue() + " 25881");
        System.out.println("Remarks: " + remarks);
        System.out.println("==============================");
    }

    public static StockReport createFromInput(Scanner sc) {
        Inventory inv = Inventory.createFromInput(sc);
        System.out.println("Enter Remarks:");
        String rem = sc.nextLine();
        return new StockReport(inv.getId(), inv.getCreatedDate(), inv.getUpdatedDate(),
                inv.getWarehouseName(), inv.getLocation(), inv.getContactNumber(),
                inv.getCategoryName(), inv.getCategoryCode(),
                inv.getSupplierName(), inv.getSupplierEmail(), inv.getSupplierPhone(),
                inv.getProductName(), inv.getUnitPrice(), inv.getStockLimit(),
                inv.getQuantityAvailable(), inv.getReorderLevel(),
                inv.getPurchaseDate(), inv.getPurchasedQuantity(), inv.getSupplierName(),
                inv.getSaleDate(), inv.getSoldQuantity(), inv.getCustomerName(),
                new Date(), rem);
    }
}
