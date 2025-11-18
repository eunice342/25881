package id25881.q1;

import java.util.Scanner;

public class Warehouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber;

    public Warehouse(int id, java.util.Date createdDate, java.util.Date updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        this.warehouseName = warehouseName.isEmpty() ? "Unknown" : warehouseName;
        this.location = location.isEmpty() ? "Unknown" : location;
        this.contactNumber = (contactNumber.matches("\\d{10}")) ? contactNumber : "0000000000";
        if (!contactNumber.matches("\\d{10}")) System.out.println("Error: Phone must be 10 digits 25881");
    }

    public String getWarehouseName() { return warehouseName; }
    public String getLocation() { return location; }
    public String getContactNumber() { return contactNumber; }

    public static Warehouse createFromInput(Scanner sc) {
        System.out.println("Enter Warehouse ID:");
        int id = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Warehouse Name:");
        String name = sc.nextLine();
        System.out.println("Enter Location:");
        String loc = sc.nextLine();
        System.out.println("Enter Contact Number (10 digits):");
        String phone = sc.nextLine();
        return new Warehouse(id, new java.util.Date(), new java.util.Date(), name, loc, phone);
    }
}
