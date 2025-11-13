import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Graph {

    private class Node {
        private int data;
        private Node next;

        public Node(int dt, Node n) {
            this.data = dt;
            this.next = n;
        }

        public int getDt() {
            return data;
        }

        public Node getNext() {
            return next;
        }
    }

    private Node[] node;
    private int jNode;

    public Graph(int n) {
        this.jNode = n;
        this.node = new Node[n];
    }

    public void addAdj(int head, int adj) {
        Node n = new Node(adj, node[head]);
        node[head] = n;
    }

    public void cetak(String komentar) {
        System.out.println(komentar);
        for (int i = 0; i < jNode; i++) {
            System.out.print("[" + i + "]");
            Node n = node[i];
            while (n != null) {
                System.out.print("->" + n.getDt());
                n = n.getNext();
            }
            System.out.println();
        }
    }

    
    public int getOutDegree(int head) {
        int count = 0;
        Node n = node[head];
        while (n != null) {
            count++;
            n = n.getNext();
        }
        return count;
    }

    
    public int getInDegree(int dest) {
        int count = 0;
        for (int i = 0; i < jNode; i++) {
            Node n = node[i];
            while (n != null) {
                if (n.getDt() == dest) {
                    count++;
                }
                n = n.getNext();
            }
        }
        return count;
    }

    
    public int getJumlahTetangga(int head) {
        return getOutDegree(head);
    }

    
    public void dfs(int startNode) {
        System.out.println("\nDFS Mulai dari node " + startNode + ":");
        boolean[] visited = new boolean[jNode];
        Stack<Integer> stack = new Stack<>();
        
        stack.push(startNode);
        
        while (!stack.isEmpty()) {
            int current = stack.pop();
            
            if (!visited[current]) {
                visited[current] = true;
                System.out.print(current + " ");
                
                Node n = node[current];
                while (n != null) {
                    if (!visited[n.getDt()]) {
                        stack.push(n.getDt());
                    }
                    n = n.getNext();
                }
            }
        }
        System.out.println();
    }

    public void bfs(int startNode) {
        System.out.println("\nBFS Mulai dari node " + startNode + ":");
        boolean[] visited = new boolean[jNode];
        Queue<Integer> queue = new LinkedList<>();
        
        visited[startNode] = true;
        queue.add(startNode);
        
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            
            Node n = node[current];
            while (n != null) {
                int neighbor = n.getDt();
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
                n = n.getNext();
            }
        }
        System.out.println();
    }

    
    public static void main(String[] args) {
        Graph g = new Graph(5);
        
        g.addAdj(0, 3);
        g.addAdj(0, 1);
        g.addAdj(1, 4);
        g.addAdj(1, 2);
        g.addAdj(2, 4);
        g.addAdj(2, 1);
        g.addAdj(4, 3);
        
        g.cetak("Kondisi awal");

        
        System.out.println("\n--- Latihan ---");
        System.out.println("Out-degree node 1: " + g.getOutDegree(1));
        System.out.println("In-degree node 4: " + g.getInDegree(4));
        System.out.println("Jumlah tetangga node 0: " + g.getJumlahTetangga(0));

        
        g.dfs(0);
        g.bfs(0);
    }
}