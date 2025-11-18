package id25881.q4;

import java.util.Date;
import java.util.Scanner;

public class Delivery extends PurchaseOrder {
    private Date deliveryDate;
    private String deliveredBy;

    public Delivery(int id, Date createdDate, Date updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact,
                    String productName, double unitPrice, int quantity,
                    String poNumber, Date orderDate, double totalAmount,
                    Date deliveryDate, String deliveredBy) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount);
        this.deliveryDate = (deliveryDate == null) ? new Date() : deliveryDate;
        this.deliveredBy = deliveredBy;
    }

    public Date getDeliveryDate() { return deliveryDate; }
    public String getDeliveredBy() { return deliveredBy; }

    public static Delivery createFromInput(Scanner sc) {
        PurchaseOrder po = PurchaseOrder.createFromInput(sc);
        System.out.println("Enter Delivered By:");
        String by = sc.nextLine();
        return new Delivery(po.getId(), po.getCreatedDate(), po.getUpdatedDate(),
                po.getOrgName(), po.getAddress(), po.getContactEmail(),
                po.getDeptName(), po.getDeptCode(),
                po.getSupplierName(), po.getSupplierTIN(), po.getContact(),
                po.getProductName(), po.getUnitPrice(), po.getQuantity(),
                po.getPoNumber(), po.getOrderDate(), po.getTotalAmount(),
                new Date(), by);
    }
}
