package id25881.q5;

import java.util.Scanner;

public final class AttendanceSummary extends LeaveRequest {
    private java.util.Date reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, java.util.Date createdDate, java.util.Date updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, int studentID, int age,
                             java.util.Date sessionDate, String topic,
                             int sessionID, String status,
                             java.util.Date requestDate, String reason, boolean approved,
                             java.util.Date reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic, sessionID, status, requestDate, reason, approved);
        this.reportDate = (reportDate == null) ? new java.util.Date() : reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    public java.util.Date getReportDate() { return reportDate; }
    public int getTotalPresent() { return totalPresent; }
    public int getTotalAbsent() { return totalAbsent; }

    public double generateSummary() {
        int total = totalPresent + totalAbsent;
        return (total == 0) ? 0 : ((double) totalPresent / total) * 100;
    }

    public void printSummary() {
        System.out.println("=== ATTENDANCE SUMMARY 25881 ===");
        System.out.println("Student: " + getStudentName() + " ID: " + getStudentID());
        System.out.println("Course: " + getCourseName() + " | Session Topic: " + getTopic());
        System.out.println("Total Present: " + totalPresent);
        System.out.println("Total Absent: " + totalAbsent);
        System.out.println("Attendance %: " + generateSummary());
        System.out.println("Report Date: " + reportDate);
    }

    public static AttendanceSummary createFromInput(Scanner sc) {
        LeaveRequest lr = LeaveRequest.createFromInput(sc);
        System.out.println("Enter Total Present:");
        int present = sc.nextInt();
        System.out.println("Enter Total Absent:");
        int absent = sc.nextInt();
        sc.nextLine();
        return new AttendanceSummary(lr.getId(), lr.getCreatedDate(), lr.getUpdatedDate(),
                lr.getInstitutionName(), lr.getCode(), lr.getAddress(),
                lr.getDepartmentName(), lr.getDepartmentHead(),
                lr.getCourseName(), lr.getCourseCode(), lr.getCredits(),
                lr.getInstructorName(), lr.getEmail(), lr.getPhone(),
                lr.getStudentName(), lr.getStudentID(), lr.getAge(),
                lr.getSessionDate(), lr.getTopic(),
                lr.getSessionID(), lr.getStatus(),
                lr.getRequestDate(), lr.getReason(), lr.isApproved(),
                new java.util.Date(), present, absent);
    }
}
