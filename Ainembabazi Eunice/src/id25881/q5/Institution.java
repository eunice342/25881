package id25881.q5;

import java.util.Scanner;

public class Institution extends Entity {
    private String institutionName;
    private String code;
    private String address;

    public Institution(int id, java.util.Date createdDate, java.util.Date updatedDate,
                       String institutionName, String code, String address) {
        super(id, createdDate, updatedDate);
        this.institutionName = institutionName;

        if (code.length() < 3) {
            System.out.println("Error: Code must be ≥ 3 chars 25881");
            this.code = "XXX";
        } else this.code = code;

        this.address = address;
    }

    public String getInstitutionName() { return institutionName; }
    public String getCode() { return code; }
    public String getAddress() { return address; }

    public static Institution createFromInput(Scanner sc) {
        System.out.println("Enter Institution ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Institution Name:");
        String name = sc.nextLine();
        System.out.println("Enter Code:");
        String code = sc.nextLine();
        System.out.println("Enter Address:");
        String addr = sc.nextLine();
        java.util.Date now = new java.util.Date();
        return new Institution(id, now, now, name, code, addr);
    }
}
