
class NodeCSLL_TPA {
    Object data;
    NodeCSLL_TPA setelah;
}

public class CSLLTanpaPAkhir {
    private NodeCSLL_TPA pAwal;
    private int jumlah;

   

    public void sisipDataDiAwal(Object data) {
        NodeCSLL_TPA pBaru = new NodeCSLL_TPA();
        pBaru.data = data;
        if (pAwal == null) {
            pAwal = pBaru;
            pBaru.setelah = pAwal;
        } else {
          
            NodeCSLL_TPA pAkhir = pAwal;
            while (pAkhir.setelah != pAwal) {
                pAkhir = pAkhir.setelah;
            }
            pBaru.setelah = pAwal;
            pAkhir.setelah = pBaru;
            pAwal = pBaru;
        }
        jumlah++;
    }

    public void sisipDataDiAkhir(Object data) {
        NodeCSLL_TPA pBaru = new NodeCSLL_TPA();
        pBaru.data = data;
        if (pAwal == null) {
            pAwal = pBaru;
            pBaru.setelah = pAwal;
        } else {
        
            NodeCSLL_TPA pAkhir = pAwal;
            while (pAkhir.setelah != pAwal) {
                pAkhir = pAkhir.setelah;
            }
            pAkhir.setelah = pBaru;
            pBaru.setelah = pAwal;
           
        }
        jumlah++;
    }

    
}