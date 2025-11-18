package id25881.q2;

import java.util.Scanner;

public class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, java.util.Date createdDate, java.util.Date updatedDate,
                  String airportName, String airportCode, String airportLocation,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, createdDate, updatedDate, airportName, airportCode, airportLocation,
                airlineName, airlineCode, contactEmail);
        this.flightNumber = flightNumber.isEmpty() ? "FN001" : flightNumber;
        this.departure = departure.isEmpty() ? "Unknown" : departure;
        this.destination = destination.isEmpty() ? "Unknown" : destination;
        this.baseFare = (baseFare > 0) ? baseFare : 100;

        if (baseFare <= 0) System.out.println("Error: Fare must be > 0 25881");
    }

    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public double getBaseFare() { return baseFare; }

    public static Flight createFromInput(Scanner sc) {
        Airline al = Airline.createFromInput(sc);
        System.out.println("Enter Flight Number:");
        String fn = sc.nextLine();
        System.out.println("Enter Departure:");
        String dep = sc.nextLine();
        System.out.println("Enter Destination:");
        String dest = sc.nextLine();
        System.out.println("Enter Base Fare:");
        double fare = sc.nextDouble(); sc.nextLine();
        return new Flight(al.getId(), al.getCreatedDate(), al.getUpdatedDate(),
                al.getAirportName(), al.getCode(), al.getLocation(),
                al.getAirlineName(), al.getAirlineCode(), al.getContactEmail(),
                fn, dep, dest, fare);
    }
}
