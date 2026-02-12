import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class ListStudentsRegisteredActivity extends AbstractActivity {
    public ListStudentsRegisteredActivity(DBInterface db) throws RemoteException {
        super(db);
    }

    @Override
    public String execute(String param) throws RemoteException {
        StringTokenizer objTokenizer = new StringTokenizer(param);
        String sCID = objTokenizer.nextToken();
        String sSection = objTokenizer.nextToken();

        Course objCourse = db.getCourseRecord(sCID, sSection);
        if (objCourse == null) {
            return "Invalid course ID or course section";
        }

        ArrayList vStudent = objCourse.getRegisteredStudents();
        String sReturn = "";
        for (int i = 0; i < vStudent.size(); i++) {
            sReturn += (i == 0 ? "" : "\n") + ((Student) vStudent.get(i)).toString();
        }
        return sReturn;
    }
}
