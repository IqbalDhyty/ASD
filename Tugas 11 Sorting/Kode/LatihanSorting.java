public class LatihanSorting {

    public static void main(String[] args) {
        int[] data1 = {10, 25, 5, 20, 1, 15};
        int[] data2 = {10, 25, 5, 20, 1, 15};

        System.out.println("=== Bubble Sort Descending ===");
        bubbleSortDescending(data1);

        System.out.println("\n=== Selection Sort Descending ===");
        selectionSortDescending(data2);
    }

    public static void bubbleSortDescending(int[] arr) {
        int n = arr.length;
        int perbandingan = 0;
        int pergeseran = 0;

        for (int i = 0; i < n - 1; i++) {
            System.out.println("Iterasi ke-" + (i + 1) + ":");
            for (int j = 0; j < n - i - 1; j++) {
                perbandingan++;
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    pergeseran++;
                }
            }
            tampilArray(arr);
        }
        System.out.println("Total Perbandingan: " + perbandingan);
        System.out.println("Total Pergeseran: " + pergeseran);
    }

    public static void selectionSortDescending(int[] arr) {
        int n = arr.length;
        int perbandingan = 0;
        int pergeseran = 0;

        for (int i = 0; i < n - 1; i++) {
            System.out.println("Iterasi ke-" + (i + 1) + ":");
            int maxIdx = i;
            for (int j = i + 1; j < n; j++) {
                perbandingan++;
                if (arr[j] > arr[maxIdx]) {
                    maxIdx = j;
                }
            }
            if (maxIdx != i) {
                int temp = arr[i];
                arr[i] = arr[maxIdx];
                arr[maxIdx] = temp;
                pergeseran++;
            }
            tampilArray(arr);
        }
        System.out.println("Total Perbandingan: " + perbandingan);
        System.out.println("Total Pergeseran: " + pergeseran);
    }

    public static void tampilArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}   