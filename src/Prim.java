import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Prim {
    public boolean[] marked;
    public Queue<Edge> mst;
    public PriorityQueue<Edge> pq;

    public Prim(EdgeWeightedGraph G){
        marked = new boolean[G.V()];
        mst = new LinkedList<>();
        pq = new PriorityQueue<>();

        visit(G,0);

        while(!pq.isEmpty() && mst.size()<G.V()-1 ){
            Edge e = pq.remove();
            int v = e.either();
            int w = e.other(v);
            if(marked[v] && marked[w] ){
                continue;
            }
            mst.add(e);
            if (!marked[v]){
                visit(G,v);
            }
            if (!marked[w]){
                visit(G,w);
            }

        }


    }

    public void visit(EdgeWeightedGraph G, int vertex){
        marked[vertex] = true;

        for(Edge e : G.adj(vertex)){
            if(!marked[e.other(vertex)]){
                pq.add(e);
            }
        }

    }

    public Iterable<Edge> edges() {
        return mst;
    }

}
