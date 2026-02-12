import java.rmi.RemoteException;
import java.util.ArrayList;

public class ListAllStudentsActivity extends AbstractActivity {
    public ListAllStudentsActivity(DBInterface db) throws RemoteException {
        super(db);
    }

    @Override
    public String execute(String param) throws RemoteException {
        ArrayList vStudent = db.getAllStudentRecords();
        String sReturn = "";
        for (int i = 0; i < vStudent.size(); i++) {
            sReturn += (i == 0 ? "" : "\n") + ((Student) vStudent.get(i)).toString();
        }
        return sReturn;
    }
}
