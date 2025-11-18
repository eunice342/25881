package id25881.q5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== ATTENDANCE MANAGEMENT SYSTEM 25881 ===");
        AttendanceSummary summary = AttendanceSummary.createFromInput(sc);
        summary.printSummary();
        sc.close();
    }
}
