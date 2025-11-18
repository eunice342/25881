package id25881.q3;

import java.util.Scanner;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, java.util.Date createdDate, java.util.Date updatedDate,
                        String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        this.authorityName = authorityName.isEmpty() ? "Unknown" : authorityName;
        this.region = region.isEmpty() ? "Unknown" : region;
        this.email = (email.contains("@")) ? email : "email@domain.com";

        if (!email.contains("@")) System.out.println("Error: Invalid email 25881");
    }

    //  Getters
    public String getAuthorityName() { return authorityName; }
    public String getRegion() { return region; }
    public String getEmail() { return email; }

    public static TaxAuthority createFromInput(Scanner sc) {
        System.out.println("Enter Tax Authority ID:");
        int id = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Authority Name:");
        String name = sc.nextLine();
        System.out.println("Enter Region:");
        String region = sc.nextLine();
        System.out.println("Enter Email:");
        String email = sc.nextLine();
        return new TaxAuthority(id, new java.util.Date(), new java.util.Date(), name, region, email);
    }
}
