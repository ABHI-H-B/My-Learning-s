import java.util.ArrayList;
class Graph4{
    int vertices;
    ArrayList<ArrayList<Integer>> graph;
    Graph4(int vertices){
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
    public ArrayList<Integer> dfs(int vertices, ArrayList<ArrayList<Integer>> graph) {
        boolean visited[] = new boolean[vertices];
        ArrayList<Integer> ls = new ArrayList<>();

        dfs2(0, visited, graph, ls);
        return ls;
    }

    public void dfs2(int node, boolean visited[], ArrayList<ArrayList<Integer>> graph, ArrayList<Integer> ls) {
        visited[node] = true;
        ls.add(node);
        for (int current : graph.get(node)) {
            if (!visited[current]) {
                dfs2(current, visited, graph, ls);
            }
        }
    }
}
public class DFS {
    public static void main(String[] args) {
        int vertices=4;
        Graph4 gh=new Graph4(4);
        gh.addedge(3,2);
        gh.addedge(2, 1);
        gh.addedge(3, 1);
        gh.addedge(0, 1);
        gh.printlist();
        System.out.print("DFS traversal:"+gh.dfs(vertices,gh.graph));
    }
}
