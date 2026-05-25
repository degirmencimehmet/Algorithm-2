public class DFS {
    public boolean[] marked;
    public int count;

    public DFS(UndirectedGraph G , int s){
        marked = new boolean[G.V()];
        dfs(G,s);
    }


    public void dfs(UndirectedGraph G, int v){
        marked[v] = true;
        count++;
        for(int i : G.adj[v]){
            if(!marked[i]){
                dfs(G,i);
            }
        }
    }

    public boolean marked(int v){
        return marked[v];

    }

    public int getCount(int v){
        return count;
    }



}
