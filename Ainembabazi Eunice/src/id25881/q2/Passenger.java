package id25881.q2;

import java.util.Scanner;

public class Passenger extends CabinCrew {
    private String passengerName;
    private int age;
    private String gender; // Male/Female/Other

    public Passenger(int id, java.util.Date createdDate, java.util.Date updatedDate,
                     String airportName, String airportCode, String airportLocation,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age, String gender) {
        super(id, createdDate, updatedDate, airportName, airportCode, airportLocation,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift);
        this.passengerName = passengerName.isEmpty() ? "Unknown" : passengerName;
        this.age = (age > 0) ? age : 1;
        this.gender = (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("Other")) ? gender : "Other";
    }

    //  Getters
    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    public String getGender() { return gender; }

    public static Passenger createFromInput(Scanner sc) {
        CabinCrew crew = CabinCrew.createFromInput(sc);
        System.out.println("Enter Passenger Name:");
        String name = sc.nextLine();
        System.out.println("Enter Age:");
        int age = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Gender (Male/Female/Other):");
        String gender = sc.nextLine();
        return new Passenger(crew.getId(), crew.getCreatedDate(), crew.getUpdatedDate(),
                crew.getAirportName(), crew.getCode(), crew.getLocation(),
                crew.getAirlineName(), crew.getAirlineCode(), crew.getContactEmail(),
                crew.getFlightNumber(), crew.getDeparture(), crew.getDestination(), crew.getBaseFare(),
                crew.getPilotName(), crew.getLicenseNumber(), crew.getExperienceYears(),
                crew.getCrewName(), crew.getRole(), crew.getShift(),
                name, age, gender);
    }
}
