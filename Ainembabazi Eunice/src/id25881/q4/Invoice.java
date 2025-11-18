package id25881.q4;

import java.util.Scanner;

public class Invoice extends Inspection {
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity,
                   String poNumber, java.util.Date orderDate, double totalAmount,
                   java.util.Date deliveryDate, String deliveredBy,
                   String inspectorName, String status, String remarks,
                   String invoiceNo, double invoiceAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy, inspectorName, status, remarks);
        this.invoiceNo = invoiceNo;

        if (invoiceAmount <= 0) {
            System.out.println("Error: Invoice amount must be > 0 25881");
            this.invoiceAmount = totalAmount;
        } else this.invoiceAmount = invoiceAmount;
    }

    public String getInvoiceNo() { return invoiceNo; }
    public double getInvoiceAmount() { return invoiceAmount; }

    public static Invoice createFromInput(Scanner sc) {
        Inspection ins = Inspection.createFromInput(sc);
        System.out.println("Enter Invoice Number:");
        String no = sc.nextLine();
        System.out.println("Enter Invoice Amount:");
        double amt = sc.nextDouble();
        sc.nextLine();
        return new Invoice(ins.getId(), ins.getCreatedDate(), ins.getUpdatedDate(),
                ins.getOrgName(), ins.getAddress(), ins.getContactEmail(),
                ins.getDeptName(), ins.getDeptCode(),
                ins.getSupplierName(), ins.getSupplierTIN(), ins.getContact(),
                ins.getProductName(), ins.getUnitPrice(), ins.getQuantity(),
                ins.getPoNumber(), ins.getOrderDate(), ins.getTotalAmount(),
                ins.getDeliveryDate(), ins.getDeliveredBy(),
                ins.getInspectorName(), ins.getStatus(), ins.getRemarks(),
                no, amt);
    }
}
