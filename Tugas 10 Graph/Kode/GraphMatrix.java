public class GraphMatrix {
    private int[][] matrix;
    private int numVertices;

    public GraphMatrix(int numVertices) {
        this.numVertices = numVertices;
        matrix = new int[numVertices][numVertices];
    }

    public void addEdge(int source, int destination) {
        if (source >= 0 && source < numVertices && destination >= 0 && destination < numVertices) {
            matrix[source][destination] = 1;
        }
    }

    public void removeEdge(int source, int destination) {
        if (source >= 0 && source < numVertices && destination >= 0 && destination < numVertices) {
            matrix[source][destination] = 0;
        }
    }

    public void cetak(String komentar) {
        System.out.println(komentar);
        System.out.print("  ");
        for (int i = 0; i < numVertices; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        for (int i = 0; i < numVertices; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < numVertices; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        GraphMatrix gm = new GraphMatrix(5);
        gm.addEdge(0, 1);
        gm.addEdge(0, 3);
        gm.addEdge(1, 2);
        gm.addEdge(1, 4);
        gm.addEdge(2, 1);
        gm.addEdge(2, 4);
        gm.addEdge(4, 3);
        
        gm.cetak("Graph Adjacency Matrix");
    }
}