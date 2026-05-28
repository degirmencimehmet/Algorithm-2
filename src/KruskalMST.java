import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class KruskalMST {
    public Queue<Edge> mst = new LinkedList<>();

    public KruskalMST(EdgeWeightedGraph G) {
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        for (Edge e : G.edges()){
            pq.add(e);
        }

        UF uf = new UF(G.V());

        while(!pq.isEmpty() && mst.size()<G.V()-1){
            Edge e = pq.remove();
            int v = e.either();
            int w = e.other(v);

            if (!uf.connected(v,w)){
                uf.union(v,w);
                mst.add(e);

            }


        }

    }
    public Iterable<Edge> edges(){
        return mst;
    }

}
