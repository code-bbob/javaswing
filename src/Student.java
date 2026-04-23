import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Enhanced Student Model Class
 * Represents a comprehensive student record with extended fields
 */
public class Student {
    private int studentId;
    private String name;
    private String email;
    private String phone;
    private LocalDate dateOfBirth;
    private String major;
    private String enrollmentStatus; // Active, Inactive, Graduated, On Leave
    private double gpa;
    private LocalDate enrollmentDate;
    private LocalDate graduationDate;
    private String address;
    private String notes;
    private int attendancePercentage;

    /**
     * Constructor for Student - Full details
     */
    public Student(int studentId, String name, String email, String phone, LocalDate dateOfBirth, 
                   String major, String enrollmentStatus, double gpa, LocalDate enrollmentDate,
                   LocalDate graduationDate, String address, int attendancePercentage) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.major = major;
        this.enrollmentStatus = enrollmentStatus;
        this.gpa = gpa;
        this.enrollmentDate = enrollmentDate;
        this.graduationDate = graduationDate;
        this.address = address;
        this.notes = "";
        this.attendancePercentage = attendancePercentage;
    }

    // Getters and Setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public String getEnrollmentStatus() { return enrollmentStatus; }
    public void setEnrollmentStatus(String enrollmentStatus) { this.enrollmentStatus = enrollmentStatus; }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }

    public LocalDate getGraduationDate() { return graduationDate; }
    public void setGraduationDate(LocalDate graduationDate) { this.graduationDate = graduationDate; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public int getAttendancePercentage() { return attendancePercentage; }
    public void setAttendancePercentage(int attendancePercentage) { this.attendancePercentage = attendancePercentage; }

    public int getAge() {
        if (dateOfBirth == null) return 0;
        return LocalDate.now().getYear() - dateOfBirth.getYear();
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", major='" + major + '\'' +
                ", gpa=" + gpa +
                ", status='" + enrollmentStatus + '\'' +
                '}';
    }
}
