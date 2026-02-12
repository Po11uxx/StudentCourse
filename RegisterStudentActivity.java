import java.rmi.RemoteException;
import java.util.StringTokenizer;

public class RegisterStudentActivity extends AbstractActivity {
    public RegisterStudentActivity(DBInterface db) throws RemoteException {
        super(db);
    }

    @Override
    public String execute(String param) throws RemoteException {
        StringTokenizer objTokenizer = new StringTokenizer(param);
        String sSID = objTokenizer.nextToken();
        String sCID = objTokenizer.nextToken();
        String sSection = objTokenizer.nextToken();

        Student objStudent = db.getStudentRecord(sSID);
        Course objCourse = db.getCourseRecord(sCID, sSection);

        if (objStudent == null) {
            return "Invalid student ID";
        }
        if (objCourse == null) {
            return "Invalid course ID or course section";
        }

        if (db.checkCourseConflict(sSID, sCID, sSection)) {
            return "Registration conflicts";
        }

        db.makeARegistration(sSID, sCID, sSection);

        if (db.checkOverbooking(sCID, sSection)) {
            return "Successful!\nCourse " + sCID + " " + sSection + " is overbooked!";
        }

        return "Successful!";
    }
}
