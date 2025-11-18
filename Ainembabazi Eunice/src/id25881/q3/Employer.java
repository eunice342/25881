package id25881.q3;

import java.util.Scanner;

public class Employer extends TaxPayer {
    private String employerName;
    private String employerTIN;
    private String contact;

    public Employer(int id, java.util.Date createdDate, java.util.Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address);
        this.employerName = employerName.isEmpty() ? "Unknown" : employerName;
        this.employerTIN = (employerTIN.matches("\\d{9}")) ? employerTIN : "000000000";
        this.contact = (contact.matches("\\d{10}")) ? contact : "0000000000";

        if (!employerTIN.matches("\\d{9}")) System.out.println("Error: Employer TIN must be 9 digits 25881");
        if (!contact.matches("\\d{10}")) System.out.println("Error: Contact must be 10 digits 25881");
    }

    //  Getters
    public String getEmployerName() { return employerName; }
    public String getEmployerTIN() { return employerTIN; }
    public String getContact() { return contact; }

    public static Employer createFromInput(Scanner sc) {
        TaxPayer tp = TaxPayer.createFromInput(sc);
        System.out.println("Enter Employer Name:");
        String name = sc.nextLine();
        System.out.println("Enter Employer TIN (9 digits):");
        String tin = sc.nextLine();
        System.out.println("Enter Contact Number (10 digits):");
        String contact = sc.nextLine();
        return new Employer(tp.getId(), tp.getCreatedDate(), tp.getUpdatedDate(),
                tp.getAuthorityName(), tp.getRegion(), tp.getEmail(),
                tp.getCategoryName(), tp.getRate(), tp.getCode(),
                tp.getTin(), tp.getTaxpayerName(), tp.getAddress(),
                name, tin, contact);
    }
}
