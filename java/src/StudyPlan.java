import java.util.ArrayList;
import java.util.List;


public class StudyPlan {
    private Student student;
    private List<Course> selectedCourses;
    public static final int MAX_CREDITS = 24;

    public StudyPlan(Student student) {
        this.student = student;
        this.selectedCourses = new ArrayList<>();
    }

    public Student getStudent() { return student; }

    public List<Course> getSelectedCourses() {
        return new ArrayList<>(selectedCourses);
    }

    public int getTotalCredits() {
        return selectedCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();
    }

    public void addCourse(Course c) throws CreditLimitExceededException, ScheduleConflictException {
        if (student.hasPassed(c.getCourseCode())) {
            throw new IllegalArgumentException("Mata kuliah " + c.getCourseCode() + " sudah pernah dilulusi.");
        }

        if (c.getSemester() != student.getCurrentSemester()) {
            throw new IllegalArgumentException(
                String.format("Mata Kuliah ini hanya dapat diambil pada semester %d, sedangkan mahasiswa berada pada semester %d.",
                        c.getSemester(), student.getCurrentSemester()));
        }

        List<String> missingPrereqs = new ArrayList<>();
        for (String prereq : c.getPrerequisites()) {
            if (!student.hasPassed(prereq)) {
                missingPrereqs.add(prereq);
            }
        }
        if (!missingPrereqs.isEmpty()) {
            throw new IllegalArgumentException(
                    "Belum memenuhi prasyarat " + c.getCourseCode() + " (wajib lulus: " + String.join(", ", missingPrereqs) + ").");
        }

        for (Course existing : selectedCourses) {
            if (existing.getCourseCode().equalsIgnoreCase(c.getCourseCode())) {
                throw new IllegalArgumentException("Mata kuliah " + c.getCourseCode() + " sudah ada di draf KRS.");
            }
        }

        if (getTotalCredits() + c.getCredits() > MAX_CREDITS) {
            throw new CreditLimitExceededException(
                    String.format("Total SKS akan menjadi %d (melebihi batas maksimal %d SKS).",
                            getTotalCredits() + c.getCredits(), MAX_CREDITS));
        }

        for (Course existing : selectedCourses) {
            if (existing.isConflictWith(c)) {
                throw new ScheduleConflictException(
                        String.format("Jadwal bentrok dengan %s (%s, %02d:00-%02d:00).",
                                existing.getCourseCode(), existing.getDay(),
                                existing.getStartHour(), existing.getEndHour()));
            }
        }

        selectedCourses.add(c);
    }

    public boolean removeCourse(String courseCode) {
        return selectedCourses.removeIf(c -> c.getCourseCode().equalsIgnoreCase(courseCode));
    }
}