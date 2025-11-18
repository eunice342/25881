package id25881.q4;

import java.util.Date;
import java.util.Scanner;

public class PurchaseOrder extends Product {
    private String poNumber;
    private Date orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, Date createdDate, Date updatedDate,
                         String orgName, String address, String contactEmail,
                         String deptName, String deptCode,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, Date orderDate, double totalAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity);
        this.poNumber = poNumber;
        this.orderDate = (orderDate == null) ? new Date() : orderDate;

        if (totalAmount <= 0) {
            System.out.println("Error: Total Amount must be > 0 25881");
            this.totalAmount = unitPrice * quantity;
        } else this.totalAmount = totalAmount;
    }

    public String getPoNumber() { return poNumber; }
    public Date getOrderDate() { return orderDate; }
    public double getTotalAmount() { return totalAmount; }

    public static PurchaseOrder createFromInput(Scanner sc) {
        Product p = Product.createFromInput(sc);
        sc.nextLine();
        System.out.println("Enter Purchase Order Number:");
        String po = sc.nextLine();
        System.out.println("Enter Total Amount:");
        double total = sc.nextDouble();
        sc.nextLine();
        return new PurchaseOrder(p.getId(), p.getCreatedDate(), p.getUpdatedDate(),
                p.getOrgName(), p.getAddress(), p.getContactEmail(),
                p.getDeptName(), p.getDeptCode(),
                p.getSupplierName(), p.getSupplierTIN(), p.getContact(),
                p.getProductName(), p.getUnitPrice(), p.getQuantity(),
                po, new Date(), total);
    }
}
