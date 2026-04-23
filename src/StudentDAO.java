import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Student Data Access Object
 * Handles all CRUD operations and queries
 */
public class StudentDAO {
    private ArrayList<Student> students;

    public StudentDAO() {
        students = new ArrayList<>();
        initializeSampleData();
    }

    private void initializeSampleData() {
        students.add(new Student(1001, "Alice Johnson", "alice@university.edu", "555-0101",
                LocalDate.of(2004, 5, 15), "Computer Science", "Active", 3.85,
                LocalDate.of(2022, 8, 20), LocalDate.of(2026, 5, 30),
                "123 Oak Street, Boston MA", 92));

        students.add(new Student(1002, "Bob Smith", "bob@university.edu", "555-0102",
                LocalDate.of(2003, 8, 22), "Engineering", "Active", 3.72,
                LocalDate.of(2021, 9, 1), LocalDate.of(2025, 5, 30),
                "456 Elm Avenue, Cambridge MA", 88));

        students.add(new Student(1003, "Carol Davis", "carol@university.edu", "555-0103",
                LocalDate.of(2004, 12, 10), "Business Administration", "Active", 3.91,
                LocalDate.of(2022, 8, 20), LocalDate.of(2026, 5, 30),
                "789 Pine Road, Boston MA", 95));

        students.add(new Student(1004, "David Wilson", "david@university.edu", "555-0104",
                LocalDate.of(2005, 3, 5), "Mathematics", "On Leave", 3.65,
                LocalDate.of(2023, 8, 15), LocalDate.of(2027, 5, 30),
                "321 Maple Drive, Cambridge MA", 85));

        students.add(new Student(1005, "Emma Brown", "emma@university.edu", "555-0105",
                LocalDate.of(2002, 7, 18), "Physics", "Graduated", 3.88,
                LocalDate.of(2020, 9, 1), LocalDate.of(2024, 5, 30),
                "654 Birch Lane, Boston MA", 91));
    }

    // CRUD Operations
    public void addStudent(Student student) {
        students.add(student);
    }

    public Student getStudentById(int id) {
        return students.stream()
                .filter(s -> s.getStudentId() == id)
                .findFirst()
                .orElse(null);
    }

    public void updateStudent(Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == student.getStudentId()) {
                students.set(i, student);
                return;
            }
        }
    }

    public void deleteStudent(int id) {
        students.removeIf(s -> s.getStudentId() == id);
    }

    public ArrayList<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    // Search Operations
    public ArrayList<Student> searchByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Student> searchById(int id) {
        return students.stream()
                .filter(s -> s.getStudentId() == id)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Student> searchByMajor(String major) {
        return students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Student> searchByStatus(String status) {
        return students.stream()
                .filter(s -> s.getEnrollmentStatus().equalsIgnoreCase(status))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Student> getByGPARange(double minGPA, double maxGPA) {
        return students.stream()
                .filter(s -> s.getGpa() >= minGPA && s.getGpa() <= maxGPA)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Student> getByAttendanceRange(int minAttendance) {
        return students.stream()
                .filter(s -> s.getAttendancePercentage() >= minAttendance)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Sorting Operations
    public ArrayList<Student> sortByName() {
        ArrayList<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparing(Student::getName));
        return sorted;
    }

    public ArrayList<Student> sortById() {
        ArrayList<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparingInt(Student::getStudentId));
        return sorted;
    }

    public ArrayList<Student> sortByGPA() {
        ArrayList<Student> sorted = new ArrayList<>(students);
        sorted.sort((s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa()));
        return sorted;
    }

    public ArrayList<Student> sortByAttendance() {
        ArrayList<Student> sorted = new ArrayList<>(students);
        sorted.sort((s1, s2) -> Integer.compare(s2.getAttendancePercentage(), s1.getAttendancePercentage()));
        return sorted;
    }

    // Analytics
    public double getAverageGPA() {
        if (students.isEmpty()) return 0;
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0);
    }

    public double getAverageAttendance() {
        if (students.isEmpty()) return 0;
        return students.stream()
                .mapToDouble(Student::getAttendancePercentage)
                .average()
                .orElse(0);
    }

    public int getActiveStudentCount() {
        return (int) students.stream()
                .filter(s -> s.getEnrollmentStatus().equals("Active"))
                .count();
    }

    public int getGraduatedStudentCount() {
        return (int) students.stream()
                .filter(s -> s.getEnrollmentStatus().equals("Graduated"))
                .count();
    }

    public Map<String, Integer> getMajorDistribution() {
        return students.stream()
                .collect(Collectors.groupingBy(Student::getMajor, Collectors.summingInt(e -> 1)));
    }

    public Map<String, Integer> getStatusDistribution() {
        return students.stream()
                .collect(Collectors.groupingBy(Student::getEnrollmentStatus, Collectors.summingInt(e -> 1)));
    }

    // Utility
    public void resetToSampleData() {
        students.clear();
        initializeSampleData();
    }

    public void clearAllStudents() {
        students.clear();
    }

    public int getTotalStudents() {
        return students.size();
    }
}
