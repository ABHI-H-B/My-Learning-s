
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
class Graph3{
    int vertices;
    ArrayList<ArrayList<Integer>> graph;
    Graph3(int vertices){
        this.vertices=vertices;
        this.graph=new ArrayList<>();
        for(int i=0;i<vertices;i++){
            graph.add(new ArrayList<>());
        }
    }
    public void addedge(int src,int des){
        graph.get(src).add(des);
        graph.get(des).add(src);
    }
    public void printlist(){
        for(int i=0;i<graph.size();i++){
            System.out.print("Vertice "+i+" : ");
            for(int j=0;j<graph.get(i).size();j++){
                System.out.print(graph.get(i).get(j)+" ");
            }
            System.out.println();
        }
    }
    public ArrayList<Integer> bfs(int vertices, ArrayList<ArrayList<Integer>> graph) {
    ArrayList<Integer> result = new ArrayList<>();
    boolean[] visited = new boolean[vertices];
    Queue<Integer> q = new LinkedList<>();
    
    q.add(0);
    visited[0] = true;
    
    while (!q.isEmpty()) {
        int current = q.poll();
        result.add(current);

        for (int neighbor : graph.get(current)) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                q.add(neighbor);
            }
        }
    }

    return result;
}

}


public class BFS {
    public static void main(String[] args) {
        int vertices=4;
        Graph3 gh= new Graph3(vertices);
        gh.addedge(3,2);
        gh.addedge(2, 1);
        gh.addedge(3, 1);
        gh.addedge(1, 0);
        gh.printlist();
        System.out.println("BFS traversal : "+gh.bfs(vertices, gh.graph));

    }
    
}
