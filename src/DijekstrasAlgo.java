import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class DijekstrasAlgo {
    public static void shortestDistances(List<int[]>[] graph,int source)
    {
        int n = graph.length; // no of vertices
        // storing node and distance
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        // sorting based on the distance that i will be storing at first index

        int distance[] = new int[n];
        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[source] = 0;
        pq.offer(new int[]{source, 0});

        while(!pq.isEmpty())
        {
            int[] curr = pq.poll();
            int u = curr[0];
            int d = curr[1];

            if(distance[u] < d)
            {
                continue;
            }

            for(int[] edge : graph[u])
            {
                int v = edge[0];
                int wt = edge[1];

                if(d+ wt < distance[v])
                {
                    distance[v] = d + wt;
                    pq.offer(new int[]{v, distance[v]});
                }
            }
        }
        for(int i = 0; i < n; i++)
        {
            System.out.println(source + " -> " + i + " : " + distance[i]);
        }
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

        int n = 5;

        List<int[]>[] graph = new ArrayList[n];

        for(int i = 0; i < n; i++)
        {
            graph[i] = new ArrayList<>();
        }

        for(int[] edge : edges)
        {
            int from = edge[0];
            int to = edge[1];
            int wt = edge[2];

            graph[from].add(new int[]{to, wt});
            graph[to].add(new int[]{from, wt});
        }
        shortestDistances(graph, 2);
    }
}
