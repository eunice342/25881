package id25881.q6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== PAYROLL MANAGEMENT SYSTEM 25881 ===");
        Payslip payslip = Payslip.createFromInput(sc);
        payslip.generatePayslip();
        sc.close();
    }
}
