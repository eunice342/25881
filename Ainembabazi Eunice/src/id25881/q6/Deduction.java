package id25881.q6;

import java.util.Scanner;

public class Deduction extends SalaryStructure {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, java.util.Date createdDate, java.util.Date updatedDate,
                     String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, java.util.Date startDate, java.util.Date endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double rssbContribution, double payeTax, double loanDeduction) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance);
        this.rssbContribution = (rssbContribution == 0) ? basicPay * 0.05 : rssbContribution;
        this.payeTax = (payeTax >= 0) ? payeTax : 0;
        this.loanDeduction = (loanDeduction >= 0) ? loanDeduction : 0;
    }

    public double getRssbContribution() { return rssbContribution; }
    public double getPayeTax() { return payeTax; }
    public double getLoanDeduction() { return loanDeduction; }

    public static Deduction createFromInput(Scanner sc) {
        SalaryStructure ss = SalaryStructure.createFromInput(sc);
        System.out.println("Enter RSSB Contribution (will default 5% of Basic if 0):");
        double rssb = sc.nextDouble();
        System.out.println("Enter PAYE Tax:");
        double paye = sc.nextDouble();
        System.out.println("Enter Loan Deduction:");
        double loan = sc.nextDouble();
        sc.nextLine();
        return new Deduction(ss.getId(), ss.getCreatedDate(), ss.getUpdatedDate(),
                ss.getOrgName(), ss.getOrgCode(), ss.getRssbNumber(), ss.getContactEmail(),
                ss.getDeptName(), ss.getDeptCode(), ss.getManagerName(),
                ss.getEmployeeID(), ss.getFullName(), ss.getPosition(), ss.getBaseSalary(), ss.isRssbRegistered(),
                ss.getMonth(), ss.getYear(), ss.getStartDate(), ss.getEndDate(),
                ss.getBasicPay(), ss.getTransportAllowance(), ss.getHousingAllowance(),
                rssb, paye, loan);
    }
}
