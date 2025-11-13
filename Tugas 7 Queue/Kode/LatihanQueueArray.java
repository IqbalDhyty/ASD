import java.util.Scanner;

public class LatihanQueueArray {

    static final int MAX_SIZE = 10;
    char[] arr_queue = new char[MAX_SIZE];
    int rear = 0;
    int keluar = 0;
    Scanner masuk = new Scanner(System.in);

    public void enqueue(char item) {
        if (rear == MAX_SIZE) {
            System.out.print("\n# Queue Penuh");
        } else {
            for (int i = rear; i > 0; i--) {
                arr_queue[i] = arr_queue[i - 1];
            }
            arr_queue[0] = item;
            rear++;
            System.out.print("\n# Enqueue item: " + item);
        }
    }

    public void dequeue() {
        if (rear == 0) {
            System.out.print("\n## Queue kosong");
        } else {
            rear--;
            char dequeuedItem = arr_queue[rear];
            System.out.print("\n## Dequeue Value: " + dequeuedItem);
        }
    }

    public void printAll() {
        System.out.print("\n## Queue Size: " + rear);
        for (int i = 0; i < rear; i++) {
            System.out.print("\n## No Urut/index: " + i + ", Value: " + arr_queue[i]);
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
        LatihanQueueArray queue = new LatihanQueueArray();
        do {
            queue.menu();
        } while (queue.keluar == 0);
    }
}