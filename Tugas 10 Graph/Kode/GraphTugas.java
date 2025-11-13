public class GraphTugas {

    // 1. IMPLEMENTASI QUEUE (dari TugasQueueDLL.java, dimodifikasi)
    class MyQueue {
        class NodeQueue {
            int data;
            NodeQueue next;
            NodeQueue prev;

            NodeQueue(int data) {
                this.data = data;
                this.next = null;
                this.prev = null;
            }
        }

        NodeQueue head = null;
        NodeQueue tail = null;

        public boolean isEmpty() {
            return head == null;
        }

        public void enqueue(int item) {
            NodeQueue newNode = new NodeQueue(item);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                newNode.next = head;
                head.prev = newNode;
                head = newNode;
            }
        }

        public int dequeue() {
            if (tail == null) {
                throw new RuntimeException("Queue kosong");
            }

            int dequeuedItem = tail.data;

            if (head == tail) {
                head = null;
                tail = null;
            } else {
                tail = tail.prev;
                tail.next = null;
            }
            return dequeuedItem;
        }
    }

    // 2. IMPLEMENTASI STACK (untuk DFS)
    class MyStack {
        class NodeStack {
            int data;
            NodeStack next;

            NodeStack(int data) {
                this.data = data;
            }
        }
        
        NodeStack top = null;

        public boolean isEmpty() {
            return top == null;
        }

        public void push(int item) {
            NodeStack newNode = new NodeStack(item);
            newNode.next = top;
            top = newNode;
        }

        public int pop() {
            if (isEmpty()) {
                throw new RuntimeException("Stack kosong");
            }
            int poppedItem = top.data;
            top = top.next;
            return poppedItem;
        }
    }

    // 3. IMPLEMENTASI GRAPH (dari Modul 11)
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

    public GraphTugas(int n) {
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
    
    // 4. METODE DFS (menggunakan MyStack)
    public void dfs(int startNode) {
        System.out.println("\nDFS Mulai dari node " + startNode + ":");
        boolean[] visited = new boolean[jNode];
        MyStack stack = new MyStack();
        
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

    // 5. METODE BFS (menggunakan MyQueue)
    public void bfs(int startNode) {
        System.out.println("\nBFS Mulai dari node " + startNode + ":");
        boolean[] visited = new boolean[jNode];
        MyQueue queue = new MyQueue();
        
        visited[startNode] = true;
        queue.enqueue(startNode);
        
        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            System.out.print(current + " ");
            
            Node n = node[current];
            while (n != null) {
                int neighbor = n.getDt();
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.enqueue(neighbor);
                }
                n = n.getNext();
            }
        }
        System.out.println();
    }

    // 6. MAIN METHOD
    public static void main(String[] args) {
        GraphTugas g = new GraphTugas(5);
        
        g.addAdj(0, 3);
        g.addAdj(0, 1);
        g.addAdj(1, 4);
        g.addAdj(1, 2);
        g.addAdj(2, 4);
        g.addAdj(2, 1);
        g.addAdj(4, 3);
        
        g.cetak("Kondisi awal");

        g.dfs(0);
        g.bfs(0);
    }
}