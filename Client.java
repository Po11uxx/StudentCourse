import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {
    private static void show(PrintWriter logWriter, String message) {
        System.out.println(message);
        logWriter.println(message);
        logWriter.flush();
    }

    public static void main(String[] args) {
        String serverHost = "localhost";
        int serverPort = Server.DEFAULT_ACTIVITY_PORT;

        try {
            if (args.length >= 1) {
                serverHost = args[0];
            }
            if (args.length >= 2) {
                serverPort = Integer.parseInt(args[1]);
            }

            Registry activityRegistry = LocateRegistry.getRegistry(serverHost, serverPort);
            IActivity listAllStudents = (IActivity) activityRegistry.lookup("ListAllStudents");
            IActivity listAllCourses = (IActivity) activityRegistry.lookup("ListAllCourses");
            IActivity listStudentsRegistered = (IActivity) activityRegistry.lookup("ListStudentsRegistered");
            IActivity listCoursesRegistered = (IActivity) activityRegistry.lookup("ListCoursesRegistered");
            IActivity listCoursesCompleted = (IActivity) activityRegistry.lookup("ListCoursesCompleted");
            IActivity registerStudent = (IActivity) activityRegistry.lookup("RegisterStudent");

            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter logWriter = new PrintWriter(new FileWriter("system.log", true));

            while (true) {
                show(logWriter, "\nStudent Registration System\n");
                show(logWriter, "1) List all students");
                show(logWriter, "2) List all courses");
                show(logWriter, "3) List students who registered for a course");
                show(logWriter, "4) List courses a student has registered for");
                show(logWriter, "5) List courses a student has completed");
                show(logWriter, "6) Register a student for a course");
                show(logWriter, "x) Exit");
                show(logWriter, "\nEnter your choice and press return >> ");
                String sChoice = reader.readLine().trim();

                if (sChoice.equals("1")) {
                    show(logWriter, "\n" + listAllStudents.execute());
                    continue;
                }

                if (sChoice.equals("2")) {
                    show(logWriter, "\n" + listAllCourses.execute());
                    continue;
                }

                if (sChoice.equals("3")) {
                    show(logWriter, "\nEnter course ID and press return >> ");
                    String sCID = reader.readLine().trim();
                    show(logWriter, "\nEnter course section and press return >> ");
                    String sSection = reader.readLine().trim();
                    show(logWriter, "\n" + listStudentsRegistered.execute(sCID + " " + sSection));
                    continue;
                }

                if (sChoice.equals("4")) {
                    show(logWriter, "\nEnter student ID and press return >> ");
                    String sSID = reader.readLine().trim();
                    show(logWriter, "\n" + listCoursesRegistered.execute(sSID));
                    continue;
                }

                if (sChoice.equals("5")) {
                    show(logWriter, "\nEnter student ID and press return >> ");
                    String sSID = reader.readLine().trim();
                    show(logWriter, "\n" + listCoursesCompleted.execute(sSID));
                    continue;
                }

                if (sChoice.equals("6")) {
                    show(logWriter, "\nEnter student ID and press return >> ");
                    String sSID = reader.readLine().trim();
                    show(logWriter, "\nEnter course ID and press return >> ");
                    String sCID = reader.readLine().trim();
                    show(logWriter, "\nEnter course section and press return >> ");
                    String sSection = reader.readLine().trim();
                    show(logWriter, "\n" + registerStudent.execute(sSID + " " + sCID + " " + sSection));
                    continue;
                }

                if (sChoice.equalsIgnoreCase("x")) {
                    break;
                }
            }

            reader.close();
            logWriter.close();
        } catch (Exception e) {
            System.err.println("Client error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
