package id25881.q4;

import java.util.Scanner;

final class ProcurementReport extends Invoice {
    private java.util.Date reportDate;
    private String summary;

    public ProcurementReport(int id, java.util.Date createdDate, java.util.Date updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, java.util.Date orderDate, double totalAmount,
                             java.util.Date deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             java.util.Date reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy, inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        this.reportDate = (reportDate == null) ? new java.util.Date() : reportDate;
        this.summary = summary;
    }

    public java.util.Date getReportDate() { return reportDate; }
    public String getSummary() { return summary; }

    public double calculateTotal() {
        return getInvoiceAmount(); // For simplicity, single invoice
    }

    public void printReport() {
        System.out.println("=== PROCUREMENT REPORT 25881 ===");
        System.out.println("Organization: " + getOrgName());
        System.out.println("Department: " + getDeptName());
        System.out.println("Supplier: " + getSupplierName());
        System.out.println("Product: " + getProductName() + " Quantity: " + getQuantity());
        System.out.println("Invoice Amount: " + getInvoiceAmount());
        System.out.println("Report Summary: " + summary);
        System.out.println("Report Date: " + reportDate);
    }

    public static ProcurementReport createFromInput(Scanner sc) {
        Invoice inv = Invoice.createFromInput(sc);
        sc.nextLine();
        System.out.println("Enter Report Summary:");
        String sum = sc.nextLine();
        return new ProcurementReport(inv.getId(), inv.getCreatedDate(), inv.getUpdatedDate(),
                inv.getOrgName(), inv.getAddress(), inv.getContactEmail(),
                inv.getDeptName(), inv.getDeptCode(),
                inv.getSupplierName(), inv.getSupplierTIN(), inv.getContact(),
                inv.getProductName(), inv.getUnitPrice(), inv.getQuantity(),
                inv.getPoNumber(), inv.getOrderDate(), inv.getTotalAmount(),
                inv.getDeliveryDate(), inv.getDeliveredBy(),
                inv.getInspectorName(), inv.getStatus(), inv.getRemarks(),
                inv.getInvoiceNo(), inv.getInvoiceAmount(),
                new java.util.Date(), sum);
    }
}
