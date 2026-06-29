import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class PrimsAlgo {
    static class Pair
    {
        int nbrNode;
        int wt;

        Pair(int nbrNode, int wt)
        {
            this.nbrNode = nbrNode;
            this.wt = wt;
        }
    }
    public static List<Pair>[] createGraph(int[][] edges, int n)
    {
        List<Pair>[] graph = new ArrayList[n];

        for(int i = 0;i < n; i++)
        {
            graph[i] = new ArrayList<>();
        }

        for(int[] edge : edges)
        {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            graph[u].add(new Pair(v, wt));
            graph[v].add(new Pair(u, wt));
        }
        return graph;
    }

    static class Node
    {
        int node;
        int parent;
        int wt;

        Node(int node, int parent, int wt)
        {
            this.node = node;
            this.parent = parent;
            this.wt = wt;
        }
    }
    public static int primsAlgo(List<Pair>[] graph, int n)
    {
        int mstCost = 0;
        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.wt -  b.wt);
        boolean[] visited = new boolean[n];

        // starting from vertex 0;

        pq.offer(new Node(0, -1, 0)); // since 0 doesn't have parent

        while(!pq.isEmpty())
        {
            Node curr = pq.poll();

            int node = curr.node;
            int wt = curr.wt;

            if(visited[node]) continue;

            visited[node] = true;
            mstCost += wt;

            if(curr.parent != -1)
            {
                // this is the  starting point, that's why the parent is -1
                // hence when the parent is not -1, we will print that only edges
                System.out.println(curr.parent + " -> " + node + " : " + curr.wt);
            }
            for(Pair nbr : graph[node])
            {
                if(!visited[nbr.nbrNode])
                {
                    pq.offer(new Node(nbr.nbrNode, node, nbr.wt));
                }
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

        int V = 5;

        List<Pair>[] graph = new ArrayList[V];

        graph = createGraph(edges, V);

        System.out.println(primsAlgo(graph, V));
    }
}
