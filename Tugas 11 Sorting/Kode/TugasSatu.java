import java.util.Arrays;

public class TugasSatu {
    public static void main(String[] args) {
        int jumlahData = 50;
        int[] dataAwal = new int[jumlahData];
        
        for (int i = 0; i < jumlahData; i++) {
            dataAwal[i] = (int) (Math.random() * 100);
        }

        int[] dataUntukBubble = Arrays.copyOf(dataAwal, dataAwal.length);
        int[] dataUntukInsertion = Arrays.copyOf(dataAwal, dataAwal.length);

        System.out.println("Sorting 50 Data Acak");
        System.out.println("----------------------");

        bubbleSortCounter(dataUntukBubble);
        insertionSortCounter(dataUntukInsertion);
    }

    public static void bubbleSortCounter(int[] arr) {
        int n = arr.length;
        int iterasi = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                iterasi++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("Bubble Sort membutuhkan: " + iterasi + " iterasi loop dalam.");
    }

    public static void insertionSortCounter(int[] arr) {
        int n = arr.length;
        int iterasi = 0;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                iterasi++;
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
            if (j >= 0) iterasi++; 
        }
        System.out.println("Insertion Sort membutuhkan: " + iterasi + " kali cek kondisi while.");
    }
}