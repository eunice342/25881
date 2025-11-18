package id25881.q3;

import java.util.Scanner;

public class Employee extends Employer {
    private String employeeName;
    private double salary;
    private String employeeTIN;

    public Employee(int id, java.util.Date createdDate, java.util.Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String employeeTIN) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact);
        this.employeeName = employeeName.isEmpty() ? "Unknown" : employeeName;
        this.salary = (salary > 0) ? salary : 1000;
        this.employeeTIN = (employeeTIN.matches("\\d{9}")) ? employeeTIN : "000000000";

        if (salary <= 0) System.out.println("Error: Salary must be > 0 25881");
        if (!employeeTIN.matches("\\d{9}")) System.out.println("Error: Employee TIN must be 9 digits 25881");
    }

    // Getters
    public String getEmployeeName() { return employeeName; }
    public double getSalary() { return salary; }
    public String getEmployeeTIN() { return employeeTIN; }

    public static Employee createFromInput(Scanner sc) {
        Employer emp = Employer.createFromInput(sc);
        System.out.println("Enter Employee Name:");
        String name = sc.nextLine();
        System.out.println("Enter Salary:");
        double salary = sc.nextDouble(); sc.nextLine();
        System.out.println("Enter Employee TIN (9 digits):");
        String tin = sc.nextLine();
        return new Employee(emp.getId(), emp.getCreatedDate(), emp.getUpdatedDate(),
                emp.getAuthorityName(), emp.getRegion(), emp.getEmail(),
                emp.getCategoryName(), emp.getRate(), emp.getCode(),
                emp.getTin(), emp.getTaxpayerName(), emp.getAddress(),
                emp.getEmployerName(), emp.getEmployerTIN(), emp.getContact(),
                name, salary, tin);
    }
}
