package id25881.q3;

import java.util.Scanner;

public class TaxPayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    private String address;

    public TaxPayer(int id, java.util.Date createdDate, java.util.Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code);
        this.tin = (tin.matches("\\d{9}")) ? tin : "000000000";
        this.taxpayerName = taxpayerName.isEmpty() ? "Unknown" : taxpayerName;
        this.address = address.isEmpty() ? "Unknown" : address;

        if (!tin.matches("\\d{9}")) System.out.println("Error: TIN must be 9 digits 25881");
    }

    //  Getters
    public String getTin() { return tin; }
    public String getTaxpayerName() { return taxpayerName; }
    public String getAddress() { return address; }

    public static TaxPayer createFromInput(Scanner sc) {
        TaxCategory tc = TaxCategory.createFromInput(sc);
        System.out.println("Enter TIN (9 digits):");
        String tin = sc.nextLine();
        System.out.println("Enter Taxpayer Name:");
        String name = sc.nextLine();
        System.out.println("Enter Address:");
        String addr = sc.nextLine();
        return new TaxPayer(tc.getId(), tc.getCreatedDate(), tc.getUpdatedDate(),
                tc.getAuthorityName(), tc.getRegion(), tc.getEmail(),
                tc.getCategoryName(), tc.getRate(), tc.getCode(),
                tin, name, addr);
    }
}
