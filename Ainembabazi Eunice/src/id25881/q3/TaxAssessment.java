package id25881.q3;

import java.util.Date;
import java.util.Scanner;

public class TaxAssessment extends TaxDeclaration {
    private Date assessmentDate;
    private double assessedTax;

    public TaxAssessment(int id, java.util.Date createdDate, java.util.Date updatedDate,
                         String authorityName, String region, String email,
                         String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address,
                         String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String employeeTIN,
                         String declarationMonth, double totalIncome,
                         Date assessmentDate, double assessedTax) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome);
        this.assessmentDate = (assessmentDate == null) ? new Date() : assessmentDate;
        this.assessedTax = (assessedTax >= 0) ? assessedTax : 0;
    }

    // Getters
    public Date getAssessmentDate() { return assessmentDate; }
    public double getAssessedTax() { return assessedTax; }

    public static TaxAssessment createFromInput(Scanner sc) {
        TaxDeclaration td = TaxDeclaration.createFromInput(sc);
        Date date = new Date(); // simplified
        System.out.println("Enter Assessed Tax:");
        double tax = sc.nextDouble(); sc.nextLine();
        return new TaxAssessment(td.getId(), td.getCreatedDate(), td.getUpdatedDate(),
                td.getAuthorityName(), td.getRegion(), td.getEmail(),
                td.getCategoryName(), td.getRate(), td.getCode(),
                td.getTin(), td.getTaxpayerName(), td.getAddress(),
                td.getEmployerName(), td.getEmployerTIN(), td.getContact(),
                td.getEmployeeName(), td.getSalary(), td.getEmployeeTIN(),
                td.getDeclarationMonth(), td.getTotalIncome(),
                date, tax);
    }
}
