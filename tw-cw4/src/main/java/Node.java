import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Node {
    final Object value;
    Node next;
    final ReentrantLock lock = new ReentrantLock();
    private final Condition notEmpty = lock.newCondition();
    private final Condition notFull = lock.newCondition();

    public Node(Object value) {
        this.value = value;
    }
}
