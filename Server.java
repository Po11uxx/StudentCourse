import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static final int DEFAULT_ACTIVITY_PORT = 1100;

    public static void main(String[] args) {
        String dbHost = "localhost";
        int dbPort = Database.DEFAULT_DB_PORT;
        int activityPort = DEFAULT_ACTIVITY_PORT;

        try {
            if (args.length >= 1) {
                dbHost = args[0];
            }
            if (args.length >= 2) {
                dbPort = Integer.parseInt(args[1]);
            }
            if (args.length >= 3) {
                activityPort = Integer.parseInt(args[2]);
            }

            Registry dbRegistry = LocateRegistry.getRegistry(dbHost, dbPort);
            DBInterface db = (DBInterface) dbRegistry.lookup(Database.DEFAULT_DB_BINDING);

            Registry activityRegistry = LocateRegistry.createRegistry(activityPort);
            activityRegistry.rebind("ListAllStudents", new ListAllStudentsActivity(db));
            activityRegistry.rebind("ListAllCourses", new ListAllCoursesActivity(db));
            activityRegistry.rebind("ListStudentsRegistered", new ListStudentsRegisteredActivity(db));
            activityRegistry.rebind("ListCoursesRegistered", new ListCoursesRegisteredActivity(db));
            activityRegistry.rebind("ListCoursesCompleted", new ListCoursesCompletedActivity(db));
            activityRegistry.rebind("RegisterStudent", new RegisterStudentActivity(db));

            System.out.println("Activity RMI server running on port " + activityPort);
            System.out.println("Connected to DB at " + dbHost + ":" + dbPort);
        } catch (Exception e) {
            System.err.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
