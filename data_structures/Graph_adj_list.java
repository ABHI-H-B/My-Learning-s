import java.util.ArrayList;
class Graph2{
    int vertices;
    ArrayList<ArrayList<Integer>> graph;
    Graph2(int vertices){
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
}


public class Graph_adj_list {
    public static void main(String[] args) {
        Graph2 gh= new Graph2(4);
        gh.addedge(3,2);
        gh.addedge(2, 1);
        gh.addedge(1, 0);
        gh.printlist();

    }
    
}
