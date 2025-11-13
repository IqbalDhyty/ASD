/**
 * Kelas Larik untuk merepresentasikan vektor atau array satu dimensi.
 */
public class Larik {

    private double[] data;
    private int size;

    /**
     * Constructor untuk membuat Larik dengan ukuran tertentu.
     *
     * @param ukuran Jumlah elemen dalam Larik.
     */
    public Larik(int ukuran) {
        this.size = ukuran;
        this.data = new double[ukuran];
    }

    /**
     * Mendapatkan jumlah elemen dalam Larik.
     *
     * @return Ukuran Larik.
     */
    public int getSize() {
        return this.size;
    }

    /**
     * Mengisi atau mengubah nilai item pada indeks tertentu.
     *
     * @param indeks Posisi item yang akan diisi.
     * @param nilai  Nilai yang akan dimasukkan.
     */
    public void isiItem(int indeks, double nilai) {
        if (indeks >= 0 && indeks < this.size) {
            this.data[indeks] = nilai;
        }
    }
    
    /**
     * Mengambil nilai item pada indeks tertentu.
     *
     * @param indeks Posisi item yang akan diambil.
     * @return Nilai pada indeks tersebut.
     */
    public double getItem(int indeks) {
        if (indeks >= 0 && indeks < this.size) {
            return this.data[indeks];
        }
        // Mengembalikan nilai default atau melempar exception jika indeks di luar batas
        return -1; // atau throw new IndexOutOfBoundsException();
    }

    /**
     * Fungsi statis untuk perkalian dot product antara dua Larik.
     *
     * @param A Larik pertama.
     * @param B Larik kedua.
     * @return Hasil perkalian (sebuah nilai double).
     */
    public static double LarikKaliLarik(Larik A, Larik B) {
        // Perkalian dot product hanya bisa dilakukan jika ukurannya sama
        if (A.getSize() != B.getSize()) {
            System.out.println("Error: Ukuran kedua larik tidak sama untuk perkalian!");
            return 0;
        }

        double hasil = 0;
        for (int i = 0; i < A.getSize(); i++) {
            hasil += A.getItem(i) * B.getItem(i);
        }
        return hasil;
    }
}