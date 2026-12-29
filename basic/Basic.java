package basic;

public class Basic {
    public static void main(String[] args) {
        System.out.println("this is graph implementation using adjacency matrix");
        Graph g = new Graph(3);
        g.addEdge(1,2 );
        g.addEdge(1,3 );
        g.addEdge(2,3 );

        g.printGraph();
    }
}

class Graph {
    int[][] m;
    int v;

    public Graph(int vertices) {
    this.v = vertices+1;
        this.m = new int[vertices+1][vertices+1];
    }

    public void addEdge(int a, int b){
        this.m[a][b] = 1;
        this.m[b][a] = 1;
    }
    public void printGraph(){
        for(int i=1; i<this.v; i++){
            for(int j=1; j<this.v; j++){
                System.err.print(this.m[i][j] + " "); 
            }
            System.err.println();
        }
    }
}
