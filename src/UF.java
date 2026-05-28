public class UF {

    private int[] id;
    private int[] size;

    public UF(int N) {

        id = new int[N];
        size = new int[N];

        for (int i = 0; i < N; i++) {
            id[i] = i;
            size[i] = 1;
        }
    }

    // root bulma + path compression
    private int root(int i) {

        while (i != id[i]) {

            // path compression
            id[i] = id[id[i]];

            i = id[i];
        }

        return i;
    }

    // aynı component içinde mi?
    public boolean connected(int p, int q) {
        return root(p) == root(q);
    }

    // union operation
    public void union(int p, int q) {

        int rootP = root(p);
        int rootQ = root(q);

        // zaten bağlıysa
        if (rootP == rootQ) {
            return;
        }

        // küçük ağacı büyük ağaca bağla
        if (size[rootP] < size[rootQ]) {

            id[rootP] = rootQ;
            size[rootQ] += size[rootP];

        } else {

            id[rootQ] = rootP;
            size[rootP] += size[rootQ];
        }
    }
}