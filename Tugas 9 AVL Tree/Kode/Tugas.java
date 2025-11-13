public class Tugas {
    private Node root;

    public Tugas() {
        root = null;
    }

    private Node cariNode(int dt) {
        Node temp = root;
        while (temp != null) {
            if (dt == temp.data)
                return temp;
            else if (dt < temp.data)
                temp = temp.pKiri;
            else
                temp = temp.pKanan;
        }
        return null;
    }

    public boolean sisipDt(int dt) {
        if (root == null) {
            root = new Node(dt, 1, null, null, null);
            return true;
        }

        Node temp = root;
        Node prev = null;
        while (temp != null) {
            if (dt == temp.data)
                return false;
            else if (dt < temp.data) {
                prev = temp;
                temp = temp.pKiri;
            } else {
                prev = temp;
                temp = temp.pKanan;
            }
        }

        temp = new Node(dt, 1, null, null, prev);
        if (dt < prev.data)
            prev.pKiri = temp;
        else
            prev.pKanan = temp;

        rebalance(temp);
        return true;
    }

    public void hapusDt(int dt) {
        Node nodeHapus = cariNode(dt);
        if (nodeHapus == null) {
            return;
        }

        Node nodeMulaiRebalance;
        
        if (nodeHapus.pKiri == null && nodeHapus.pKanan == null) {
            nodeMulaiRebalance = hapusDaun(nodeHapus);
        } else if (nodeHapus.pKiri == null || nodeHapus.pKanan == null) {
            nodeMulaiRebalance = hapusNodeSatuAnak(nodeHapus);
        } else {
            nodeMulaiRebalance = hapusNodeDuaAnak(nodeHapus);
        }

        if (nodeMulaiRebalance != null) {
            rebalance(nodeMulaiRebalance);
        }
    }

    private Node hapusDaun(Node nodeHapus) {
        Node parent = nodeHapus.pInduk;
        if (parent == null) {
            root = null;
        } else if (parent.pKiri == nodeHapus) {
            parent.pKiri = null;
        } else {
            parent.pKanan = null;
        }
        return parent;
    }

    private Node hapusNodeSatuAnak(Node nodeHapus) {
        Node parent = nodeHapus.pInduk;
        Node anak = (nodeHapus.pKiri != null) ? nodeHapus.pKiri : nodeHapus.pKanan;

        if (parent == null) {
            root = anak;
        } else if (parent.pKiri == nodeHapus) {
            parent.pKiri = anak;
        } else {
            parent.pKanan = anak;
        }

        if (anak != null) {
            anak.pInduk = parent;
        }
        return parent;
    }

    private Node hapusNodeDuaAnak(Node nodeHapus) {
        Node successor = getSuccessor(nodeHapus);
        nodeHapus.data = successor.data;
        
        if (successor.pKiri == null && successor.pKanan == null) {
            return hapusDaun(successor);
        } else {
            return hapusNodeSatuAnak(successor);
        }
    }
    
    private Node getSuccessor(Node node) {
        Node temp = node.pKanan;
        while (temp.pKiri != null) {
            temp = temp.pKiri;
        }
        return temp;
    }

    private void rebalance(Node temp) {
        while (temp != null) {
            temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
            
            int balance = tinggi(temp.pKiri) - tinggi(temp.pKanan);
            int balanceKiri = (temp.pKiri == null) ? 0 : tinggi(temp.pKiri.pKiri) - tinggi(temp.pKiri.pKanan);
            int balanceKanan = (temp.pKanan == null) ? 0 : tinggi(temp.pKanan.pKanan) - tinggi(temp.pKanan.pKiri);

            if (balance >= 2 && balanceKiri >= 0) {
                temp = putarKanan(temp);
            } else if (balance <= -2 && balanceKanan >= 0) {
                temp = putarKiri(temp);
            } else if (balance >= 2 && balanceKiri < 0) {
                temp = putarKiriKanan(temp);
            } else if (balance <= -2 && balanceKanan < 0) {
                temp = putarKananKiri(temp);
            }

            temp = temp.pInduk;
        }
    }

    private Node putarKanan(Node z) {
        Node y = z.pKiri;
        Node T3 = y.pKanan;
        Node parent = z.pInduk;

        y.pKanan = z;
        z.pInduk = y;
        z.pKiri = T3;
        if (T3 != null) {
            T3.pInduk = z;
        }

        y.pInduk = parent;
        if (parent == null) {
            root = y;
        } else if (parent.pKiri == z) {
            parent.pKiri = y;
        } else {
            parent.pKanan = y;
        }

        z.tinggi = Math.max(tinggi(z.pKiri), tinggi(z.pKanan)) + 1;
        y.tinggi = Math.max(tinggi(y.pKiri), tinggi(y.pKanan)) + 1;
        
        return y;
    }

    private Node putarKiri(Node z) {
        Node y = z.pKanan;
        Node T2 = y.pKiri;
        Node parent = z.pInduk;

        y.pKiri = z;
        z.pInduk = y;
        z.pKanan = T2;
        if (T2 != null) {
            T2.pInduk = z;
        }

        y.pInduk = parent;
        if (parent == null) {
            root = y;
        } else if (parent.pKiri == z) {
            parent.pKiri = y;
        } else {
            parent.pKanan = y;
        }
        
        z.tinggi = Math.max(tinggi(z.pKiri), tinggi(z.pKanan)) + 1;
        y.tinggi = Math.max(tinggi(y.pKiri), tinggi(y.pKanan)) + 1;

        return y;
    }

    private Node putarKiriKanan(Node z) {
        z.pKiri = putarKiri(z.pKiri);
        return putarKanan(z);
    }

    private Node putarKananKiri(Node z) {
        z.pKanan = putarKanan(z.pKanan);
        return putarKiri(z);
    }

    public int tinggi() {
        if (root == null) return 0;
        return root.tinggi;
    }

    private int tinggi(Node node) {
        if (node == null)
            return 0;
        else
            return node.tinggi;
    }

    public void inOrderTraversal() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(Node r) {
        if (r == null)
            return;
        inOrder(r.pKiri);
        System.out.printf("-%d", r.data);
        inOrder(r.pKanan);
    }

    public static void main(String[] args) {
        Tugas t = new Tugas();
        int[] data = {3, 4, 6, 5, 15, 10, 20, 17, 25};
        
        System.out.println("--- Proses Sisip Data ---");
        for (int dt : data) {
            t.sisipDt(dt);
            System.out.print("Sisip " + dt + ": ");
            t.inOrderTraversal();
        }

        System.out.println("\n--- Proses Hapus Data ---");

        int dataHapus1 = 4;
        System.out.print("Hapus " + dataHapus1 + " (Daun): ");
        t.hapusDt(dataHapus1);
        t.inOrderTraversal();

        int dataHapus2 = 15;
        System.out.print("Hapus " + dataHapus2 + " (1 Anak Kanan): ");
        t.hapusDt(dataHapus2);
        t.inOrderTraversal();
        
        int dataHapus3 = 6;
        System.out.print("Hapus " + dataHapus3 + " (2 Anak): ");
        t.hapusDt(dataHapus3);
        t.inOrderTraversal();
        
        int dataHapus4 = 10;
        System.out.print("Hapus " + dataHapus4 + " (Root baru): ");
        t.hapusDt(dataHapus4);
        t.inOrderTraversal();
    }
}