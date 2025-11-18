package id25881.q5;

import java.util.Scanner;

public class Student extends Instructor {
    private String studentName;
    private int studentID;
    private int age;

    public Student(int id, java.util.Date createdDate, java.util.Date updatedDate,
                   String institutionName, String code, String address,
                   String departmentName, String departmentHead,
                   String courseName, String courseCode, int credits,
                   String instructorName, String email, String phone,
                   String studentName, int studentID, int age) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone);
        this.studentName = studentName;

        if (studentID < 0) {
            System.out.println("Error: Student ID must be ≥ 0 25881");
            this.studentID = 0;
        } else this.studentID = studentID;

        if (age <= 0) {
            System.out.println("Error: Age must be > 0 25881");
            this.age = 1;
        } else this.age = age;
    }

    public String getStudentName() { return studentName; }
    public int getStudentID() { return studentID; }
    public int getAge() { return age; }

    public static Student createFromInput(Scanner sc) {
        Instructor instr = Instructor.createFromInput(sc);
        System.out.println("Enter Student Name:");
        String name = sc.nextLine();
        System.out.println("Enter Student ID:");
        int id = sc.nextInt();
        System.out.println("Enter Age:");
        int age = sc.nextInt();
        sc.nextLine();
        return new Student(instr.getId(), instr.getCreatedDate(), instr.getUpdatedDate(),
                instr.getInstitutionName(), instr.getCode(), instr.getAddress(),
                instr.getDepartmentName(), instr.getDepartmentHead(),
                instr.getCourseName(), instr.getCourseCode(), instr.getCredits(),
                instr.getInstructorName(), instr.getEmail(), instr.getPhone(),
                name, id, age);
    }
}
