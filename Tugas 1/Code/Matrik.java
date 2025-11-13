/**
 * Kelas Matrik untuk merepresentasikan dan memanipulasi matriks.
 * Menggunakan nested class 'Larik' untuk representasi vektor.
 *
 * @author [Nama Anda/Original Author]
 * @version 2.1
 */
public class Matrik {

    private int jumlahBaris;
    private int jumlahKolom;
    private double[][] data;

    // --- CONSTRUCTORS ---
    
    public Matrik(int baris, int kolom) {
        this.jumlahBaris = baris;
        this.jumlahKolom = kolom;
        this.data = new double[baris][kolom];
    }

    public Matrik(double[][] array2D) {
        this(array2D.length, array2D[0].length);
        for (int i = 0; i < this.jumlahBaris; i++) {
            for (int j = 0; j < this.jumlahKolom; j++) {
                this.data[i][j] = array2D[i][j];
            }
        }
    }
    
    // --- GETTERS & SETTERS ---

    public int getJumlahBaris() { return this.jumlahBaris; }
    public int getJumlahKolom() { return this.jumlahKolom; }
    public double getItem(int indeksBaris, int indeksKolom) { return this.data[indeksBaris][indeksKolom]; }
    public void setItem(int indeksBaris, int indeksKolom, double nilai) { this.data[indeksBaris][indeksKolom] = nilai; }

    // --- OPERASI MATRIKS (STATIC) ---

    public static Matrik tambah(Matrik A, Matrik B) {
        if (A.getJumlahBaris() != B.getJumlahBaris() || A.getJumlahKolom() != B.getJumlahKolom()) {
            System.out.println("Error: Dimensi matriks tidak sama.");
            return null;
        }
        Matrik C = new Matrik(A.getJumlahBaris(), A.getJumlahKolom());
        for (int i = 0; i < A.getJumlahBaris(); i++) {
            for (int j = 0; j < A.getJumlahKolom(); j++) {
                C.setItem(i, j, A.getItem(i, j) + B.getItem(i, j));
            }
        }
        return C;
    }

    public static Larik vektorKaliMatriks(Larik L, Matrik M) {
        if (L.getSize() != M.getJumlahBaris()) {
            System.out.println("Error: Ukuran vektor tidak sesuai dengan jumlah baris matriks.");
            return null;
        }
        Larik hasil = new Larik(M.getJumlahKolom());
        for (int i = 0; i < M.getJumlahKolom(); i++) {
            Larik kolomMatriks = M.getKolom(i);
            double nilai = Larik.LarikKaliLarik(L, kolomMatriks);
            hasil.isiItem(i, nilai);
        }
        return hasil;
    }

    public static Matrik transpos(Matrik A) {
        Matrik hasilTranspos = new Matrik(A.getJumlahKolom(), A.getJumlahBaris());
        for (int i = 0; i < A.getJumlahBaris(); i++) {
            for (int j = 0; j < A.getJumlahKolom(); j++) {
                hasilTranspos.setItem(j, i, A.getItem(i, j));
            }
        }
        return hasilTranspos;
    }

    // --- OPERASI INSTANCE ---

    public Larik getBaris(int indeksBaris) {
        if (indeksBaris < 0 || indeksBaris >= this.jumlahBaris) {
            System.out.println("Error: Indeks baris di luar jangkauan.");
            return null;
        }
        Larik baris = new Larik(this.jumlahKolom);
        for (int j = 0; j < this.jumlahKolom; j++) {
            baris.isiItem(j, this.getItem(indeksBaris, j));
        }
        return baris;
    }

    public Larik getKolom(int indeksKolom) {
        Larik l = new Larik(this.jumlahBaris);
        for (int i = 0; i < this.jumlahBaris; i++) {
            l.isiItem(i, this.getItem(i, indeksKolom));
        }
        return l;
    }
    
    public void cetak(String komentar) {
        System.out.println(komentar);
        for (int i = 0; i < this.jumlahBaris; i++) {
            for (int j = 0; j < this.jumlahKolom; j++) {
                System.out.printf("%.2f\t", this.data[i][j]);
            }
            System.out.println();
        }
        System.out.println(); // Memberi spasi antar matriks
    }

    // =====================================================================
    // == KELAS LARIK SEBAGAI STATIC NESTED CLASS (INNER CLASS) ==
    // =====================================================================
    
    public static class Larik {
        private double[] data;
        private int size;

        public Larik(int ukuran) {
            this.size = ukuran;
            this.data = new double[ukuran];
        }

        public int getSize() { return this.size; }
        public double getItem(int indeks) { return this.data[indeks]; }
        public void isiItem(int indeks, double nilai) { this.data[indeks] = nilai; }

        public static double LarikKaliLarik(Larik A, Larik B) {
            double hasil = 0;
            for (int i = 0; i < A.getSize(); i++) {
                hasil += A.getItem(i) * B.getItem(i);
            }
            return hasil;
        }

        /**
         * Mencetak isi Larik/Vektor ke konsol.
         * @param komentar Judul yang akan ditampilkan.
         */
        public void cetak(String komentar) {
            System.out.println(komentar);
            for (int i = 0; i < this.size; i++) {
                System.out.printf("%.2f  ", this.data[i]);
            }
            System.out.println("\n");
        }
    }

    // =====================================================================
    // == MAIN METHOD UNTUK TESTING ==
    // =====================================================================
    public static void main(String[] args) {
        Matrik A, B, C;
        double[][] data1 = {{1, 2, 3}, {3, 4, 7}};
        double[][] data2 = {{4, 5, 1}, {6, 1, 9}};

        A = new Matrik(data1);
        B = new Matrik(data2);
        
        A.cetak("Matriks A:");
        B.cetak("Matriks B:");
        
        C = Matrik.tambah(A, B);
        C.cetak("Hasil Penjumlahan A + B (Matriks C):");
        
        Matrik CT = Matrik.transpos(C);
        CT.cetak("Transpos dari C (Matriks CT):");
        
        Larik l1 = C.getBaris(1);
        l1.cetak("Baris ke-2 dari C (Larik l1):");
        
        // Memperbaiki pemanggilan metode dan assignment
        Larik l2 = Matrik.vektorKaliMatriks(l1, CT);
        l2.cetak("Hasil kali l1 * CT (Larik l2):");
    }
}