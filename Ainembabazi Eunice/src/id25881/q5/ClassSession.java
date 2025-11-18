package id25881.q5;

import java.util.Date;
import java.util.Scanner;

public class ClassSession extends Student {
    private Date sessionDate;
    private String topic;

    public ClassSession(int id, java.util.Date createdDate, java.util.Date updatedDate,
                        String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, int studentID, int age,
                        Date sessionDate, String topic) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age);
        this.sessionDate = (sessionDate == null) ? new Date() : sessionDate;
        this.topic = topic;
    }

    public Date getSessionDate() { return sessionDate; }
    public String getTopic() { return topic; }

    public static ClassSession createFromInput(Scanner sc) {
        Student s = Student.createFromInput(sc);
        System.out.println("Enter Session Topic:");
        String topic = sc.nextLine();
        return new ClassSession(s.getId(), s.getCreatedDate(), s.getUpdatedDate(),
                s.getInstitutionName(), s.getCode(), s.getAddress(),
                s.getDepartmentName(), s.getDepartmentHead(),
                s.getCourseName(), s.getCourseCode(), s.getCredits(),
                s.getInstructorName(), s.getEmail(), s.getPhone(),
                s.getStudentName(), s.getStudentID(), s.getAge(),
                new Date(), topic);
    }
}
