package id25881.q6;

import java.util.Scanner;

public class SalaryStructure extends PayrollPeriod {
    private double basicPay;
    private double transportAllowance;
    private double housingAllowance;

    public SalaryStructure(int id, java.util.Date createdDate, java.util.Date updatedDate,
                           String orgName, String orgCode, String rssbNumber, String contactEmail,
                           String deptName, String deptCode, String managerName,
                           int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                           int month, int year, java.util.Date startDate, java.util.Date endDate,
                           double basicPay, double transportAllowance, double housingAllowance) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate);
        this.basicPay = (basicPay >= 0) ? basicPay : 0;
        this.transportAllowance = (transportAllowance >= 0) ? transportAllowance : 0;
        this.housingAllowance = (housingAllowance >= 0) ? housingAllowance : 0;
    }

    public double getBasicPay() { return basicPay; }
    public double getTransportAllowance() { return transportAllowance; }
    public double getHousingAllowance() { return housingAllowance; }

    public static SalaryStructure createFromInput(Scanner sc) {
        PayrollPeriod pp = PayrollPeriod.createFromInput(sc);
        System.out.println("Enter Basic Pay:");
        double basic = sc.nextDouble();
        System.out.println("Enter Transport Allowance:");
        double transport = sc.nextDouble();
        System.out.println("Enter Housing Allowance:");
        double housing = sc.nextDouble();
        sc.nextLine();
        return new SalaryStructure(pp.getId(), pp.getCreatedDate(), pp.getUpdatedDate(),
                pp.getOrgName(), pp.getOrgCode(), pp.getRssbNumber(), pp.getContactEmail(),
                pp.getDeptName(), pp.getDeptCode(), pp.getManagerName(),
                pp.getEmployeeID(), pp.getFullName(), pp.getPosition(), pp.getBaseSalary(), pp.isRssbRegistered(),
                pp.getMonth(), pp.getYear(), pp.getStartDate(), pp.getEndDate(),
                basic, transport, housing);
    }
}
