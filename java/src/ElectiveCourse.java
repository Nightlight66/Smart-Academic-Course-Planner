public class ElectiveCourse extends Course {
    private String specializationTopic;

    public ElectiveCourse(String courseCode, String title, int credits, int semester,
                          String day, int startHour, int endHour, String specializationTopic) {
        super(courseCode, title, credits, semester, day, startHour, endHour);
        this.specializationTopic = specializationTopic;
    }

    public String getSpecializationTopic() { return specializationTopic; }

    @Override
    public String getCourseCategory() {
        return "Pilihan";
    }

    @Override
    public int getRecommendationPriority() {
        return 2; 
    }
}