import java.util.ArrayList;
import java.util.List;

public class UndirectedGraph {
    public int V;
    public int E;
    public List<Integer>[] adj;

    public UndirectedGraph(int V){
        this.V=V;
        this.E=0;
        adj = new ArrayList[V]; // bu satır sadece arrayi oluşturur

        for(int i = 0 ; i<V ; i++){
            adj[i] = new ArrayList<>(); // bu satır ise arrayin içinde listeler oluşturur  her vertex için bir liste oluşturur
        }
    }

    public void addEdge(int v , int w){
        adj[v].add(w);
        adj[w].add(v);
        E++;
    }


    public int V() { return V; }
    public int E() { return E; }

    public Iterable<Integer> adj(int v){
        return adj[v];
    }

    public int degree(int v){
        return adj[v].size();

    }




}
