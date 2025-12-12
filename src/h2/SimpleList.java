package h2;

public class SimpleList {
    public Node head;

    public SimpleList(){
        this.head = new Node(Integer.MIN_VALUE);
    }

    public Node getFirst(){return head.next;}

    public Node getLast(){
        Node current = head.next;
        if (current == null){
            return null;
        }
        while (current.next != null){
            current = current.next;
        }
        return current;
    }

    public void append(int newValue){
        Node current = head.next;
        if (head.next == null) {
            head.next = new Node(newValue);
            return;
        }
        while (current.next != null){
            current = current.next;
        }
        current.next = new Node(newValue);
    }

    public Node findFirst(int value){
        Node current = head.next;
        if (head.next == null) {
            return null;
        }
        while (current != null){
            if (value == current.value){
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public boolean insertAfter(int preValue, int newValue){
        Node current = head.next;
        if (head.next == null){
            return false;
        }
        while (current != null){
            if (preValue == current.value){
                Node oldNode = current.next;
                Node newNode = new Node(newValue);
                newNode.next = oldNode;
                current.next = newNode;


                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean delete(int value){
        Node current = head.next;
        Node previous = head;
        if (head.next == null){
            return false;
        }
        while (current != null){
            if (value == current.value){
                previous.next = current.next;
                return true;
            }
            current = current.next;
            previous = previous.next;
        }
        return false;
    }
}