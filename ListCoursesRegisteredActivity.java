import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class ListCoursesRegisteredActivity extends AbstractActivity {
    public ListCoursesRegisteredActivity(DBInterface db) throws RemoteException {
        super(db);
    }

    @Override
    public String execute(String param) throws RemoteException {
        StringTokenizer objTokenizer = new StringTokenizer(param);
        String sSID = objTokenizer.nextToken();

        Student objStudent = db.getStudentRecord(sSID);
        if (objStudent == null) {
            return "Invalid student ID";
        }

        ArrayList vCourse = objStudent.getRegisteredCourses();
        String sReturn = "";
        for (int i = 0; i < vCourse.size(); i++) {
            sReturn += (i == 0 ? "" : "\n") + ((Course) vCourse.get(i)).toString();
        }
        return sReturn;
    }
}
