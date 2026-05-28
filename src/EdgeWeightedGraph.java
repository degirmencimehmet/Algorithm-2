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

        adj[v].add(e);  //  burada edgein kendisini ekliyoruz
        adj[w].add(e);
        E++;
    }

    public Iterable<Edge> edges() {
        List<Edge> list = new ArrayList<>();
        for (int v = 0; v < V; v++) {
            int selfLoops = 0;
            for (Edge e : adj(v)) {
                if (e.other(v) > v) {
                    // Sadece v < w olan edge'leri al — çift saymayı önler
                    list.add(e);
                } else if (e.other(v) == v) {
                    // Self-loop: sadece bir kez ekle
                    if (selfLoops % 2 == 0) list.add(e);
                    selfLoops++;
                }
            }
        }
        return list;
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
