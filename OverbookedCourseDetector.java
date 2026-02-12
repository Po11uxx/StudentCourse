import java.util.Observable;
import java.util.Observer;
import java.util.HashMap;

public class OverbookedCourseDetector implements Observer {
    private HashMap<String, Integer> courseCount = new HashMap<>();

    public OverbookedCourseDetector() {
        EventBus.subscribeTo(EventBus.EV_REGISTER, this);
    }

    @Override
    public void update(Observable event, Object param) {
        String courseKey = (String) param;

        int count  = courseCount.getOrDefault(courseKey, 0) + 1;
        courseCount.put(courseKey, count);

        if (count > 3) {
            EventBus.announce(EventBus.EV_SHOW,
                    "Course " + courseKey + " is overbooked!");
        }
    }
}
