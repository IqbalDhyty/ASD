import java.util.Arrays;
import java.util.PriorityQueue;

public class WeightedGraph {

    private class Node {
        private int destination;
        private int weight;
        private Node next;

        public Node(int dest, int w, Node n) {
            this.destination = dest;
            this.weight = w;
            this.next = n;
        }
    }

    private Node[] node;
    private int jNode;

    public WeightedGraph(int n) {
        this.jNode = n;
        this.node = new Node[n];
    }

    public void addAdj(int head, int dest, int weight) {
        Node n = new Node(dest, weight, node[head]);
        node[head] = n;
    }

    public void cetak(String komentar) {
        System.out.println(komentar);
        for (int i = 0; i < jNode; i++) {
            System.out.print("[" + i + "]");
            Node n = node[i];
            while (n != null) {
                System.out.print("->(" + n.destination + ", " + n.weight + ")");
                n = n.next;
            }
            System.out.println();
        }
    }
    
    public int dijkstra(int source, int destination) {
        int[] dist = new int[jNode];
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        
        dist[source] = 0;
        pq.add(new int[]{source, 0});
        
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            int d = current[1];
            
            if (d > dist[u]) {
                continue;
            }
            
            if (u == destination) {
                return dist[u];
            }
            
            Node n = node[u];
            while (n != null) {
                int v = n.destination;
                int weight = n.weight;
                
                if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    pq.add(new int[]{v, dist[v]});
                }
                n = n.next;
            }
        }
        
        return dist[destination] == Integer.MAX_VALUE ? -1 : dist[destination];
    }
    
    public static void main(String[] args) {
        WeightedGraph wg = new WeightedGraph(5);
        wg.addAdj(0, 1, 10);
        wg.addAdj(0, 3, 5);
        wg.addAdj(1, 2, 1);
        wg.addAdj(1, 3, 2);
        wg.addAdj(2, 4, 4);
        wg.addAdj(3, 1, 3);
        wg.addAdj(3, 2, 9);
        wg.addAdj(3, 4, 2);
        wg.addAdj(4, 2, 6);

        wg.cetak("Weighted Graph");
        
        int jarak = wg.dijkstra(0, 4);
        System.out.println("\nJarak terpendek dari 0 ke 4: " + jarak);
        
        int jarak2 = wg.dijkstra(0, 2);
        System.out.println("Jarak terpendek dari 0 ke 2: " + jarak2);
    }
}