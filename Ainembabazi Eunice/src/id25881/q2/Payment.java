package id25881.q2;

import java.util.Date;
import java.util.Scanner;

public class Payment extends Booking {
    private Date paymentDate;
    private String paymentMethod;
    private double amountPaid;

    public Payment(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String airportName, String airportCode, String airportLocation,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender,
                   Date bookingDate, String seatNumber, String travelClass,
                   Date paymentDate, String paymentMethod, double amountPaid) {
        super(id, createdDate, updatedDate, airportName, airportCode, airportLocation,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender,
                bookingDate, seatNumber, travelClass);
        this.paymentDate = (paymentDate == null) ? new Date() : paymentDate;
        this.paymentMethod = paymentMethod.isEmpty() ? "Cash" : paymentMethod;
        this.amountPaid = (amountPaid > 0) ? amountPaid : baseFare;

        if (amountPaid <= 0) System.out.println("Error: Amount must be > 0 25881");
    }

    //  Getters
    public Date getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getAmountPaid() { return amountPaid; }

    public static Payment createFromInput(Scanner sc) {
        Booking b = Booking.createFromInput(sc);
        System.out.println("Enter Payment Date (yyyy-mm-dd):");
        Date date = new Date(); // simplified
        System.out.println("Enter Payment Method:");
        String method = sc.nextLine();
        System.out.println("Enter Amount Paid:");
        double amount = sc.nextDouble(); sc.nextLine();
        return new Payment(b.getId(), b.getCreatedDate(), b.getUpdatedDate(),
                b.getAirportName(), b.getCode(), b.getLocation(),
                b.getAirlineName(), b.getAirlineCode(), b.getContactEmail(),
                b.getFlightNumber(), b.getDeparture(), b.getDestination(), b.getBaseFare(),
                b.getPilotName(), b.getLicenseNumber(), b.getExperienceYears(),
                b.getCrewName(), b.getRole(), b.getShift(),
                b.getPassengerName(), b.getAge(), b.getGender(),
                b.getBookingDate(), b.getSeatNumber(), b.getTravelClass(),
                date, method, amount);
    }
}
