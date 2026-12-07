import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PlannerManager {
    private Map<String, Course> catalog;
    private StudyPlan currentPlan;

    public PlannerManager(Student student) {
        this.catalog = new LinkedHashMap<>();
        this.currentPlan = new StudyPlan(student);
    }

    public void registerCourse(Course course) {
        catalog.put(course.getCourseCode().toUpperCase(), course);
    }

    public StudyPlan getCurrentPlan() {
        return currentPlan;
    }

    public List<Course> getAllCourses() {
        return catalog.values().stream()
                .sorted(Comparator.comparingInt(Course::getSemester)
                        .thenComparingInt(Course::getRecommendationPriority))
                .collect(Collectors.toList());
    }

    public List<Course> filterBySemester(int semester) {
        return catalog.values().stream()
                .filter(c -> c.getSemester() == semester)
                .sorted(Comparator.comparingInt(Course::getRecommendationPriority))
                .collect(Collectors.toList());
    }

    public void enrollCourse(String courseCode)
            throws CreditLimitExceededException, ScheduleConflictException {
        Course course = catalog.get(courseCode.toUpperCase());
        if (course == null) {
            throw new IllegalArgumentException("Kode mata kuliah '" + courseCode + "' tidak ditemukan di katalog.");
        }
        currentPlan.addCourse(course);
    }

    public boolean dropCourse(String courseCode) {
        return currentPlan.removeCourse(courseCode);
    }
}