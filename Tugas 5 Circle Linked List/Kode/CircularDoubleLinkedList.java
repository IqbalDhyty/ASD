// Nama file: CircularDoubleLinkedList.java

class NodeCDLL {
    Object data;
    NodeCDLL sebelum;
    NodeCDLL setelah;
}

public class CircularDoubleLinkedList {
    private NodeCDLL pAwal, pAkhir;
    private int jumlah;

    public CircularDoubleLinkedList() {
        pAwal = null;
        pAkhir = null;
        jumlah = 0;
    }

    public void sisipDataDiAwal(Object data) {
        NodeCDLL pBaru = new NodeCDLL();
        pBaru.data = data;
        pBaru.sebelum = pBaru;
        pBaru.setelah = pBaru;
        if (pAwal == null) {
            pAwal = pBaru;
            pAkhir = pBaru;
        } else {
            pBaru.sebelum = pAkhir;
            pBaru.setelah = pAwal;
            pAwal.sebelum = pBaru;
            pAkhir.setelah = pBaru;
            pAwal = pBaru;
        }
        jumlah++;
    }

    // --- BAGIAN YANG DILENGKAPI ---
    public void sisipDataDiAkhir(Object data) {
        NodeCDLL pBaru = new NodeCDLL();
        pBaru.data = data;
        pBaru.sebelum = pBaru;
        pBaru.setelah = pBaru;
        if (pAwal == null) {
            pAwal = pBaru;
            pAkhir = pBaru;
        } else {
            pBaru.sebelum = pAkhir;
            pBaru.setelah = pAwal;
            pAwal.sebelum = pBaru;
            pAkhir.setelah = pBaru;
            pAkhir = pBaru; // Perbedaan utama dengan sisip di awal
        }
        jumlah++;
    }

    public void hapusData(Object dtHapus) {
        if (pAwal == null) {
            System.out.println("List Kosong!");
            return;
        }

        NodeCDLL pKini = pAwal;
        boolean ketemu = false;
        int i = 0;
        do {
            if (pKini.data.equals(dtHapus)) {
                ketemu = true;
                break;
            }
            pKini = pKini.setelah;
            i++;
        } while (i < jumlah);

        if (ketemu) {
            if (jumlah == 1) { // Hapus satu-satunya node
                pAwal = null;
                pAkhir = null;
            } else {
                if (pKini == pAwal) { // Hapus node pertama
                    pAwal = pAwal.setelah;
                }
                if (pKini == pAkhir) { // Hapus node terakhir
                    pAkhir = pAkhir.sebelum;
                }
                // Sambungkan pointer sebelum dan setelah dari node yang dihapus
                pKini.sebelum.setelah = pKini.setelah;
                pKini.setelah.sebelum = pKini.sebelum;
            }
            jumlah--;
        } else {
            System.out.println("Data " + dtHapus + " tidak ditemukan!");
        }
    }
    // --- AKHIR BAGIAN YANG DILENGKAPI ---

    public void cetak(String komentar) {
        System.out.println(komentar);
        if (pAwal == null) {
            System.out.println("List Kosong");
            return;
        }
        NodeCDLL pCetak = pAwal;
        int i = 0;
        do {
            System.out.print(pCetak.data + " <-> ");
            pCetak = pCetak.setelah;
            i++;
        } while (i < jumlah);
        System.out.println();
    }

    public static void main(String[] args) {
        CircularDoubleLinkedList cdll = new CircularDoubleLinkedList();
        cdll.sisipDataDiAwal(new Integer(50));
        cdll.sisipDataDiAwal(new Integer(60));
        cdll.sisipDataDiAwal(new Integer(70));
        cdll.cetak("cdll Asal");

        // --- PENGUJIAN METHOD BARU ---
        System.out.println("\n--- Pengujian Method Baru ---");
        cdll.sisipDataDiAkhir(new Integer(200));
        cdll.cetak("Setelah sisip 200 di akhir:");

        cdll.hapusData(60); // Hapus di tengah
        cdll.cetak("Setelah hapus data 60:");

        cdll.hapusData(70); // Hapus di awal
        cdll.cetak("Setelah hapus data 70:");

        cdll.hapusData(200); // Hapus di akhir
        cdll.cetak("Setelah hapus data 200:");

        cdll.hapusData(999); // Coba hapus data yang tidak ada
    }
}