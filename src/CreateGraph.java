import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CreateGraph {
    public static ArrayList<ArrayList<Integer>> createGraph(int[][] edges, int n)
    {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < n; i++)
        {
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges)
        {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u); // since undirected
        }

        return graph;
    }
    public static void bfs(ArrayList<ArrayList<Integer>> graph, int start)
    {
        int n = graph.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        // visited start
        visited[start] = true;
        q.offer(start);

        int level = 0;
        while(!q.isEmpty())
        {
            int size = q.size();

            System.out.println("Level " + level);
            for(int i = 0; i < size; i++)
            {
                int curr = q.poll();

                System.out.print(curr + " ");

                for(int nbr : graph.get(curr))
                {
                    if(!visited[nbr])
                    {
                        visited[nbr] = true;
                        q.offer(nbr);
                    }
                }
            }
            System.out.println();
            level++;
        }
    }
    public static  void dfs(ArrayList<ArrayList<Integer>> graph, int node, boolean[] visited)
    {
        if(!visited[node])
        {
            visited[node] = true;
        }
        System.out.print(node + " ");
        for(int nbr : graph.get(node))
        {
            if(!visited[nbr])
            {
                dfs(graph, nbr, visited);
            }
        }
    }
    public static void main(String[] args)
    {
        // edges given
        int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {0, 3}};
        // say n is no of vertices
        int n = 4;

        ArrayList<ArrayList<Integer>> graph = createGraph(edges, n);
        // run dfs on this
        System.out.println("DFS");
        boolean[] visited = new boolean[n];
        for(int i = 0; i < n; i++)
        {
            if(!visited[i])
            {                           // ensure that every vertex is visited
                                        // in case of disconnected graph
                dfs(graph, i, visited);
            }
        }
        System.out.println();
        System.out.println("BFS: ");
        bfs(graph, 0);
    }
}
