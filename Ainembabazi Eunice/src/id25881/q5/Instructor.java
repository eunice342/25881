package id25881.q5;

import java.util.Scanner;

public class Instructor extends Course {
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(int id, java.util.Date createdDate, java.util.Date updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits);
        this.instructorName = instructorName;

        if (!email.contains("@")) {
            System.out.println("Error: Invalid email 25881");
            this.email = "unknown@example.com";
        } else this.email = email;

        if (phone.length() != 10) {
            System.out.println("Error: Phone must be 10 digits 25881");
            this.phone = "0000000000";
        } else this.phone = phone;
    }

    public String getInstructorName() { return instructorName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public static Instructor createFromInput(Scanner sc) {
        Course c = Course.createFromInput(sc);
        System.out.println("Enter Instructor Name:");
        String name = sc.nextLine();
        System.out.println("Enter Instructor Email:");
        String email = sc.nextLine();
        System.out.println("Enter Phone (10 digits):");
        String phone = sc.nextLine();
        return new Instructor(c.getId(), c.getCreatedDate(), c.getUpdatedDate(),
                c.getInstitutionName(), c.getCode(), c.getAddress(),
                c.getDepartmentName(), c.getDepartmentHead(),
                c.getCourseName(), c.getCourseCode(), c.getCredits(),
                name, email, phone);
    }
}
