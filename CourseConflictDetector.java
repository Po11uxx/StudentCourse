import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import java.util.StringTokenizer;

public class CourseConflictDetector implements Observer {
    private RegistrationDB db;
    private boolean conflict;

    public CourseConflictDetector(RegistrationDB db) {
        this.db = db;
        EventBus.subscribeTo(EventBus.EV_COURSE_CONFLICT, this);
    }

    @Override
    public void update(Observable o, Object param) {
        StringTokenizer objTokenizer = new StringTokenizer((String) param);
        String sSID     = objTokenizer.nextToken();
        String sCID     = objTokenizer.nextToken();
        String sSection = objTokenizer.nextToken();

        Student student = db.getStudentRecord(sSID);
        Course course = db.getCourseRecord(sCID, sSection);

        conflict = false;

        ArrayList vCourse = student.getRegisteredCourses();
        for (int i = 0; i < vCourse.size(); i++) {
            if (((Course) vCourse.get(i)).conflicts(course)) {
                conflict = true;
                break;
            }
        }
    }

    public boolean hasConflict() {
        return conflict;
    }
}
