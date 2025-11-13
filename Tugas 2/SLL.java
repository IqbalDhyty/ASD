
public class SLL {
    Node head, tail;
    int size = 0;

   
    public boolean isEmpty() {
        return (size == 0);
    }

    public int size() {
        return size;
    }

    public void addFirst(Node input) {
        if (isEmpty()) {
            head = input;
            tail = input;
        } else {
            input.next = head;
            head = input;
        }
        size++;
    }

    public void addLast(Node input) {
        if (isEmpty()) {
            head = input;
            tail = input;
        } else {
            tail.next = input;
            tail = input;
        }
        size++;
    }

   
    public void insertAfter(Object key, Node input) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.equals(key)) {
                input.next = temp.next;
                temp.next = input;
                if (input.next == null) { 
                    tail = input;
                }
                size++;
                System.out.println("Insert data " + input.data + " after " + key + " success.");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Insert failed. Key " + key + " not found.");
    }

    public void insertAt(int index, Node input) {
        if (index < 0 || index > size) {
            System.out.println("Insert failed. Invalid index.");
            return;
        }
        if (index == 0) {
            addFirst(input);
        } else if (index == size) {
            addLast(input);
        } else {
            Node temp = head;
            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }
            input.next = temp.next;
            temp.next = input;
            size++;
        }
    }

   
    public void removeFirst() {
        if (!isEmpty()) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            size--;
        } else {
            System.out.println("Remove failed. List is empty.");
        }
    }
    
    
    public void removeLast() {
        if (!isEmpty()) {
            if (head == tail) { 
                head = tail = null;
            } else {
                Node temp = head;
                while (temp.next != tail) {
                    temp = temp.next;
                }
                temp.next = null;
                tail = temp;
            }
            size--;
        } else {
             System.out.println("Remove failed. List is empty.");
        }
    }

    
    public void removeAt(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Remove failed. Invalid index.");
            return;
        }
        if (index == 0) {
            removeFirst();
        } else if (index == size - 1) {
            removeLast();
        } else {
            Node temp = head;
            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            size--;
        }
    }

    
    public Object getData(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Get data failed. Invalid index.");
            return null;
        }
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp.data;
    }

    
    public void print() {
        if (isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        System.out.print("Isi List: ");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SLL list = new SLL();
        
        System.out.println("--- Testing Add Operations ---");
        list.addFirst(new Node("C"));
        list.print();
        list.addLast(new Node("D"));
        list.print();
        list.addFirst(new Node("B"));
        list.print();
        list.addFirst(new Node("A"));
        list.print(); // A -> B -> C -> D -> null

        System.out.println("\n--- Testing Insert Operations ---");
        list.insertAt(2, new Node("X")); // Insert at index 2
        list.print(); // A -> B -> X -> C -> D -> null
        list.insertAfter("D", new Node("E"));
        list.print(); // A -> B -> X -> C -> D -> E -> null

        System.out.println("\n--- Testing Get Data Operation ---");
        System.out.println("Data at index 3: " + list.getData(3)); // Should be C

        System.out.println("\n--- Testing Remove Operations ---");
        list.removeAt(2); // Remove X
        list.print(); // A -> B -> C -> D -> E -> null
        list.removeFirst(); // Remove A
        list.print(); // B -> C -> D -> E -> null
        list.removeLast(); // Remove E
        list.print(); // B -> C -> D -> null
    }
}