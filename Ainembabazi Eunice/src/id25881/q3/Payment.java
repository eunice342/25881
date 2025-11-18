package id25881.q3;

import java.util.Date;
import java.util.Scanner;

public class Payment extends TaxAssessment {
    private Date paymentDate;
    private double paymentAmount;

    public Payment(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String authorityName, String region, String email,
                   String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address,
                   String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String employeeTIN,
                   String declarationMonth, double totalIncome,
                   Date assessmentDate, double assessedTax,
                   Date paymentDate, double paymentAmount) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax);
        this.paymentDate = (paymentDate == null) ? new Date() : paymentDate;
        this.paymentAmount = (paymentAmount > 0) ? paymentAmount : assessedTax;

        if (paymentAmount <= 0) System.out.println("Error: Payment amount must be > 0 25881");
    }

    //  Getters
    public Date getPaymentDate() { return paymentDate; }
    public double getPaymentAmount() { return paymentAmount; }

    public static Payment createFromInput(Scanner sc) {
        TaxAssessment ta = TaxAssessment.createFromInput(sc);
        Date date = new Date(); // simplified
        System.out.println("Enter Payment Amount:");
        double amount = sc.nextDouble(); sc.nextLine();
        return new Payment(ta.getId(), ta.getCreatedDate(), ta.getUpdatedDate(),
                ta.getAuthorityName(), ta.getRegion(), ta.getEmail(),
                ta.getCategoryName(), ta.getRate(), ta.getCode(),
                ta.getTin(), ta.getTaxpayerName(), ta.getAddress(),
                ta.getEmployerName(), ta.getEmployerTIN(), ta.getContact(),
                ta.getEmployeeName(), ta.getSalary(), ta.getEmployeeTIN(),
                ta.getDeclarationMonth(), ta.getTotalIncome(),
                ta.getAssessmentDate(), ta.getAssessedTax(),
                date, amount);
    }
}
