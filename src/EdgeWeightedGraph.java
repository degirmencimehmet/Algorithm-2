import java.util.ArrayList;
import java.util.List;

public class EdgeWeightedGraph {
    public int V;
    public int E;
    public List<Edge>[] adj;

    public EdgeWeightedGraph(int V){
        this.V=V;
        this.E=0;
        adj = new ArrayList[V]; // bu satır sadece arrayi oluşturur

        for(int i = 0 ; i<V ; i++){
            adj[i] = new ArrayList<>(); // bu satır ise arrayin içinde listeler oluşturur  her vertex için bir liste oluşturur
        }
    }

    public void addEdge(Edge e){
        int v = e.either();
        int w = e.other(v);

        adj[v].add(e);
        adj[w].add(e);
        E++;
    }


    public int V() { return V; }
    public int E() { return E; }

    public Iterable<Edge> adj(int v){
        return adj[v];
    }

    public int degree(int v){
        return adj[v].size();

    }




}
