package id25881.q6;

import java.util.Scanner;

public class Department extends Organization {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, java.util.Date createdDate, java.util.Date updatedDate,
                      String orgName, String orgCode, String rssbNumber, String contactEmail,
                      String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);

        this.deptName = (deptName.isEmpty()) ? "Unknown" : deptName;
        this.deptCode = (deptCode.length() >= 3) ? deptCode : "DEP";
        this.managerName = (managerName.isEmpty()) ? "Manager" : managerName;
    }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }
    public String getManagerName() { return managerName; }

    public static Department createFromInput(Scanner sc) {
        Organization org = Organization.createFromInput(sc);
        System.out.println("Enter Department Name:");
        String deptName = sc.nextLine();
        System.out.println("Enter Department Code:");
        String deptCode = sc.nextLine();
        System.out.println("Enter Manager Name:");
        String manager = sc.nextLine();
        return new Department(org.getId(), org.getCreatedDate(), org.getUpdatedDate(),
                org.getOrgName(), org.getOrgCode(), org.getRssbNumber(), org.getContactEmail(),
                deptName, deptCode, manager);
    }
}
