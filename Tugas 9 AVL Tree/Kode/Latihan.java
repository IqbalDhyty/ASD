public class Latihan {
    private Node root;

    public Latihan() {
        root = null;
    }

    public boolean cariDt(int dt) {
        Node temp = root;
        while (temp != null) {
            if (dt == temp.data)
                return true;
            else if (dt < temp.data)
                temp = temp.pKiri;
            else
                temp = temp.pKanan;
        }
        return false;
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

    private void rebalance(Node temp) {
        while (temp != null) {
            int balance = tinggi(temp.pKiri) - tinggi(temp.pKanan);
            int balanceKiri = 0;
            int balanceKanan = 0;

            if (temp.pKiri != null) {
                balanceKiri = tinggi(temp.pKiri.pKiri) - tinggi(temp.pKiri.pKanan);
            }
            if (temp.pKanan != null) {
                balanceKanan = tinggi(temp.pKanan.pKanan) - tinggi(temp.pKanan.pKiri);
            }

            if (balance >= 2 && balanceKiri >= 0) {
                temp = putarKanan(temp);
            } else if (balance <= -2 && balanceKanan >= 0) {
                temp = putarKiri(temp);
            } else if (balance >= 2 && balanceKiri < 0) {
                temp = putarKiriKanan(temp);
            } else if (balance <= -2 && balanceKanan < 0) {
                temp = putarKananKiri(temp);
            }
            
            temp.tinggi = Math.max(tinggi(temp.pKiri), tinggi(temp.pKanan)) + 1;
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

    public int jumlahNode() {
        return jumlahNode(root);
    }

    private int jumlahNode(Node node) {
        if (node == null)
            return 0;
        else
            return 1 + jumlahNode(node.pKiri) + jumlahNode(node.pKanan);
    }

    public void inOrderTraversal() {
        inOrder(root);
    }

    private void inOrder(Node r) {
        if (r == null)
            return;
        inOrder(r.pKiri);
        System.out.printf("-%d", r.data);
        inOrder(r.pKanan);
    }

    public static void main(String[] args) {
        Latihan t = new Latihan();
        t.sisipDt(3);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(4);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(6);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(5);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(15);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(10);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(20);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(17);
        t.inOrderTraversal();
        System.out.println();
        t.sisipDt(25);
        t.inOrderTraversal();
        System.out.println();
    }
}

class Node {
    int data;
    int tinggi;
    Node pKiri;
    Node pKanan;
    Node pInduk;

    public Node(int dt, int tg, Node pKi, Node pKa, Node pI) {
        this.data = dt;
        this.tinggi = tg;
        this.pKiri = pKi;
        this.pKanan = pKa;
        this.pInduk = pI;
    }
}
