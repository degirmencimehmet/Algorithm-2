public class Edge implements Comparable<Edge>{  // edge classında vertex1 vertex2 (v , w) ve en son olarak da weight
    public int v , w ;
    public double weight ;

    public Edge(int v, int w, double weight){
        this.weight=weight;
        this.w=w;
        this.v=v;
    }

    public double weight(){return weight;}

    public int either(){ return v ;}

    public int other(int vertex){
        if(vertex == v){ return w;}
        else { return v;}
    }
    public int compareTo(Edge that){
        return Double.compare(this.weight, that.weight);

        /*
                  if (this.weight < that.weight) return -1;
                  else if (this.weight > that.weight) return +1;
                  else return 0;
        */
    }




}
