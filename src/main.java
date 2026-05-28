import java.util.List;

public class main {
    public static void main(String[] args) {

        EdgeWeightedGraph G = new EdgeWeightedGraph(10);


        G.addEdge(new Edge(0,1,5));
        G.addEdge(new Edge(0,2,6));
        G.addEdge(new Edge(0,6,3));
        G.addEdge(new Edge(0,5,8));
        G.addEdge(new Edge(3,5,2));
        G.addEdge(new Edge(3,4,9));
        G.addEdge(new Edge(4,5,11));
        G.addEdge(new Edge(6,4,10));

        for(Edge e : G.edges()){
            System.out.println(e.weight);
        }


        for(int v = 0; v < G.V(); v++){

            System.out.print(v + " -> ");

            for(Edge e : G.adj(v)){

                int other = e.other(v);

                System.out.print(
                        "(" + other +
                                ", weight=" + e.weight() + ") "
                );
            }

            System.out.println();
        }

        Prim prim = new Prim(G);

        System.out.println("Prim MST edges:");

        for (Edge e : prim.edges()) {
            int v = e.either();
            int w = e.other(v);

            System.out.println(v + " - " + w + " weight: " + e.weight());
        }












    }
}
