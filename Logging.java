import java.util.Observable;
import java.util.Observer;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * This class represents a logging component which is responsible for writing text messages
 * into log files upon receiving show events. Show events are expected to carry a
 * <code>String</code> object as its parameter that is to be displayed. This component need to
 * subscribe to those events to receive them, which is done at the time of creation.
 *
 * @author Xinyi Xu
 * @version 1.0
 */

public class Logging implements Observer{
    /**
     * Constructs a logging component. A new logging component subscribes to show events
     * at the time of creation.
     */
    private PrintWriter writer;

    public Logging() {
        EventBus.subscribeTo(EventBus.EV_SHOW, this);

        try {
            writer = new PrintWriter(new FileWriter(
                    "system.log", true
            ));
        } catch (IOException e) {
            System.err.println("Unable to open log file.");
        }
    }

    /**
     * Event handler of this client output component. On receiving a show event, the attached
     * <code>String</code> object is written in system.log file.
     *
     * @param event an event object. (caution: not to be directly referenced)
     * @param param a parameter object of the event. (to be cast to appropriate data type)
     */
    @Override
    public void update(Observable event, Object param) {
        if (param instanceof String && writer != null) {
            writer.println((String) param);
            writer.flush();
        }
    }
}
