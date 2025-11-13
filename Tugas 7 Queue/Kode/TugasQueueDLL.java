import java.util.Scanner;

public class TugasQueueDLL {

    class Node {
        char data;
        Node next;
        Node prev;

        Node(char data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    Node head = null;
    Node tail = null;
    int count = 0;
    int keluar = 0;
    Scanner masuk = new Scanner(System.in);

    public void enqueue(char item) {
        Node newNode = new Node(item);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        count++;
        System.out.print("\n# Enqueue item: " + item);
    }

    public void dequeue() {
        if (tail == null) {
            System.out.print("\n## Queue kosong");
        } else {
            char dequeuedItem = tail.data;
            if (head == tail) {
                head = null;
                tail = null;
            } else {
                tail = tail.prev;
                tail.next = null;
            }
            count--;
            System.out.print("\n## Dequeue Value: " + dequeuedItem);
        }
    }

    public void printAll() {
        System.out.print("\n## Queue Size: " + count);
        Node current = head;
        int i = 0;
        while (current != null) {
            System.out.print("\n## Node " + i + ", Value: " + current.data);
            current = current.next;
            i++;
        }
    }

    public void menu() {
        System.out.print("\n\nMasukkan operasi yang akan dilakukan (1:enqueue, 2:dequeue, 3:print): ");
        int choice = masuk.nextInt();
        switch (choice) {
            case 1: {
                System.out.print("\nMasukkan huruf yang akan di-enqueue: ");
                char item = masuk.next().charAt(0);
                enqueue(item);
                break;
            }
            case 2: {
                dequeue();
                break;
            }
            case 3: {
                printAll();
                break;
            }
            default: {
                System.out.print("\n1:enqueue, 2:dequeue, 3:print\n");
                keluar = 1;
                break;
            }
        }
    }

    public static void main(String[] args) {
        TugasQueueDLL queue = new TugasQueueDLL();
        do {
            queue.menu();
        } while (queue.keluar == 0);
    }
}