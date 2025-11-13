import java.util.Scanner;


class Node {
    int nilai;
    Node kiri, kanan;

    
    public Node(int item) {
        nilai = item;
        kiri = kanan = null;
    }
}


class BinarySearchTree {
    
   
    Node root;

  
    public BinarySearchTree() {
        root = null;
    }

    
    public void insert(int nilai) {
        root = insertRec(root, nilai);
    }

    private Node insertRec(Node current, int nilai) {
     
        if (current == null) {
            return new Node(nilai);
        }

       
        if (nilai < current.nilai) {
            current.kiri = insertRec(current.kiri, nilai);
        } else if (nilai > current.nilai) {
            current.kanan = insertRec(current.kanan, nilai);
        }
      
      
        return current;
    }


    public boolean search(int nilai) {
        return searchRec(root, nilai);
    }

    
    private boolean searchRec(Node current, int nilai) {
        
        if (current == null) {
            return false;
        }

       
        if (current.nilai == nilai) {
            return true;
        }

      
        if (nilai < current.nilai) {
            return searchRec(current.kiri, nilai);
        } else {
            return searchRec(current.kanan, nilai);
        }
    }

    
    public void display() {
        
        StringBuilder sb = new StringBuilder();
        inOrderRec(root, sb);
        
        if (sb.length() == 0) {
            System.out.println("EMPTY");
        } else {
           
            System.out.println(sb.toString().trim());
        }
    }

    
    private void inOrderRec(Node current, StringBuilder sb) {
        if (current != null) {
            inOrderRec(current.kiri, sb);
            sb.append(current.nilai).append(" ");
            inOrderRec(current.kanan, sb);
        }
    }

    
    public int countNodes() {
        return countNodesRec(root);
    }

    
    private int countNodesRec(Node current) {
        if (current == null) {
            return 0;
        }
       
        return 1 + countNodesRec(current.kiri) + countNodesRec(current.kanan);
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree();


        while (true) {
            String command = sc.next(); 
            switch (command) {
                case "INSERT":
                    int nilaiInsert = sc.nextInt();
                    bst.insert(nilaiInsert);
                 
                    break;
                
                case "SEARCH":
                    int nilaiSearch = sc.nextInt();
                    if (bst.search(nilaiSearch)) {
                        System.out.println("Found");
                    } else {
                        System.out.println("Not Found");
                    }
                    break;

                case "DISPLAY":
                    bst.display();
                    break;

                case "COUNT":
                    System.out.println("Total nodes: " + bst.countNodes());
                    break;

                case "EXIT":
                    System.out.println("Program selesai");
                    sc.close(); 
                    return; 

                default:
               
                    System.out.println("Perintah tidak dikenal.");
                    break;
            }
        }
    }
}