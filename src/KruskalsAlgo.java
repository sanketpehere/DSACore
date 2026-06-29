import java.util.ArrayList;
import java.util.List;

public class KruskalsAlgo {
    static class DSU
    {
        int[] parent;
        int[] rank;

        DSU(int n)
        {
            parent = new int[n];
            rank = new int[n];

            for(int i = 0; i < n; i++)
            {
                parent[i] = i;
            }
        }

        public int find(int x)
        {
            if(x != parent[x])
            {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        public boolean union(int a, int b)
        {
            int pa = find(a);
            int pb = find(b);

            if(pa == pb) return false;

            if(rank[pa] < rank[pb])
            {
                parent[pa] = pb;
            }
            else if(rank[pb] < rank[pa])
            {
                parent[pb] = pa;
            }
            else
            {
                parent[pb] = pa;
                rank[pa]++;
            }
            return true;
        }
    }
    static class Edge
    {
        int u, v, wt;

        Edge(int u, int v, int wt)
        {
            this.u = u;
            this.v = v;
            this.wt = wt;
        }
    }
    public static int mst(int[][] edges, int n)
    {
        DSU dsu = new DSU(n);

        List<Edge> allEdges = new ArrayList<>();

        for(int[] edge : edges)
        {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            allEdges.add(new Edge(u, v, wt));
        }

        allEdges.sort((a, b) -> a.wt - b.wt);

        int mstCost = 0;

        for(Edge e: allEdges)
        {
            int u = e.u;
            int v = e.v;
            int wt = e.wt;

            if(dsu.union(u, v))
            {
                mstCost += wt;
            }
        }
        return mstCost;
    }
    public static void main(String[] args) {
        int[][] edges = {
                {0,1,4},
                {0,2,1},
                {0,3,2},
                {1,4,5},
                {2,3,1},
                {3,4,8},
                {2,4,3}
        };

        int v = 5;
        System.out.println(mst(edges, v));
    }
}
