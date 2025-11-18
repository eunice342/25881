package id25881.q6;

import java.util.Scanner;

public class Payroll extends Allowance {
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public Payroll(int id, java.util.Date createdDate, java.util.Date updatedDate,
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
                rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);

        this.grossSalary = getBasicPay() + getTransportAllowance() + getHousingAllowance()
                + (getOvertimeHours() * getOvertimeRate()) + getBonus();
        this.totalDeductions = getRssbContribution() + getPayeTax() + getLoanDeduction();
        this.netSalary = grossSalary - totalDeductions;
    }

    public double getGrossSalary() { return grossSalary; }
    public double getTotalDeductions() { return totalDeductions; }
    public double getNetSalary() { return netSalary; }

    public static Payroll createFromInput(Scanner sc) {
        Allowance allow = Allowance.createFromInput(sc);
        return new Payroll(allow.getId(), allow.getCreatedDate(), allow.getUpdatedDate(),
                allow.getOrgName(), allow.getOrgCode(), allow.getRssbNumber(), allow.getContactEmail(),
                allow.getDeptName(), allow.getDeptCode(), allow.getManagerName(),
                allow.getEmployeeID(), allow.getFullName(), allow.getPosition(), allow.getBaseSalary(), allow.isRssbRegistered(),
                allow.getMonth(), allow.getYear(), allow.getStartDate(), allow.getEndDate(),
                allow.getBasicPay(), allow.getTransportAllowance(), allow.getHousingAllowance(),
                allow.getRssbContribution(), allow.getPayeTax(), allow.getLoanDeduction(),
                allow.getOvertimeHours(), allow.getOvertimeRate(), allow.getBonus());
    }
}
