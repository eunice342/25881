package id25881.q2;

import java.util.Date;
import java.util.Scanner;

public final class Ticket extends Payment {
    private String ticketNumber;
    private Date issueDate;

    public Ticket(int id, java.util.Date createdDate, java.util.Date updatedDate,
                  String airportName, String airportCode, String airportLocation,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender,
                  Date bookingDate, String seatNumber, String travelClass,
                  Date paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, Date issueDate) {
        super(id, createdDate, updatedDate, airportName, airportCode, airportLocation,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber.isEmpty() ? "TCKT001" : ticketNumber;
        this.issueDate = (issueDate == null) ? new Date() : issueDate;
    }

    //  Getters
    public String getTicketNumber() { return ticketNumber; }
    public Date getIssueDate() { return issueDate; }

    public void calculateFare() {
        double taxes = getBaseFare() * 0.1;
        double discounts = 0; // Simplified
        double finalFare = getBaseFare() + taxes - discounts;

        System.out.println("===== TICKET DETAILS 25881 =====");
        System.out.println("Ticket Number: " + ticketNumber);
        System.out.println("Passenger: " + getPassengerName());
        System.out.println("Flight: " + getFlightNumber() + " from " + getDeparture() + " to " + getDestination());
        System.out.println("Class: " + getTravelClass());
        System.out.println("Seat: " + getSeatNumber());
        System.out.println("Amount Paid: " + getAmountPaid() + " 25881");
        System.out.println("Calculated Fare (with taxes): " + finalFare + " 25881");
        System.out.println("Issue Date: " + issueDate);
        System.out.println("==============================");
    }

    public static Ticket createFromInput(Scanner sc) {
        Payment p = Payment.createFromInput(sc);
        System.out.println("Enter Ticket Number:");
        String tn = sc.nextLine();
        Date date = new Date(); // simplified
        return new Ticket(p.getId(), p.getCreatedDate(), p.getUpdatedDate(),
                p.getAirportName(), p.getCode(), p.getLocation(),
                p.getAirlineName(), p.getAirlineCode(), p.getContactEmail(),
                p.getFlightNumber(), p.getDeparture(), p.getDestination(), p.getBaseFare(),
                p.getPilotName(), p.getLicenseNumber(), p.getExperienceYears(),
                p.getCrewName(), p.getRole(), p.getShift(),
                p.getPassengerName(), p.getAge(), p.getGender(),
                p.getBookingDate(), p.getSeatNumber(), p.getTravelClass(),
                p.getPaymentDate(), p.getPaymentMethod(), p.getAmountPaid(),
                tn, date);
    }
}
