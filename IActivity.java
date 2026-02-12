import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IActivity extends Remote {
    String execute() throws RemoteException;

    String execute(String param) throws RemoteException;
}
