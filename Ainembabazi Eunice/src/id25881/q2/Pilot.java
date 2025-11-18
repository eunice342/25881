package id25881.q2;

import java.util.Scanner;

public class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(int id, java.util.Date createdDate, java.util.Date updatedDate,
                 String airportName, String airportCode, String airportLocation,
                 String airlineName, String airlineCode, String contactEmail,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {
        super(id, createdDate, updatedDate, airportName, airportCode, airportLocation,
                airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare);
        this.pilotName = pilotName.isEmpty() ? "Unknown" : pilotName;
        this.licenseNumber = licenseNumber.isEmpty() ? "LIC000" : licenseNumber;
        this.experienceYears = (experienceYears >= 2) ? experienceYears : 2;
        if (experienceYears < 2) System.out.println("Error: Pilot must have ≥ 2 years experience 25881");
    }

    //  Getters
    public String getPilotName() { return pilotName; }
    public String getLicenseNumber() { return licenseNumber; }
    public int getExperienceYears() { return experienceYears; }

    public static Pilot createFromInput(Scanner sc) {
        Flight fl = Flight.createFromInput(sc);
        System.out.println("Enter Pilot Name:");
        String name = sc.nextLine();
        System.out.println("Enter License Number:");
        String lic = sc.nextLine();
        System.out.println("Enter Experience Years:");
        int exp = sc.nextInt(); sc.nextLine();
        return new Pilot(fl.getId(), fl.getCreatedDate(), fl.getUpdatedDate(),
                fl.getAirportName(), fl.getCode(), fl.getLocation(),
                fl.getAirlineName(), fl.getAirlineCode(), fl.getContactEmail(),
                fl.getFlightNumber(), fl.getDeparture(), fl.getDestination(), fl.getBaseFare(),
                name, lic, exp);
    }
}
