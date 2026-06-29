import java.util.Arrays;

public class BellmonFordAlgo {

    public static void bellmonFordAlgo(int[][] edges, int V, int source)
    {
        int[] distance = new int[V];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[source] = 0;

        //iterave over all edges v - 1 time
        for(int i = 1; i <= V - 1; i++)
        {
            // relax each edge
            for(int[] edge : edges)
            {
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                if(distance[u] != Integer.MAX_VALUE && distance[u] + wt < distance[v])
                {
                    distance[v] = distance[u] + wt;
                }
            }
        }

        // do one iteration to check whether negative weight cycle exist or not
        for(int[] edge : edges)
        {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            if(distance[u] != Integer.MAX_VALUE && distance[u] + wt < distance[v])
            {
                System.out.println("Negative weight cycle exists.");
                return;
            }
        }

        for(int i = 0; i < V; i++)
        {
            System.out.println(source + " -> " + i + " : " + distance[i]);
        }

    }
    public static void main(String[] args) {
//        int[][] edges = {
//                {0,1,4},
//                {0,2,5},
//                {1,2,-2},
//                {2,3,3}
//        };

        // graph with negative weight cycle
        int[][] edges = {
                {0,1,4},
                {0,2,5},
                {1,2,-2},
                {2,3,3},
                {3,1,-6}
        };
        int v = 4;
        bellmonFordAlgo(edges, v, 0);
    }
}
