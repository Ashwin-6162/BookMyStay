import java.util.LinkedList;
import java.util.Queue;

public class BookingRequestQueue {

    Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation r) {
        queue.add(r);
    }

    public boolean hasPendingRequests() {
        return !queue.isEmpty();
    }

    public Reservation processRequest() {
        return queue.poll(); // FIFO
    }
}