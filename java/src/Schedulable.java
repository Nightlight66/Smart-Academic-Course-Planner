
public interface Schedulable {
    String getDay();
    int getStartHour();
    int getEndHour();
    boolean isConflictWith(Schedulable other);
}