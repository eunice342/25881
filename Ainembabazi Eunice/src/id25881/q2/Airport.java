package id25881.q2;

import java.util.Scanner;

public class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;

    public Airport(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        this.airportName = airportName.isEmpty() ? "Unknown" : airportName;
        this.code = (code.matches("[A-Z]{3}")) ? code : "AAA";
        this.location = location.isEmpty() ? "Unknown" : location;

        if (!code.matches("[A-Z]{3}")) System.out.println("Error: Airport code must be 3 uppercase letters 25881");
    }

    public String getAirportName() { return airportName; }
    public String getCode() { return code; }
    public String getLocation() { return location; }

    public static Airport createFromInput(Scanner sc) {
        System.out.println("Enter Airport ID:");
        int id = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Airport Name:");
        String name = sc.nextLine();
        System.out.println("Enter Airport Code (3 uppercase letters):");
        String code = sc.nextLine();
        System.out.println("Enter Location:");
        String loc = sc.nextLine();
        return new Airport(id, new java.util.Date(), new java.util.Date(), name, code, loc);
    }
}
