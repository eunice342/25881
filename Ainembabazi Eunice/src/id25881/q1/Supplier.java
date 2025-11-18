package id25881.q1;

import java.util.Scanner;

public class Supplier extends Category {
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone;

    public Supplier(int id, java.util.Date createdDate, java.util.Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode);
        this.supplierName = supplierName.isEmpty() ? "Unknown" : supplierName;
        this.supplierEmail = (supplierEmail.contains("@")) ? supplierEmail : "email@domain.com";
        this.supplierPhone = (supplierPhone.matches("\\d{10}")) ? supplierPhone : "0000000000";

        if (!supplierEmail.contains("@")) System.out.println("Error: Invalid email 25881");
        if (!supplierPhone.matches("\\d{10}")) System.out.println("Error: Phone must be 10 digits 25881");
    }

    public String getSupplierName() { return supplierName; }
    public String getSupplierEmail() { return supplierEmail; }
    public String getSupplierPhone() { return supplierPhone; }

    public static Supplier createFromInput(Scanner sc) {
        Category cat = Category.createFromInput(sc);
        System.out.println("Enter Supplier Name:");
        String name = sc.nextLine();
        System.out.println("Enter Supplier Email:");
        String email = sc.nextLine();
        System.out.println("Enter Supplier Phone (10 digits):");
        String phone = sc.nextLine();
        return new Supplier(cat.getId(), cat.getCreatedDate(), cat.getUpdatedDate(),
                cat.getWarehouseName(), cat.getLocation(), cat.getContactNumber(),
                cat.getCategoryName(), cat.getCategoryCode(),
                name, email, phone);
    }
}
