import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

public class Database {
    public static final int DEFAULT_DB_PORT = 1099;
    public static final String DEFAULT_DB_BINDING = "DatabaseService";

    public static void main(String[] args) {
        int port = DEFAULT_DB_PORT;
        String studentFile = "./Students.txt";
        String courseFile = "./Courses.txt";

        try {
            if (args.length >= 1) {
                port = Integer.parseInt(args[0]);
            }
            if (args.length >= 3) {
                studentFile = args[1];
                courseFile = args[2];
            }

            RegistrationDB db = new RegistrationDB(studentFile, courseFile);
            DBInterface dbStub = (DBInterface) UnicastRemoteObject.exportObject(db, 0);

            Registry registry = LocateRegistry.createRegistry(port);
            registry.rebind(DEFAULT_DB_BINDING, dbStub);

            System.out.println("Database RMI server running on port " + port);
            System.out.println("Bound service name: " + DEFAULT_DB_BINDING);
        } catch (Exception e) {
            System.err.println("Database server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

class RegistrationDB implements DBInterface {
    protected ArrayList vStudent;
    protected ArrayList vCourse;

    public RegistrationDB() throws IOException {
        this("./Students.txt", "./Courses.txt");
    }

    public RegistrationDB(String sStudentFileName, String sCourseFileName)
            throws FileNotFoundException, IOException {
        BufferedReader objStudentFile = new BufferedReader(new FileReader(sStudentFileName));
        BufferedReader objCourseFile = new BufferedReader(new FileReader(sCourseFileName));

        this.vStudent = new ArrayList();
        this.vCourse = new ArrayList();

        while (objStudentFile.ready()) {
            this.vStudent.add(new Student(objStudentFile.readLine()));
        }
        while (objCourseFile.ready()) {
            this.vCourse.add(new Course(objCourseFile.readLine()));
        }

        objStudentFile.close();
        objCourseFile.close();
    }

    @Override
    public synchronized ArrayList getAllStudentRecords() {
        return this.vStudent;
    }

    @Override
    public synchronized ArrayList getAllCourseRecords() {
        return this.vCourse;
    }

    @Override
    public synchronized Student getStudentRecord(String sSID) {
        for (int i = 0; i < this.vStudent.size(); i++) {
            Student objStudent = (Student) this.vStudent.get(i);
            if (objStudent.match(sSID)) {
                return objStudent;
            }
        }
        return null;
    }

    @Override
    public synchronized String getStudentName(String sSID) {
        for (int i = 0; i < this.vStudent.size(); i++) {
            Student objStudent = (Student) this.vStudent.get(i);
            if (objStudent.match(sSID)) {
                return objStudent.getName();
            }
        }
        return null;
    }

    @Override
    public synchronized Course getCourseRecord(String sCID, String sSection) {
        for (int i = 0; i < this.vCourse.size(); i++) {
            Course objCourse = (Course) this.vCourse.get(i);
            if (objCourse.match(sCID, sSection)) {
                return objCourse;
            }
        }
        return null;
    }

    @Override
    public synchronized String getCourseName(String sCID) {
        for (int i = 0; i < this.vCourse.size(); i++) {
            Course objCourse = (Course) this.vCourse.get(i);
            if (objCourse.match(sCID)) {
                return objCourse.getName();
            }
        }
        return null;
    }

    @Override
    public synchronized void makeARegistration(String sSID, String sCID, String sSection) {
        Student objStudent = this.getStudentRecord(sSID);
        Course objCourse = this.getCourseRecord(sCID, sSection);

        if (objStudent != null && objCourse != null) {
            objStudent.registerCourse(objCourse);
            objCourse.registerStudent(objStudent);
        }
    }

    @Override
    public synchronized boolean checkCourseConflict(String sSID, String sCID, String sSection) {
        Student objStudent = this.getStudentRecord(sSID);
        Course objCourse = this.getCourseRecord(sCID, sSection);

        if (objStudent == null || objCourse == null) {
            return true;
        }

        ArrayList vCourse = objStudent.getRegisteredCourses();
        for (int i = 0; i < vCourse.size(); i++) {
            if (((Course) vCourse.get(i)).conflicts(objCourse)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public synchronized boolean checkOverbooking(String sCID, String sSection) {
        Course objCourse = this.getCourseRecord(sCID, sSection);
        if (objCourse == null) {
            return false;
        }

        return objCourse.getRegisteredStudents().size() > 3;
    }
}
