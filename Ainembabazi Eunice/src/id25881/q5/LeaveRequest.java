package id25881.q5;

import java.util.Date;
import java.util.Scanner;

public class LeaveRequest extends AttendanceRecord {
    private Date requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(int id, java.util.Date createdDate, java.util.Date updatedDate,
                        String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, int studentID, int age,
                        java.util.Date sessionDate, String topic,
                        int sessionID, String status,
                        Date requestDate, String reason, boolean approved) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic, sessionID, status);
        this.requestDate = (requestDate == null) ? new Date() : requestDate;
        this.reason = reason;
        this.approved = approved;
    }

    public Date getRequestDate() { return requestDate; }
    public String getReason() { return reason; }
    public boolean isApproved() { return approved; }

    public static LeaveRequest createFromInput(Scanner sc) {
        AttendanceRecord ar = AttendanceRecord.createFromInput(sc);
        System.out.println("Enter Leave Reason:");
        String reason = sc.nextLine();
        System.out.println("Approved? (true/false):");
        boolean approved = sc.nextBoolean();
        sc.nextLine();
        return new LeaveRequest(ar.getId(), ar.getCreatedDate(), ar.getUpdatedDate(),
                ar.getInstitutionName(), ar.getCode(), ar.getAddress(),
                ar.getDepartmentName(), ar.getDepartmentHead(),
                ar.getCourseName(), ar.getCourseCode(), ar.getCredits(),
                ar.getInstructorName(), ar.getEmail(), ar.getPhone(),
                ar.getStudentName(), ar.getStudentID(), ar.getAge(),
                ar.getSessionDate(), ar.getTopic(), ar.getSessionID(), ar.getStatus(),
                new Date(), reason, approved);
    }
}
