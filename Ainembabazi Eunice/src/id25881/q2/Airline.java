package id25881.q2;

import java.util.Scanner;

public class Airline extends Airport {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String airportName, String airportCode, String airportLocation,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, airportCode, airportLocation);
        this.airlineName = airlineName.isEmpty() ? "Unknown" : airlineName;
        this.airlineCode = (airlineCode.length() >= 2 && airlineCode.length() <= 4) ? airlineCode : "AA";
        this.contactEmail = (contactEmail.contains("@")) ? contactEmail : "email@domain.com";

        if (!contactEmail.contains("@")) System.out.println("Error: Invalid email 25881");
    }

    public String getAirlineName() { return airlineName; }
    public String getAirlineCode() { return airlineCode; }
    public String getContactEmail() { return contactEmail; }

    public static Airline createFromInput(Scanner sc) {
        Airport ap = Airport.createFromInput(sc);
        System.out.println("Enter Airline Name:");
        String name = sc.nextLine();
        System.out.println("Enter Airline Code (2-4 letters):");
        String code = sc.nextLine();
        System.out.println("Enter Contact Email:");
        String email = sc.nextLine();
        return new Airline(ap.getId(), ap.getCreatedDate(), ap.getUpdatedDate(),
                ap.getAirportName(), ap.getCode(), ap.getLocation(),
                name, code, email);
    }
}
