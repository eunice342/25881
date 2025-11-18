package id25881.q5;

import java.util.Scanner;

public class Department extends Institution {
    private String departmentName;
    private String departmentHead;

    public Department(int id, java.util.Date createdDate, java.util.Date updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead) {
        super(id, createdDate, updatedDate, institutionName, code, address);
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentHead() { return departmentHead; }

    public static Department createFromInput(Scanner sc) {
        Institution inst = Institution.createFromInput(sc);
        System.out.println("Enter Department Name:");
        String name = sc.nextLine();
        System.out.println("Enter Department Head:");
        String head = sc.nextLine();
        return new Department(inst.getId(), inst.getCreatedDate(), inst.getUpdatedDate(),
                inst.getInstitutionName(), inst.getCode(), inst.getAddress(),
                name, head);
    }
}
