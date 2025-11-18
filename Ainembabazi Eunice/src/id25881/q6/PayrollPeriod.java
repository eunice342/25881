package id25881.q6;

import java.util.Date;
import java.util.Scanner;

public class PayrollPeriod extends Employee {
    private int month;
    private int year;
    private Date startDate;
    private Date endDate;

    public PayrollPeriod(int id, Date createdDate, Date updatedDate,
                         String orgName, String orgCode, String rssbNumber, String contactEmail,
                         String deptName, String deptCode, String managerName,
                         int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                         int month, int year, Date startDate, Date endDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered);
        this.month = (month >= 1 && month <= 12) ? month : 1;
        this.year = (year >= 2000) ? year : 2000;
        this.startDate = (startDate == null) ? new Date() : startDate;
        this.endDate = (endDate == null) ? new Date() : endDate;
        if (month < 1 || month > 12) System.out.println("Error: Invalid month 25881");
        if (year < 2000) System.out.println("Error: Invalid year 25881");
    }

    public int getMonth() { return month; }
    public int getYear() { return year; }
    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }

    public static PayrollPeriod createFromInput(Scanner sc) {
        Employee emp = Employee.createFromInput(sc);
        System.out.println("Enter Month (1-12):");
        int month = sc.nextInt();
        System.out.println("Enter Year (>=2000):");
        int year = sc.nextInt();
        sc.nextLine();
        return new PayrollPeriod(emp.getId(), emp.getCreatedDate(), emp.getUpdatedDate(),
                emp.getOrgName(), emp.getOrgCode(), emp.getRssbNumber(), emp.getContactEmail(),
                emp.getDeptName(), emp.getDeptCode(), emp.getManagerName(),
                emp.getEmployeeID(), emp.getFullName(), emp.getPosition(), emp.getBaseSalary(), emp.isRssbRegistered(),
                month, year, new Date(), new Date());
    }
}
