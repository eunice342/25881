package id25881.q2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== FLIGHT BOOKING SYSTEM 25881 ===");
        Ticket ticket = Ticket.createFromInput(sc);
        ticket.calculateFare();
        sc.close();
    }
}
