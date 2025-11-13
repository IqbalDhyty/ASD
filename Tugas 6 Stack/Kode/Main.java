import java.util.Scanner;

// Class untuk setiap elemen dalam Linked List
class Node {
    String url;
    Node next;

    // Constructor untuk membuat node baru
    public Node(String url) {
        this.url = url;
        this.next = null;
    }
}

// Class yang mengimplementasikan Stack menggunakan Linked List
class BrowserHistory {
    private Node top;

    // Constructor untuk inisialisasi stack kosong
    public BrowserHistory() {
        this.top = null;
    }

    // Menambahkan halaman baru ke atas stack (push)
    public void visit(String url) {
        Node newNode = new Node(url);
        newNode.next = top;
        top = newNode;
    }

    // Kembali ke halaman sebelumnya (pop)
    public void back() {
        if (top == null) {
            System.out.println("EMPTY");
            return;
        }
        
        // Pindahkan top ke elemen berikutnya, secara efektif menghapus elemen teratas
        top = top.next;
        
        // Jika setelah pop masih ada elemen, tampilkan halaman tujuan undo
        if (top != null) {
            System.out.println("Undo to: " + top.url);
        }
    }

    // Menampilkan halaman yang sedang aktif (peek)
    public void currentPage() {
        if (top == null) {
            System.out.println("EMPTY");
        } else {
            System.out.println(top.url);
        }
    }
}

// Class utama untuk menjalankan program
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BrowserHistory history = new BrowserHistory();

        while (true) {
            String input = scanner.nextLine();
            String[] parts = input.split(" ");
            String command = parts[0];

            switch (command) {
                case "VISIT":
                    if (parts.length > 1) {
                        history.visit(parts[1]);
                    }
                    break;
                case "BACK":
                    history.back();
                    break;
                case "CURRENT":
                    history.currentPage();
                    break;
                case "EXIT":
                    System.out.println("Program selesai");
                    scanner.close();
                    return; // Keluar dari program
                default:
                    // Perintah tidak dikenal, abaikan.
                    break;
            }
        }
    }
}