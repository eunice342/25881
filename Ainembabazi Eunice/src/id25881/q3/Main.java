package id25881.q3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== TAX ADMINISTRATION SYSTEM 25881 ===");
        TaxRecord record = TaxRecord.createFromInput(sc);
        record.computeTax();
        sc.close();
    }
}
