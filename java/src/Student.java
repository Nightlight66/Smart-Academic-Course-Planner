import java.util.HashSet;
import java.util.Set;

public class Student {
    private String studentId;
    private String name;
    private int currentSemester;
    private String studyProgram;
    private Set<String> passedCourses;

    public Student(String studentId, String name, int currentSemester, String studyProgram) {
        this.studentId = studentId;
        this.name = name;
        this.currentSemester = currentSemester;
        this.studyProgram = studyProgram;
        this.passedCourses = new HashSet<>();
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public int getCurrentSemester() { return currentSemester; }
    public String getStudyProgram() { return studyProgram; }

    public void addPassedCourse(String courseCode) {
        passedCourses.add(courseCode.toUpperCase());
    }

    public boolean hasPassed(String courseCode) {
        return passedCourses.contains(courseCode.toUpperCase());
    }

    public Set<String> getPassedCourses() {
        return new HashSet<>(passedCourses);
    }
}