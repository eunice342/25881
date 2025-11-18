package id25881.q1;

import java.util.Scanner;

public class Inventory extends Sale {
    private int totalItems;
    private double stockValue;

    public Inventory(int id, java.util.Date createdDate, java.util.Date updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supName, String supEmail, String supPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel,
                     java.util.Date purchaseDate, int purchasedQuantity, String supplierName,
                     java.util.Date saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supName, supEmail, supPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, supplierName, saleDate, soldQuantity, customerName);

        this.totalItems = getQuantityAvailable() + getPurchasedQuantity() - getSoldQuantity();
        this.stockValue = totalItems * getUnitPrice();
    }

    public int getTotalItems() { return totalItems; }
    public double getStockValue() { return stockValue; }

    public static Inventory createFromInput(Scanner sc) {
        Sale sale = Sale.createFromInput(sc);
        return new Inventory(sale.getId(), sale.getCreatedDate(), sale.getUpdatedDate(),
                sale.getWarehouseName(), sale.getLocation(), sale.getContactNumber(),
                sale.getCategoryName(), sale.getCategoryCode(),
                sale.getSupplierName(), sale.getSupplierEmail(), sale.getSupplierPhone(),
                sale.getProductName(), sale.getUnitPrice(), sale.getStockLimit(),
                sale.getQuantityAvailable(), sale.getReorderLevel(),
                sale.getPurchaseDate(), sale.getPurchasedQuantity(), sale.getSupplierName(),
                sale.getSaleDate(), sale.getSoldQuantity(), sale.getCustomerName());
    }
}
