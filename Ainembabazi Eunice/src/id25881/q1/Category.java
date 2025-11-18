package id25881.q1;

import java.util.Scanner;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(int id, java.util.Date createdDate, java.util.Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        this.categoryName = categoryName.isEmpty() ? "Unknown" : categoryName;
        this.categoryCode = (categoryCode.length() >= 3) ? categoryCode : "CAT";
        if (categoryCode.length() < 3) System.out.println("Error: Category code must be ≥ 3 chars 25881");
    }

    public String getCategoryName() { return categoryName; }
    public String getCategoryCode() { return categoryCode; }

    public static Category createFromInput(Scanner sc) {
        Warehouse wh = Warehouse.createFromInput(sc);
        System.out.println("Enter Category Name:");
        String name = sc.nextLine();
        System.out.println("Enter Category Code (≥3 chars):");
        String code = sc.nextLine();
        return new Category(wh.getId(), wh.getCreatedDate(), wh.getUpdatedDate(),
                wh.getWarehouseName(), wh.getLocation(), wh.getContactNumber(),
                name, code);
    }
}
