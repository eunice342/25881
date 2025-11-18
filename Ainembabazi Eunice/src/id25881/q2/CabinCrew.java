package id25881.q2;

import java.util.Scanner;

public class CabinCrew extends Pilot {
    private String crewName;
    private String role;
    private String shift; // Day/Night

    public CabinCrew(int id, java.util.Date createdDate, java.util.Date updatedDate,
                     String airportName, String airportCode, String airportLocation,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift) {
        super(id, createdDate, updatedDate, airportName, airportCode, airportLocation,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears);
        this.crewName = crewName.isEmpty() ? "Unknown" : crewName;
        this.role = role.isEmpty() ? "Crew" : role;
        this.shift = (shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night")) ? shift : "Day";
    }

    //  Getters
    public String getCrewName() { return crewName; }
    public String getRole() { return role; }
    public String getShift() { return shift; }

    public static CabinCrew createFromInput(Scanner sc) {
        Pilot pilot = Pilot.createFromInput(sc);
        System.out.println("Enter Crew Name:");
        String name = sc.nextLine();
        System.out.println("Enter Role:");
        String role = sc.nextLine();
        System.out.println("Enter Shift (Day/Night):");
        String shift = sc.nextLine();
        return new CabinCrew(pilot.getId(), pilot.getCreatedDate(), pilot.getUpdatedDate(),
                pilot.getAirportName(), pilot.getCode(), pilot.getLocation(),
                pilot.getAirlineName(), pilot.getAirlineCode(), pilot.getContactEmail(),
                pilot.getFlightNumber(), pilot.getDeparture(), pilot.getDestination(), pilot.getBaseFare(),
                pilot.getPilotName(), pilot.getLicenseNumber(), pilot.getExperienceYears(),
                name, role, shift);
    }
}
