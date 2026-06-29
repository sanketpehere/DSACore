public class DSU {
    int[] parent;
    int[] rank;

    DSU(int n)
    {
        parent = new int[n];
        rank = new int[n];

        for(int i = 0;i < n; i++)
        {
            parent[i] = i;
        }
    }
    int find(int x)
    {
        if(parent[x] != x)
        {
            parent[x] = find(parent[x]);
        }
        return  parent[x];
    }
    boolean union(int a, int b)
    {
        int pa = find(a);
        int pb = find(b);

        if(pa == pb) // belongs to same
        {
            return false;
        }

        if(rank[pa] < rank[pb])
        {
            parent[pa] = pb;
        }
        else if(rank[pb] < rank[pa])
        {
            parent[pb] = pa;
        }
        else {
            parent[pb] = pa;
            rank[pa]++;
        }
        return true;
    }
    public static void main(String[] args) {

        // lets V is the no of vertices
        int V = 23;

        DSU dsu = new DSU(V);

        dsu.find(4);
        dsu.union(3, 4);


    }
}
