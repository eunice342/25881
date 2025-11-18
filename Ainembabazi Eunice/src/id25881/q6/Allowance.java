package id25881.q6;

import java.util.Scanner;

public class Allowance extends Deduction {
    private double overtimeHours;
    private double overtimeRate;
    private double bonus;

    public Allowance(int id, java.util.Date createdDate, java.util.Date updatedDate,
                     String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, java.util.Date startDate, java.util.Date endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double rssbContribution, double payeTax, double loanDeduction,
                     double overtimeHours, double overtimeRate, double bonus) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction);
        this.overtimeHours = (overtimeHours >= 0) ? overtimeHours : 0;
        this.overtimeRate = (overtimeRate >= 0) ? overtimeRate : 0;
        this.bonus = (bonus >= 0) ? bonus : 0;
    }

    public double getOvertimeHours() { return overtimeHours; }
    public double getOvertimeRate() { return overtimeRate; }
    public double getBonus() { return bonus; }

    public static Allowance createFromInput(Scanner sc) {
        Deduction ded = Deduction.createFromInput(sc);
        System.out.println("Enter Overtime Hours:");
        double hours = sc.nextDouble();
        System.out.println("Enter Overtime Rate:");
        double rate = sc.nextDouble();
        System.out.println("Enter Bonus:");
        double bonus = sc.nextDouble();
        sc.nextLine();
        return new Allowance(ded.getId(), ded.getCreatedDate(), ded.getUpdatedDate(),
                ded.getOrgName(), ded.getOrgCode(), ded.getRssbNumber(), ded.getContactEmail(),
                ded.getDeptName(), ded.getDeptCode(), ded.getManagerName(),
                ded.getEmployeeID(), ded.getFullName(), ded.getPosition(), ded.getBaseSalary(), ded.isRssbRegistered(),
                ded.getMonth(), ded.getYear(), ded.getStartDate(), ded.getEndDate(),
                ded.getBasicPay(), ded.getTransportAllowance(), ded.getHousingAllowance(),
                ded.getRssbContribution(), ded.getPayeTax(), ded.getLoanDeduction(),
                hours, rate, bonus);
    }
}
