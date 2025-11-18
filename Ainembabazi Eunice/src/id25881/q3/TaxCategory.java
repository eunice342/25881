package id25881.q3;

import java.util.Scanner;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, java.util.Date createdDate, java.util.Date updatedDate,
                       String authorityName, String region, String email,
                       String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate, authorityName, region, email);
        this.categoryName = categoryName.isEmpty() ? "General" : categoryName;
        this.rate = (rate > 0) ? rate : 0.1;
        this.code = (code.length() >= 3) ? code : "CAT";

        if (rate <= 0) System.out.println("Error: Tax rate must be > 0 25881");
        if (code.length() < 3) System.out.println("Error: Code must be ≥ 3 chars 25881");
    }

    //  Getters
    public String getCategoryName() { return categoryName; }
    public double getRate() { return rate; }
    public String getCode() { return code; }

    public static TaxCategory createFromInput(Scanner sc) {
        TaxAuthority ta = TaxAuthority.createFromInput(sc);
        System.out.println("Enter Tax Category Name:");
        String name = sc.nextLine();
        System.out.println("Enter Rate:");
        double rate = sc.nextDouble(); sc.nextLine();
        System.out.println("Enter Code:");
        String code = sc.nextLine();
        return new TaxCategory(ta.getId(), ta.getCreatedDate(), ta.getUpdatedDate(),
                ta.getAuthorityName(), ta.getRegion(), ta.getEmail(),
                name, rate, code);
    }
}
