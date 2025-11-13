import java.util.Scanner;

public class App {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class LinkedList {
        Node head;

      
        void insert(int data) {
            Node newNode = new Node(data);

           
            if (head == null) {
                head = newNode;
                return;
            }


            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

       
        void delete(int data) {
           
            if (head == null) {
                return;
            }

          
            if (head.data == data) {
                head = head.next;
                return;
            }

            
            Node current = head;
            Node prev = null;
            while (current != null && current.data != data) {
                prev = current;
                current = current.next;
            }

            
            if (current != null) {
                prev.next = current.next;
            }
        }

        
        void tampilkan() {
            if (head == null) {
                System.out.println("EMPTY");
                return;
            }

            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data);
                if (temp.next != null) {
                    System.out.print(" ");
                }
                temp = temp.next;
            }
            System.out.println(); 
        }

        
        void reverse() {
            if (head == null || head.next == null) {
              
                tampilkan();
                return;
            }

            Node prev = null;
            Node current = head;
            Node next = null;

            while (current != null) {
                next = current.next; 
                current.next = prev; 
                prev = current;      
                current = next;      
            }
            head = prev; 
            
            tampilkan(); 
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList list = new LinkedList();
        int pilihan;

        while (true) {
            pilihan = sc.nextInt();

            if (pilihan == 1) {
                int angka = sc.nextInt();
                list.insert(angka);
            } else if (pilihan == 2) {
                int del = sc.nextInt();
                list.delete(del); 
            } else if (pilihan == 3) {
                list.tampilkan();
            } else if (pilihan == 4) {
                list.reverse();
            } else if (pilihan == 5) {
                System.out.println("Program selesai");
                break;
            }
        }

        sc.close();
    }
}
