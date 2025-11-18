package id25881.q6;

import java.util.Date;
import java.util.Scanner;

public final class Payslip extends Payroll {
    private int payslipNumber;
    private Date issueDate;

    public Payslip(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, java.util.Date startDate, java.util.Date endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   int payslipNumber, Date issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);
        this.payslipNumber = payslipNumber;
        this.issueDate = (issueDate == null) ? new Date() : issueDate;
    }

    public void generatePayslip() {
        System.out.println("===== PAYSLIP 25881 =====");
        System.out.println("Payslip No: " + payslipNumber);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("Employee: " + getFullName() + " | ID: " + getEmployeeID());
        System.out.println("Position: " + getPosition() + " | Department: " + getDeptName());
        System.out.println("Month/Year: " + getMonth() + "/" + getYear());
        System.out.println("Basic Pay: " + getBasicPay() + " 25881");
        System.out.println("Transport Allowance: " + getTransportAllowance() + " 25881");
        System.out.println("Housing Allowance: " + getHousingAllowance() + " 25881");
        System.out.println("Overtime: " + getOvertimeHours() + " x " + getOvertimeRate() + " = " + (getOvertimeHours()*getOvertimeRate()) + " 25881");
        System.out.println("Bonus: " + getBonus() + " 25881");
        System.out.println("Gross Salary: " + getGrossSalary() + " 25881");
        System.out.println("Deductions:");
        System.out.println("RSSB: " + getRssbContribution() + " 25881");
        System.out.println("PAYE: " + getPayeTax() + " 25881");
        System.out.println("Loan: " + getLoanDeduction() + " 25881");
        System.out.println("Total Deductions: " + getTotalDeductions() + " 25881");
        System.out.println("Net Salary: " + getNetSalary() + " 25881");
        System.out.println("=======================");
    }

    public static Payslip createFromInput(Scanner sc) {
        Payroll payroll = Payroll.createFromInput(sc);
        System.out.println("Enter Payslip Number:");
        int psNo = sc.nextInt();
        sc.nextLine();
        return new Payslip(payroll.getId(), payroll.getCreatedDate(), payroll.getUpdatedDate(),
                payroll.getOrgName(), payroll.getOrgCode(), payroll.getRssbNumber(), payroll.getContactEmail(),
                payroll.getDeptName(), payroll.getDeptCode(), payroll.getManagerName(),
                payroll.getEmployeeID(), payroll.getFullName(), payroll.getPosition(), payroll.getBaseSalary(), payroll.isRssbRegistered(),
                payroll.getMonth(), payroll.getYear(), payroll.getStartDate(), payroll.getEndDate(),
                payroll.getBasicPay(), payroll.getTransportAllowance(), payroll.getHousingAllowance(),
                payroll.getRssbContribution(), payroll.getPayeTax(), payroll.getLoanDeduction(),
                payroll.getOvertimeHours(), payroll.getOvertimeRate(), payroll.getBonus(),
                psNo, new Date());
    }
}
