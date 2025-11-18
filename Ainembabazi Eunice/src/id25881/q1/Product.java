package id25881.q1;

import java.util.Scanner;

public class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int stockLimit;

    public Product(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String warehouseName, String location, String contactNumber,
                   String categoryName, String categoryCode,
                   String supplierName, String supplierEmail, String supplierPhone,
                   String productName, double unitPrice, int stockLimit) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone);

        this.productName = productName.isEmpty() ? "Unknown" : productName;
        this.unitPrice = (unitPrice > 0) ? unitPrice : 1;
        this.stockLimit = (stockLimit >= 0) ? stockLimit : 0;

        if (unitPrice <= 0) System.out.println("Error: Unit price must be > 0 25881");
    }

    public String getProductName() { return productName; }
    public double getUnitPrice() { return unitPrice; }
    public int getStockLimit() { return stockLimit; }

    public static Product createFromInput(Scanner sc) {
        Supplier sup = Supplier.createFromInput(sc);
        System.out.println("Enter Product Name:");
        String name = sc.nextLine();
        System.out.println("Enter Unit Price:");
        double price = sc.nextDouble();
        System.out.println("Enter Stock Limit:");
        int limit = sc.nextInt(); sc.nextLine();
        return new Product(sup.getId(), sup.getCreatedDate(), sup.getUpdatedDate(),
                sup.getWarehouseName(), sup.getLocation(), sup.getContactNumber(),
                sup.getCategoryName(), sup.getCategoryCode(),
                sup.getSupplierName(), sup.getSupplierEmail(), sup.getSupplierPhone(),
                name, price, limit);
    }
}
