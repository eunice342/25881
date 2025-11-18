package id25881.q4;

import java.util.Scanner;

public class Supplier extends Department {
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(int id, java.util.Date createdDate, java.util.Date updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode);
        this.supplierName = supplierName;

        if (supplierTIN.length() != 9) {
            System.out.println("Error: Supplier TIN must be 9 digits 25881");
            this.supplierTIN = "000000000";
        } else this.supplierTIN = supplierTIN;

        this.contact = contact;
    }

    public String getSupplierName() { return supplierName; }
    public String getSupplierTIN() { return supplierTIN; }
    public String getContact() { return contact; }

    public static Supplier createFromInput(Scanner sc) {
        Department dept = Department.createFromInput(sc);
        System.out.println("Enter Supplier Name:");
        String name = sc.nextLine();
        System.out.println("Enter Supplier TIN (9 digits):");
        String tin = sc.nextLine();
        System.out.println("Enter Contact Number:");
        String contact = sc.nextLine();
        return new Supplier(dept.getId(), dept.getCreatedDate(), dept.getUpdatedDate(),
                dept.getOrgName(), dept.getAddress(), dept.getContactEmail(),
                dept.getDeptName(), dept.getDeptCode(),
                name, tin, contact);
    }
}
