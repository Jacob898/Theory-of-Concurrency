public class GrainedList {

    private final Node head;
    private final Node tail;
    //private final int MAX_SIZE;
    private int size = 0;

    public GrainedList() {
        head = new Node(new Object());
        tail = head;
    }

    public boolean contains(Object o){
        Node prev = head;
        prev.lock.lock();

        Node curr = prev.next;
        while (curr != null) {
            curr.lock.lock();

            if (curr.value.equals(o)) {
                return true;
            }
            prev.lock.unlock();
            prev = curr;
            curr = curr.next;
        }
        prev.lock.unlock();
        return false;
    }


//    public void add(Object o) throws InterruptedException {
//        Node nodeToAdd = new Node(o);
//        while (size == MAX_SIZE) {
//
//        }
//    }

    public void add(Object o){
        Node nodeToAdd = new Node(o);

        Node prev = head;
        prev.lock.lock();
        Node curr = prev.next;
        while (curr != null) {
            curr.lock.lock();
            prev.lock.unlock();
            prev = curr;
            curr = curr.next;
        }
        prev.next = nodeToAdd;
        prev.lock.unlock();
    }

    public void remove(Object o) {
        Node prev = head;
        prev.lock.lock();
        try {
            Node curr =  prev.next;
            while (curr != null) {
                curr.lock.lock();
                if(curr.value.equals(o)) {
                    prev.next = curr.next;
                }

                prev.lock.unlock();
                prev = curr;
                curr = curr.next;

            }
        } finally {
            prev.lock.unlock();
        }

    }



}
