class Graph{
    int vertices;
    boolean matrix[][];
    Graph(int vertices){
        this.vertices=vertices;
        this.matrix=new boolean[vertices][vertices];
    }
    public void addedge(int source,int destination){
        this.matrix[source][destination]=true;
        this.matrix[destination][source]=true;
    }
}

public class Graph_Adj_matrix {
    public static void main(String[] args) {
        int vertices=3;
        Graph gp=new Graph(vertices);
        gp.addedge(0, 1);
        gp.addedge(0, 2);
        gp.addedge(2, 1);
        for(int i=0;i<vertices;i++){
            for(int j=0;j<vertices;j++){
                System.out.print(gp.matrix[i][j]+" ");
            }
            System.out.println();

        }
    }
}

