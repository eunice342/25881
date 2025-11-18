package id25881.q6;

import java.util.Scanner;

public class Employee extends Department {
    private int employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, java.util.Date createdDate, java.util.Date updatedDate,
                    String orgName, String orgCode, String rssbNumber, String contactEmail,
                    String deptName, String deptCode, String managerName,
                    int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail, deptName, deptCode, managerName);

        this.employeeID = (employeeID >= 1000) ? employeeID : 1000;
        this.fullName = fullName.isEmpty() ? "Unknown" : fullName;
        this.position = position.isEmpty() ? "Staff" : position;
        this.baseSalary = (baseSalary > 0) ? baseSalary : 0;
        this.rssbRegistered = rssbRegistered;
        if (baseSalary <= 0) System.out.println("Error: Base Salary must be > 0 25881");
    }

    public int getEmployeeID() { return employeeID; }
    public String getFullName() { return fullName; }
    public String getPosition() { return position; }
    public double getBaseSalary() { return baseSalary; }
    public boolean isRssbRegistered() { return rssbRegistered; }

    public static Employee createFromInput(Scanner sc) {
        Department dept = Department.createFromInput(sc);
        System.out.println("Enter Employee ID:");
        int empID = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Full Name:");
        String fullName = sc.nextLine();
        System.out.println("Enter Position:");
        String pos = sc.nextLine();
        System.out.println("Enter Base Salary:");
        double salary = sc.nextDouble();
        System.out.println("Is RSSB Registered? (true/false):");
        boolean rssb = sc.nextBoolean(); sc.nextLine();
        return new Employee(dept.getId(), dept.getCreatedDate(), dept.getUpdatedDate(),
                dept.getOrgName(), dept.getOrgCode(), dept.getRssbNumber(), dept.getContactEmail(),
                dept.getDeptName(), dept.getDeptCode(), dept.getManagerName(),
                empID, fullName, pos, salary, rssb);
    }
}
