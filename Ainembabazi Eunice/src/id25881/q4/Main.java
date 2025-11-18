package id25881.q4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== PROCUREMENT MANAGEMENT SYSTEM 25881 ===");
        ProcurementReport report = ProcurementReport.createFromInput(sc);
        report.printReport();
        System.out.println("Total Invoice Amount: " + report.calculateTotal());
        sc.close();
    }
}
