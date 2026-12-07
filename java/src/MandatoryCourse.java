public class MandatoryCourse extends Course {
    private int curriculumYear;

    public MandatoryCourse(String courseCode, String title, int credits, int semester,
                           String day, int startHour, int endHour, int curriculumYear) {
        super(courseCode, title, credits, semester, day, startHour, endHour);
        this.curriculumYear = curriculumYear;
    }

    public int getCurriculumYear() { return curriculumYear; }

    @Override
    public String getCourseCategory() {
        return "Wajib";
    }

    @Override
    public int getRecommendationPriority() {
        return 1;
    }
}