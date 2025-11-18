package id25881.q4;

import java.util.Scanner;

public class Department extends Organization {
    private String deptName;
    private String deptCode;

    public Department(int id, java.util.Date createdDate, java.util.Date updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        this.deptName = deptName;

        if (deptCode.length() < 3) {
            System.out.println("Error: Department code must be ≥ 3 chars 25881");
            this.deptCode = "XXX";
        } else this.deptCode = deptCode;
    }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }

    public static Department createFromInput(Scanner sc) {
        Organization org = Organization.createFromInput(sc);
        System.out.println("Enter Department Name:");
        String name = sc.nextLine();
        System.out.println("Enter Department Code:");
        String code = sc.nextLine();
        return new Department(org.getId(), org.getCreatedDate(), org.getUpdatedDate(),
                org.getOrgName(), org.getAddress(), org.getContactEmail(), name, code);
    }
}
