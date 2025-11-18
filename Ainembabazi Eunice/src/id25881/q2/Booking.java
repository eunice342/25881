package id25881.q2;

import java.util.Date;
import java.util.Scanner;

public class Booking extends Passenger {
    private Date bookingDate;
    private String seatNumber;
    private String travelClass; // Economy/Business/First

    public Booking(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String airportName, String airportCode, String airportLocation,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender,
                   Date bookingDate, String seatNumber, String travelClass) {
        super(id, createdDate, updatedDate, airportName, airportCode, airportLocation,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender);
        this.bookingDate = (bookingDate == null) ? new Date() : bookingDate;
        this.seatNumber = seatNumber.isEmpty() ? "1A" : seatNumber;
        this.travelClass = (travelClass.equalsIgnoreCase("Economy") ||
                travelClass.equalsIgnoreCase("Business") ||
                travelClass.equalsIgnoreCase("First")) ? travelClass : "Economy";
    }

    //  Getters
    public Date getBookingDate() { return bookingDate; }
    public String getSeatNumber() { return seatNumber; }
    public String getTravelClass() { return travelClass; }

    public static Booking createFromInput(Scanner sc) {
        Passenger p = Passenger.createFromInput(sc);
        System.out.println("Enter Booking Date (yyyy-mm-dd):");
        Date date = new Date(); // simplified
        System.out.println("Enter Seat Number:");
        String seat = sc.nextLine();
        System.out.println("Enter Travel Class (Economy/Business/First):");
        String tClass = sc.nextLine();
        return new Booking(p.getId(), p.getCreatedDate(), p.getUpdatedDate(),
                p.getAirportName(), p.getCode(), p.getLocation(),
                p.getAirlineName(), p.getAirlineCode(), p.getContactEmail(),
                p.getFlightNumber(), p.getDeparture(), p.getDestination(), p.getBaseFare(),
                p.getPilotName(), p.getLicenseNumber(), p.getExperienceYears(),
                p.getCrewName(), p.getRole(), p.getShift(),
                p.getPassengerName(), p.getAge(), p.getGender(),
                date, seat, tClass);
    }
}
