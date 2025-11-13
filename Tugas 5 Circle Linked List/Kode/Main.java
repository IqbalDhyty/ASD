import java.util.*;

/**
 * Kelas Light merepresentasikan satu lampu dalam linked list.
 * Setiap lampu memiliki warna dan pointer ke lampu berikutnya.
 */
class Light {
    String color;
    Light next;

    public Light(String color) {
        this.color = color;
        this.next = null;
    }
}

/**
 * Kelas TrafficLightSystem mengelola siklus lampu lalu lintas
 * menggunakan struktur data Circular Single Linked List.
 */
class TrafficLightSystem {
    private Light head;
    private Light current;

    public TrafficLightSystem() {
        head = null;
        current = null;
    }

    /**
     * Menambahkan lampu baru ke akhir siklus.
     * Jika siklus kosong, lampu baru menjadi head dan current.
     * @param color Warna lampu yang akan ditambahkan.
     */
    public void addLight(String color) {
        Light newNode = new Light(color);
        if (head == null) {
            head = newNode;
            current = newNode;
            newNode.next = head; // Menunjuk ke diri sendiri untuk membentuk siklus
        } else {
            Light temp = head;
            // Mencari node terakhir (node sebelum head)
            while (temp.next != head) {
                temp = temp.next;
            }
            // Menyambungkan node terakhir ke node baru
            temp.next = newNode;
            // Menyambungkan node baru ke head untuk menutup siklus
            newNode.next = head;
        }
    }

    /**
     * Menampilkan warna lampu yang sedang aktif (current).
     * Jika tidak ada lampu, menampilkan "EMPTY".
     */
    public void currentLight() {
        if (current == null) {
            System.out.println("EMPTY");
        } else {
            System.out.println(current.color);
        }
    }

    /**
     * Memindahkan lampu aktif (current) ke depan sebanyak 'steps' kali.
     * Kemudian menampilkan lampu aktif yang baru.
     * @param steps Jumlah langkah perpindahan.
     */
    public void nextLight(int steps) {
        if (current == null) {
            System.out.println("EMPTY");
            return;
        }
        for (int i = 0; i < steps; i++) {
            current = current.next;
        }
        System.out.println(current.color);
    }

    /**
     * Menghapus lampu dengan warna tertentu dari siklus.
     * Jika lampu yang dihapus adalah lampu aktif, lampu aktif akan berpindah ke lampu berikutnya.
     * @param color Warna lampu yang akan dihapus.
     */
    public void removeLight(String color) {
        if (head == null) {
            System.out.println("NOT_FOUND");
            return;
        }

        Light toRemove = null;
        Light prev = null;
        Light temp = head;
        
        // Cari node yang akan dihapus dan node sebelumnya (prev)
        do {
            if (temp.color.equals(color)) {
                toRemove = temp;
                break;
            }
            prev = temp;
            temp = temp.next;
        } while (temp != head);
        
        // Jika setelah dicek satu putaran penuh node tidak ditemukan
        if (toRemove == null) {
            System.out.println("NOT_FOUND");
            return;
        }

        // Jika hanya ada satu node dalam siklus
        if (head.next == head && head.color.equals(color)) {
            head = null;
            current = null;
        } else {
            // Jika ada lebih dari satu node
            if (prev == null) { // Kasus ini terjadi jika head yang dihapus
                Light lastNode = head;
                while(lastNode.next != head) {
                    lastNode = lastNode.next;
                }
                prev = lastNode;
            }

            // Jika yang dihapus adalah current, pindahkan current ke node selanjutnya
            if (current == toRemove) {
                current = toRemove.next;
            }
            
            // Jika yang dihapus adalah head, pindahkan head ke node selanjutnya
            if (head == toRemove) {
                head = toRemove.next;
            }
            
            // Sambungkan node sebelumnya (prev) dengan node setelah toRemove
            prev.next = toRemove.next;
        }
        
        System.out.println(color + " REMOVED");
    }
}

/**
 * Kelas Main sebagai driver program untuk menerima input
 * dan menjalankan sistem lampu lalu lintas.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TrafficLightSystem system = new TrafficLightSystem();

        while (sc.hasNextLine()) {
            String input = sc.nextLine().trim();
            if (input.equals("")) continue;

            String[] parts = input.split(" ", 2);
            String command = parts[0];

            switch (command) {
                case "ADD":
                    if (parts.length > 1) {
                        system.addLight(parts[1]);
                    }
                    break;
                case "CURRENT":
                    system.currentLight();
                    break;
                case "NEXT":
                    if (parts.length > 1) {
                        try {
                            int steps = Integer.parseInt(parts[1].trim());
                            system.nextLight(steps);
                        } catch (NumberFormatException e) {
                            // Abaikan jika format angka salah
                        }
                    }
                    break;
                case "REMOVE":
                     if (parts.length > 1) {
                        system.removeLight(parts[1]);
                    }
                    break;
                case "EXIT":
                    System.out.println("Program selesai");
                    sc.close();
                    return; // Keluar dari program
                default:
                    // Abaikan perintah yang tidak dikenal
                    break;
            }
        }
        sc.close();
    }
}