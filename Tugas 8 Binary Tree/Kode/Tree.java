import java.util.Random;

class Node {
    int data;
    Node nodeKiri;
    Node nodeKanan;

    public Node(int dt) {
        data = dt;
        nodeKiri = nodeKanan = null;
    }

    public void sisipDt(int dtSisip) {
        if (dtSisip < data) {
            if (nodeKiri == null)
                nodeKiri = new Node(dtSisip);
            else
                nodeKiri.sisipDt(dtSisip);
        } else if (dtSisip > data) {
            if (nodeKanan == null) 
                nodeKanan = new Node(dtSisip);
            else
                nodeKanan.sisipDt(dtSisip);  
        }
    }
}

public class Tree {
    private Node root;

    public Tree() {
        root = null;
    }

    public void sisipDtNode(int dtSisip) {
        if (root == null)
            root = new Node(dtSisip);
        else
            root.sisipDt(dtSisip);
    }

    // Traversal Methods (dari modul) 
    public void preorderTraversal() {
        preorder(root);
    }

    private void preorder(Node node) {
        if (node == null) return;
        System.out.printf("%d ", node.data);
        preorder(node.nodeKiri);
        preorder(node.nodeKanan);
    }

    public void inorderTraversal() {
        inorder(root);
    }

    private void inorder(Node node) {
        if (node == null) return;
        inorder(node.nodeKiri);
        System.out.printf("%d ", node.data);
        inorder(node.nodeKanan);
    }

    public void postorderTraversal() {
        postorder(root);
    }

    private void postorder(Node node) {
        if (node == null) return;
        postorder(node.nodeKiri);
        postorder(node.nodeKanan);
        System.out.printf("%d ", node.data);
    }

  

    
     
    public int countNodes() {
        return countNodesRecursive(root);
    }

    private int countNodesRecursive(Node node) {
        if (node == null) {
            return 0;
        }
        
        return 1 + countNodesRecursive(node.nodeKiri) + countNodesRecursive(node.nodeKanan);
    }

    
    public int countLeaves() {
        return countLeavesRecursive(root);
    }

    private int countLeavesRecursive(Node node) {
        if (node == null) {
            return 0;
        }
        
        if (node.nodeKiri == null && node.nodeKanan == null) {
            return 1;
        }
        
        return countLeavesRecursive(node.nodeKiri) + countLeavesRecursive(node.nodeKanan);
    }

    
    public int getHeight() {
        return getHeightRecursive(root);
    }

    private int getHeightRecursive(Node node) {
        if (node == null) {
            return -1; 
        }
       
        int leftHeight = getHeightRecursive(node.nodeKiri);
        int rightHeight = getHeightRecursive(node.nodeKanan);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    
    public int getLevels() {
       
        return getHeight() + 1;
    }

  

    public static void main(String args[]) {
        Tree tree = new Tree(); 
        int nilai;
        Random randomNumber = new Random();

        System.out.println("Sisip nilai data berikut: "); 

       
        for (int i = 1; i <= 10; i++) {
            nilai = randomNumber.nextInt(100);
            System.out.print(nilai + " ");
            tree.sisipDtNode(nilai);
        }

        System.out.println("\n\nPreorder traversal");
        tree.preorderTraversal();

        System.out.println("\n\nInorder traversal");
        tree.inorderTraversal();

        System.out.println("\n\nPostorder traversal");
        tree.postorderTraversal();
        System.out.println();

        
        System.out.println("\n\n--- Statistik Pohon ---");
        System.out.println("Banyaknya Node  : " + tree.countNodes());
        System.out.println("Banyaknya Daun  : " + tree.countLeaves());
        System.out.println("Tinggi Pohon    : " + tree.getHeight());
        System.out.println("Jumlah Level    : " + tree.getLevels());
    }
}