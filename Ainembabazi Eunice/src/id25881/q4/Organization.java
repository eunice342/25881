package id25881.q4;

import java.util.Scanner;

public class Organization extends Entity {
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, java.util.Date createdDate, java.util.Date updatedDate,
                        String orgName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        this.orgName = orgName;
        this.address = address;

        if (!contactEmail.contains("@")) {
            System.out.println("Error: Invalid email 25881");
            this.contactEmail = "unknown@example.com";
        } else this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }
    public String getAddress() { return address; }
    public String getContactEmail() { return contactEmail; }

    public static Organization createFromInput(Scanner sc) {
        System.out.println("Enter Organization ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Organization Name:");
        String name = sc.nextLine();
        System.out.println("Enter Address:");
        String addr = sc.nextLine();
        System.out.println("Enter Contact Email:");
        String email = sc.nextLine();
        java.util.Date now = new java.util.Date();
        return new Organization(id, now, now, name, addr, email);
    }
}
