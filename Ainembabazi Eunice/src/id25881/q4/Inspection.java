package id25881.q4;

import java.util.Scanner;

public class Inspection extends Delivery {
    private String inspectorName;
    private String status; // Passed / Failed
    private String remarks;

    public Inspection(int id, java.util.Date createdDate, java.util.Date updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, java.util.Date orderDate, double totalAmount,
                      java.util.Date deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy);
        this.inspectorName = inspectorName;

        if (!status.equalsIgnoreCase("Passed") && !status.equalsIgnoreCase("Failed")) {
            System.out.println("Error: Status must be Passed/Failed 25881");
            this.status = "Failed";
        } else this.status = status;

        this.remarks = remarks;
    }

    public String getInspectorName() { return inspectorName; }
    public String getStatus() { return status; }
    public String getRemarks() { return remarks; }

    public static Inspection createFromInput(Scanner sc) {
        Delivery del = Delivery.createFromInput(sc);
        System.out.println("Enter Inspector Name:");
        String name = sc.nextLine();
        System.out.println("Enter Status (Passed/Failed):");
        String status = sc.nextLine();
        System.out.println("Enter Remarks:");
        String remarks = sc.nextLine();
        return new Inspection(del.getId(), del.getCreatedDate(), del.getUpdatedDate(),
                del.getOrgName(), del.getAddress(), del.getContactEmail(),
                del.getDeptName(), del.getDeptCode(),
                del.getSupplierName(), del.getSupplierTIN(), del.getContact(),
                del.getProductName(), del.getUnitPrice(), del.getQuantity(),
                del.getPoNumber(), del.getOrderDate(), del.getTotalAmount(),
                del.getDeliveryDate(), del.getDeliveredBy(),
                name, status, remarks);
    }
}
