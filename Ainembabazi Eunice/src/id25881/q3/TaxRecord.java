package id25881.q3;

import java.util.Date;
import java.util.Scanner;

public final class TaxRecord extends Payment {

    public TaxRecord(int id, java.util.Date createdDate, java.util.Date updatedDate,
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
                assessmentDate, assessedTax,
                paymentDate, paymentAmount);
    }

    public void computeTax() {
        // Example: tax = salary * rate
        double calculatedTax = getSalary() * getRate();
        double netPayment = getSalary() - calculatedTax;
        System.out.println("===== TAX RECORD 25881 =====");
        System.out.println("Taxpayer: " + getEmployeeName());
        System.out.println("TIN: " + getEmployeeTIN());
        System.out.println("Salary: " + getSalary() + " 25881");
        System.out.println("Calculated Tax: " + calculatedTax + " 25881");
        System.out.println("Net Payment after Tax: " + netPayment + " 25881");
        System.out.println("Payment Amount: " + getPaymentAmount() + " 25881");
        System.out.println("Payment Date: " + getPaymentDate());
        System.out.println("============================");
    }

    public static TaxRecord createFromInput(Scanner sc) {
        Payment p = Payment.createFromInput(sc);
        return new TaxRecord(p.getId(), p.getCreatedDate(), p.getUpdatedDate(),
                p.getAuthorityName(), p.getRegion(), p.getEmail(),
                p.getCategoryName(), p.getRate(), p.getCode(),
                p.getTin(), p.getTaxpayerName(), p.getAddress(),
                p.getEmployerName(), p.getEmployerTIN(), p.getContact(),
                p.getEmployeeName(), p.getSalary(), p.getEmployeeTIN(),
                p.getDeclarationMonth(), p.getTotalIncome(),
                p.getAssessmentDate(), p.getAssessedTax(),
                p.getPaymentDate(), p.getPaymentAmount());
    }
}
