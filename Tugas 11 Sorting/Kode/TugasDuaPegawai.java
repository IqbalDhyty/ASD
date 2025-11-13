import java.util.Scanner;

class Pegawai {
    String nip;
    String nama;

    public Pegawai(String nip, String nama) {
        this.nip = nip;
        this.nama = nama;
    }

    public String toString() {
        return "NIP: " + nip + " | Nama: " + nama;
    }
}

public class TugasDuaPegawai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pegawai[] dataPegawai = {
            new Pegawai("105", "Budi"),
            new Pegawai("102", "Andi"),
            new Pegawai("109", "Zara"),
            new Pegawai("101", "Citra"),
            new Pegawai("104", "Dian")
        };

        System.out.println("Data Awal:");
        tampilData(dataPegawai);

        System.out.println("\nMenu Sorting Pegawai:");
        System.out.println("1. Berdasarkan NIP");
        System.out.println("2. Berdasarkan Nama");
        System.out.print("Pilih (1/2): ");
        int pilihKategori = sc.nextInt();

        System.out.println("1. Ascending");
        System.out.println("2. Descending");
        System.out.print("Pilih (1/2): ");
        int pilihUrutan = sc.nextInt();

        boolean isNip = (pilihKategori == 1);
        boolean isAsc = (pilihUrutan == 1);

        insertionSortPegawai(dataPegawai, isNip, isAsc);

        System.out.println("\nHasil Sorting:");
        tampilData(dataPegawai);
    }

    public static void insertionSortPegawai(Pegawai[] arr, boolean byNip, boolean asc) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Pegawai key = arr[i];
            int j = i - 1;

            while (j >= 0 && cekKondisi(arr[j], key, byNip, asc)) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    public static boolean cekKondisi(Pegawai p1, Pegawai p2, boolean byNip, boolean asc) {
        int comparison;
        if (byNip) {
            comparison = p1.nip.compareTo(p2.nip);
        } else {
            comparison = p1.nama.compareTo(p2.nama);
        }

        if (asc) {
            return comparison > 0;
        } else {
            return comparison < 0;
        }
    }

    public static void tampilData(Pegawai[] arr) {
        for (Pegawai p : arr) {
            System.out.println(p);
        }
    }
}