import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public abstract class AbstractActivity extends UnicastRemoteObject implements IActivity {
    protected DBInterface db;

    protected AbstractActivity(DBInterface db) throws RemoteException {
        super();
        this.db = db;
    }

    @Override
    public String execute() throws RemoteException {
        return execute("");
    }
}
