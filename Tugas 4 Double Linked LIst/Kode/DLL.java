
public class DLL {

    Node head, tail;
    int size = 0;

    
    void inisialisasi() {
        head = null;
        tail = null;
        size = 0;
    }

   
    boolean isEmpty() {
        return (size == 0);
    }

   
    int size() {
        return size;
    }

    
    void addFirst(Node input) {
        if (isEmpty()) {
            head = input;
            tail = input;
        } else {
            input.next = head;
            head.prev = input;
            head = input;
        }
        size++;
    }

   
    void addLast(Node input) {
        if (isEmpty()) {
            head = input;
            tail = input;
        } else {
            tail.next = input;
            input.prev = tail;
            tail = input;
        }
        size++;
    }

    public void insertSorted(Mahasiswa data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            
            addFirst(newNode);
            return;
        }

       
        if (data.getIpk() <= ((Mahasiswa) head.data).getIpk()) {
            addFirst(newNode);
            return;
        }

       
        if (data.getIpk() >= ((Mahasiswa) tail.data).getIpk()) {
            addLast(newNode);
            return;
        }
        
     
        Node current = head;
       
        while (current != null && data.getIpk() > ((Mahasiswa) current.data).getIpk()) {
            current = current.next;
        }

        
        newNode.prev = current.prev;
        newNode.next = current;
        current.prev.next = newNode;
        current.prev = newNode;
        size++;
    }

   
    public void displayAscending() {
        if (isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        System.out.println("Data Mahasiswa (Ascending by IPK):");
        Node current = head;
        while (current != null) {
            System.out.println("  " + current.data.toString());
            current = current.next;
        }
    }

    
    public void displayDescending() {
        if (isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        System.out.println("Data Mahasiswa (Descending by IPK):");
        Node current = tail;
        while (current != null) {
            System.out.println("  " + current.data.toString());
            current = current.prev;
        }
    }

   
    public static void main(String[] args) {
        
        DLL listMahasiswa = new DLL();

       
        Mahasiswa mhs1 = new Mahasiswa("23001", "Budi", 3.5);
        Mahasiswa mhs2 = new Mahasiswa("23002", "Siti", 3.8);
        Mahasiswa mhs3 = new Mahasiswa("23003", "Andi", 3.2);
        Mahasiswa mhs4 = new Mahasiswa("23004", "Citra", 4.0);
        Mahasiswa mhs5 = new Mahasiswa("23005", "Dewi", 3.8); 

       
        System.out.println("Inserting students into the list...");
        listMahasiswa.insertSorted(mhs1);
        listMahasiswa.insertSorted(mhs2);
        listMahasiswa.insertSorted(mhs3);
        listMahasiswa.insertSorted(mhs4);
        listMahasiswa.insertSorted(mhs5);
        System.out.println("All students have been inserted.\n");

       
        listMahasiswa.displayAscending();
        System.out.println(); 
        listMahasiswa.displayDescending();
    }
}
