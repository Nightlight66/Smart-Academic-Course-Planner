
import java.util.ArrayList;
import java.util.List;

public abstract class Course implements Schedulable {
    private String courseCode;
    private String title;
    private int credits;
    private int semester;
    private String day;
    private int startHour;
    private int endHour;
    private List<String> prerequisites;

    public Course(String courseCode, String title, int credits, int semester,
                  String day, int startHour, int endHour) {
        this.courseCode = courseCode;
        this.title = title;
        this.credits = credits;
        this.semester = semester;
        this.day = day;
        this.startHour = startHour;
        this.endHour = endHour;
        this.prerequisites = new ArrayList<>();
    }

    public String getCourseCode() { return courseCode; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public int getSemester() { return semester; }

    public void addPrerequisite(String courseCode) {
        prerequisites.add(courseCode.toUpperCase());
    }

    public List<String> getPrerequisites() {
        return new ArrayList<>(prerequisites);
    }

    @Override
    public String getDay() { return day; }

    @Override
    public int getStartHour() { return startHour; }

    @Override
    public int getEndHour() { return endHour; }

    @Override
    public boolean isConflictWith(Schedulable other) {
        if (other == null) return false;
        return this.day.equalsIgnoreCase(other.getDay())
                && this.startHour < other.getEndHour()
                && other.getStartHour() < this.endHour;
    }

    public abstract String getCourseCategory();
    public abstract int getRecommendationPriority();

    @Override
    public String toString() {
        return String.format("[%s] %-28s | %d SKS | Sem %d | %-7s | %s %02d:00-%02d:00",
                courseCode, title, credits, semester, getCourseCategory(), day, startHour, endHour);
    }
}