package id25881.q3;

import java.util.Scanner;

public class TaxDeclaration extends Employee {
    private String declarationMonth;
    private double totalIncome;

    public TaxDeclaration(int id, java.util.Date createdDate, java.util.Date updatedDate,
                          String authorityName, String region, String email,
                          String categoryName, double rate, String code,
                          String tin, String taxpayerName, String address,
                          String employerName, String employerTIN, String contact,
                          String employeeName, double salary, String employeeTIN,
                          String declarationMonth, double totalIncome) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN);
        this.declarationMonth = declarationMonth.isEmpty() ? "January" : declarationMonth;
        this.totalIncome = (totalIncome >= 0) ? totalIncome : 0;
    }

    // Getters
    public String getDeclarationMonth() { return declarationMonth; }
    public double getTotalIncome() { return totalIncome; }

    public static TaxDeclaration createFromInput(Scanner sc) {
        Employee emp = Employee.createFromInput(sc);
        System.out.println("Enter Declaration Month:");
        String month = sc.nextLine();
        System.out.println("Enter Total Income:");
        double income = sc.nextDouble(); sc.nextLine();
        return new TaxDeclaration(emp.getId(), emp.getCreatedDate(), emp.getUpdatedDate(),
                emp.getAuthorityName(), emp.getRegion(), emp.getEmail(),
                emp.getCategoryName(), emp.getRate(), emp.getCode(),
                emp.getTin(), emp.getTaxpayerName(), emp.getAddress(),
                emp.getEmployerName(), emp.getEmployerTIN(), emp.getContact(),
                emp.getEmployeeName(), emp.getSalary(), emp.getEmployeeTIN(),
                month, income);
    }
}
