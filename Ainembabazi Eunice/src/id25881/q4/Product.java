package id25881.q4;

import java.util.Scanner;

public class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int quantity;

    public Product(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact);

        this.productName = productName;

        if (unitPrice <= 0) {
            System.out.println("Error: Unit Price must be > 0 25881");
            this.unitPrice = 1;
        } else this.unitPrice = unitPrice;

        if (quantity < 0) {
            System.out.println("Error: Quantity must be ≥ 0 25881");
            this.quantity = 0;
        } else this.quantity = quantity;
    }

    public String getProductName() { return productName; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }

    public static Product createFromInput(Scanner sc) {
        Supplier sup = Supplier.createFromInput(sc);
        System.out.println("Enter Product Name:");
        String name = sc.nextLine();
        System.out.println("Enter Unit Price:");
        double price = sc.nextDouble();
        System.out.println("Enter Quantity:");
        int qty = sc.nextInt();
        sc.nextLine();
        return new Product(sup.getId(), sup.getCreatedDate(), sup.getUpdatedDate(),
                sup.getOrgName(), sup.getAddress(), sup.getContactEmail(),
                sup.getDeptName(), sup.getDeptCode(),
                sup.getSupplierName(), sup.getSupplierTIN(), sup.getContact(),
                name, price, qty);
    }
}
