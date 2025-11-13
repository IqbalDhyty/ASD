

class NodeCSLL {
    Object data;
    NodeCSLL setelah;
}

public class CircularSingleLinkedList {
    private NodeCSLL pAwal, pAkhir;
    private int jumlah;

    public CircularSingleLinkedList() {
        pAwal = null;
        pAkhir = null;
        
        jumlah = 0;
    }

    public void sisipDataDiAwal(Object data) {
        NodeCSLL pBaru = new NodeCSLL();
        pBaru.data = data;
        pBaru.setelah = pBaru;
        if (pAwal == null) {
            pAwal = pBaru;
            pAkhir = pBaru;
        } else {
            pBaru.setelah = pAwal;
            pAkhir.setelah = pBaru;
            pAwal = pBaru;
        }
        jumlah++;
    }

    // --- BAGIAN YANG DILENGKAPI ---
    public void sisipDataDiAkhir(Object data) {
        NodeCSLL pBaru = new NodeCSLL();
        pBaru.data = data;
        pBaru.setelah = pBaru;
        if (pAwal == null) {
            pAwal = pBaru;
            pAkhir = pBaru;
        } else {
            pAkhir.setelah = pBaru;
            pBaru.setelah = pAwal;
            pAkhir = pBaru;
        }
        jumlah++;
    }

    public void hapusSatuDataDiAwal() {
        if (pAwal != null) {
            if (jumlah == 1) { // Jika hanya ada satu node
                pAwal = null;
                pAkhir = null;
            } else {
                NodeCSLL pHapus = pAwal;
                pAwal = pAwal.setelah;
                pAkhir.setelah = pAwal;
                pHapus = null; // Garbage collection
            }
            jumlah--;
        } else {
            System.out.println("List Kosong!");
        }
    }

    public void hapusSatuDataDiAkhir() {
        if (pAwal != null) {
            if (jumlah == 1) { // Jika hanya ada satu node
                pAwal = null;
                pAkhir = null;
            } else {
                NodeCSLL pCari = pAwal;
                // Cari node sebelum pAkhir
                while (pCari.setelah != pAkhir) {
                    pCari = pCari.setelah;
                }
                NodeCSLL pHapus = pAkhir;
                pAkhir = pCari;
                pAkhir.setelah = pAwal;
                pHapus = null; // Garbage collection
            }
            jumlah--;
        } else {
            System.out.println("List Kosong!");
        }
    }
    // --- AKHIR BAGIAN YANG DILENGKAPI ---

    public void hapusData(Object dtHapus) {
        if (pAwal != null) {
            NodeCSLL pSbl, pKini;
            pSbl = null;
            pKini = pAwal;
            boolean ketemu = false;
            int i = 0;
            // Loop while dengan kondisi yang benar
            do {
                if (pKini.data.equals(dtHapus)) {
                    ketemu = true;
                    break;
                }
                pSbl = pKini;
                pKini = pKini.setelah;
                i++;
            } while (i < jumlah);

            if (ketemu) {
                if (pSbl == null && jumlah == 1) { // Hapus satu-satunya node
                    pAwal = null;
                    pAkhir = null;
                } else if (pKini == pAwal) { // Hapus node pertama
                    hapusSatuDataDiAwal();
                    // Koreksi agar jumlah tidak berkurang dua kali
                    jumlah++; // karena hapusSatuDataDiAwal sudah mengurangi
                } else {
                    if (pAkhir == pKini) {
                        pAkhir = pSbl;
                    }
                    pSbl.setelah = pKini.setelah;
                }
                jumlah--;
            }
        }
    }

    public void cetak(String komentar) {
        System.out.println(komentar);
        if (pAwal == null) {
            System.out.println("List Kosong");
            return;
        }
        NodeCSLL pCetak = pAwal;
        int i = 0;
        do {
            System.out.print(pCetak.data + " -> ");
            pCetak = pCetak.setelah;
            i++;
        } while (i < jumlah);
        System.out.println();
    }

    public static void main(String[] args) {
        CircularSingleLinkedList csll = new CircularSingleLinkedList();
        csll.sisipDataDiAwal(new Integer(50));
        csll.sisipDataDiAwal(new Integer(60));
        csll.sisipDataDiAwal(new Integer(70));
        csll.cetak("csll Asal");

        // --- PENGUJIAN METHOD BARU ---
        System.out.println("\n--- Pengujian Method Baru ---");
        csll.sisipDataDiAkhir(new Integer(100));
        csll.cetak("Setelah sisip 100 di akhir:");

        csll.hapusSatuDataDiAwal();
        csll.cetak("Setelah hapus satu data di awal:");

        csll.hapusSatuDataDiAkhir();
        csll.cetak("Setelah hapus satu data di akhir:");

        csll.hapusData(60);
        csll.cetak("Setelah hapus data 60:");
    }
}