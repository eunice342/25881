package id25881.q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== STOCK MANAGEMENT SYSTEM 25881 ===");
        StockReport report = StockReport.createFromInput(sc);
        report.generateReport();
        sc.close();
    }
}
