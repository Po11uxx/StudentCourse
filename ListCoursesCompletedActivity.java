import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class ListCoursesCompletedActivity extends AbstractActivity {
    public ListCoursesCompletedActivity(DBInterface db) throws RemoteException {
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

        ArrayList vCourseID = objStudent.getCompletedCourses();
        String sReturn = "";
        for (int i = 0; i < vCourseID.size(); i++) {
            String sCID = (String) vCourseID.get(i);
            String sName = db.getCourseName(sCID);
            sReturn += (i == 0 ? "" : "\n") + sCID + " " + (sName == null ? "Unknown" : sName);
        }
        return sReturn;
    }
}
