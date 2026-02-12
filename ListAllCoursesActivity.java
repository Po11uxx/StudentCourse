import java.rmi.RemoteException;
import java.util.ArrayList;

public class ListAllCoursesActivity extends AbstractActivity {
    public ListAllCoursesActivity(DBInterface db) throws RemoteException {
        super(db);
    }

    @Override
    public String execute(String param) throws RemoteException {
        ArrayList vCourse = db.getAllCourseRecords();
        String sReturn = "";
        for (int i = 0; i < vCourse.size(); i++) {
            sReturn += (i == 0 ? "" : "\n") + ((Course) vCourse.get(i)).toString();
        }
        return sReturn;
    }
}
