
class NodeCSLL_TJ {
    Object data;
    NodeCSLL_TJ setelah;
}

public class CSLLTanpaJumlah {
    private NodeCSLL_TJ pAwal, pAkhir;

    
    public void hapusData(Object dtHapus) {
        if (pAwal == null) return;
        
        NodeCSLL_TJ pKini = pAwal;
        NodeCSLL_TJ pSbl = pAkhir;

        do {
            if (pKini.data.equals(dtHapus)) {
                if (pKini == pAwal && pKini == pAkhir) { // Hanya 1 node
                    pAwal = null; pAkhir = null;
                } else if (pKini == pAwal) { // Hapus awal
                    pAwal = pAwal.setelah;
                    pAkhir.setelah = pAwal;
                } else if (pKini == pAkhir) { // Hapus akhir
                    pAkhir = pSbl;
                    pAkhir.setelah = pAwal;
                } else { // Hapus tengah
                    pSbl.setelah = pKini.setelah;
                }
                return; // Keluar setelah data ditemukan dan dihapus
            }
            pSbl = pKini;
            pKini = pKini.setelah;
        } while (pKini != pAwal);
    }
    
    public void cetak(String komentar) {
        System.out.println(komentar);
        if (pAwal == null) {
            System.out.println("List Kosong");
            return;
        }
        NodeCSLL_TJ pCetak = pAwal;
        do {
            System.out.print(pCetak.data + " -> ");
            pCetak = pCetak.setelah;
        } while (pCetak != pAwal); // Berhenti saat kembali ke awal
        System.out.println();
    }
    
}