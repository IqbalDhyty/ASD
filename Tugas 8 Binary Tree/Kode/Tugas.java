
public class Tugas {

    private int[] treeArray;
    private int size;
    private int capacity;

    
    public Tugas(int maxCapacity) {
        this.capacity = maxCapacity;
        this.treeArray = new int[maxCapacity];
        this.size = 0; 
    }

    
    public void insert(int data) {
        if (size >= capacity) {
            System.out.println("Error: Tree sudah penuh. Kapasitas: " + capacity);
            return;
        }
      
        treeArray[size] = data;
        size++;
        System.out.println("Ditambahkan: " + data + ", Ukuran tree sekarang: " + size);
    }

    
    public int getParentIndex(int i) {
        if (i <= 0 || i >= size) {
            return -1; 
        }
        return (i - 1) / 2;
    }

    
    public int getLeftChildIndex(int i) {
        int leftIndex = (2 * i) + 1;
        if (leftIndex >= size) {
            return -1; 
        }
        return leftIndex;
    }

   
    public int getRightChildIndex(int i) {
        int rightIndex = (2 * i) + 2;
        if (rightIndex >= size) {
            return -1; 
        }
        return rightIndex;
    }

   
    public void printTree() {
        if (size == 0) {
            System.out.println("Tree kosong.");
            return;
        }

        System.out.println("\n--- Complete Binary Tree (Array) ---");
        System.out.print("Isi Array: [ ");
        for (int i = 0; i < size; i++) {
            System.out.print(treeArray[i] + " ");
        }
        System.out.println("]");
        System.out.println("Ukuran (Total Nodes): " + size);
        System.out.println("Kapasitas Maksimum : " + capacity);
    }
    
    
    public void printStructure() {
        System.out.println("\n--- Struktur Tree ---");
         if (size == 0) {
            System.out.println("Tree kosong.");
            return;
        }
        
        for (int i = 0; i < size; i++) {
            System.out.print("Node: " + treeArray[i]);
            
            int parentIdx = getParentIndex(i);
            if (parentIdx != -1) {
                System.out.print(" | Parent: " + treeArray[parentIdx]);
            } else {
                System.out.print(" | (Root)");
            }

            int leftIdx = getLeftChildIndex(i);
            if (leftIdx != -1) {
                System.out.print(" | Kiri: " + treeArray[leftIdx]);
            }

            int rightIdx = getRightChildIndex(i);
            if (rightIdx != -1) {
                System.out.print(" | Kanan: " + treeArray[rightIdx]);
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        
        Tugas cbt = new Tugas(15);

        cbt.insert(10);
        cbt.insert(20);
        cbt.insert(30);
        cbt.insert(5);
        cbt.insert(8);
        cbt.insert(12);
        cbt.insert(40);

       
        cbt.printTree();
        
       
        cbt.printStructure();
        
        
        cbt.insert(50);
        cbt.insert(60);
        cbt.insert(70);
        cbt.insert(80);
        cbt.insert(90);
        cbt.insert(100);
        cbt.insert(110);
        cbt.insert(120);
        
       
        cbt.insert(130); // Ini akan gagal

        cbt.printTree();
    }
}