package id25881.q5;

import java.util.Scanner;

public class Course extends Department {
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, java.util.Date createdDate, java.util.Date updatedDate,
                  String institutionName, String code, String address,
                  String departmentName, String departmentHead,
                  String courseName, String courseCode, int credits) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead);
        this.courseName = courseName;
        this.courseCode = courseCode;

        if (credits <= 0) {
            System.out.println("Error: Credits must be > 0 25881");
            this.credits = 1;
        } else this.credits = credits;
    }

    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
    public int getCredits() { return credits; }

    public static Course createFromInput(Scanner sc) {
        Department dept = Department.createFromInput(sc);
        System.out.println("Enter Course Name:");
        String name = sc.nextLine();
        System.out.println("Enter Course Code:");
        String code = sc.nextLine();
        System.out.println("Enter Credits:");
        int credits = sc.nextInt();
        sc.nextLine();
        return new Course(dept.getId(), dept.getCreatedDate(), dept.getUpdatedDate(),
                dept.getInstitutionName(), dept.getCode(), dept.getAddress(),
                dept.getDepartmentName(), dept.getDepartmentHead(),
                name, code, credits);
    }
}
