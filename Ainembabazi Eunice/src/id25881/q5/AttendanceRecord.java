package id25881.q5;

import java.util.Scanner;

public class AttendanceRecord extends ClassSession {
    private int sessionID;
    private String status; // Present / Absent

    public AttendanceRecord(int id, java.util.Date createdDate, java.util.Date updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, int studentID, int age,
                            java.util.Date sessionDate, String topic,
                            int sessionID, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic);

        if (!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent")) {
            System.out.println("Error: Status must be Present/Absent 25881");
            this.status = "Absent";
        } else this.status = status;

        this.sessionID = sessionID;
    }

    public int getSessionID() { return sessionID; }
    public String getStatus() { return status; }

    public static AttendanceRecord createFromInput(Scanner sc) {
        ClassSession cs = ClassSession.createFromInput(sc);
        System.out.println("Enter Session ID:");
        int sid = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Status (Present/Absent):");
        String status = sc.nextLine();
        return new AttendanceRecord(cs.getId(), cs.getCreatedDate(), cs.getUpdatedDate(),
                cs.getInstitutionName(), cs.getCode(), cs.getAddress(),
                cs.getDepartmentName(), cs.getDepartmentHead(),
                cs.getCourseName(), cs.getCourseCode(), cs.getCredits(),
                cs.getInstructorName(), cs.getEmail(), cs.getPhone(),
                cs.getStudentName(), cs.getStudentID(), cs.getAge(),
                cs.getSessionDate(), cs.getTopic(), sid, status);
    }
}
