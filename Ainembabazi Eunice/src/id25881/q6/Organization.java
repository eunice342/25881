package id25881.q6;

import java.util.Scanner;

public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, java.util.Date createdDate, java.util.Date updatedDate,
                        String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);

        this.orgName = (orgName.isEmpty()) ? "Unknown" : orgName;
        this.orgCode = (orgCode.length() >= 3) ? orgCode : "ORG";
        this.rssbNumber = (rssbNumber.matches("\\d{8}")) ? rssbNumber : "00000000";
        this.contactEmail = (contactEmail.contains("@")) ? contactEmail : "email@domain.com";

        if (!rssbNumber.matches("\\d{8}")) System.out.println("Error: RSSB Number must be 8 digits 25881");
        if (!contactEmail.contains("@")) System.out.println("Error: Invalid email 25881");
    }

    public String getOrgName() { return orgName; }
    public String getOrgCode() { return orgCode; }
    public String getRssbNumber() { return rssbNumber; }
    public String getContactEmail() { return contactEmail; }

    public static Organization createFromInput(Scanner sc) {
        System.out.println("Enter Organization ID:");
        int id = sc.nextInt(); sc.nextLine();
        System.out.println("Enter Organization Name:");
        String name = sc.nextLine();
        System.out.println("Enter Organization Code:");
        String code = sc.nextLine();
        System.out.println("Enter RSSB Number (8 digits):");
        String rssb = sc.nextLine();
        System.out.println("Enter Contact Email:");
        String email = sc.nextLine();
        return new Organization(id, new java.util.Date(), new java.util.Date(), name, code, rssb, email);
    }
}
