package Graph;

import java.util.ArrayList;
import java.util.PriorityQueue;

import Graph.GraphTraversal.Edge;

public class ShortestPathAlgo {

    //Create Graph -- Adjacency List
    static void createGraph(ArrayList<Edge> graph[]) {

        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        //Graph for Dijstra's Algorithm
        // graph[0].add(new Edge(0, 1, 2));
        // graph[0].add(new Edge(0, 2, 4));

        // graph[1].add(new Edge(1, 3, 7));
        // graph[1].add(new Edge(1, 2, 1));

        // graph[2].add(new Edge(2, 4, 3));

        // graph[3].add(new Edge(3, 5, 1));

        // graph[4].add(new Edge(4, 3, 2));
        // graph[4].add(new Edge(4, 5, 5));


        //Graph for Bellman Ford Algorithm
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 2, -4));

        graph[2].add(new Edge(2, 3, 2));

        graph[3].add(new Edge(3, 4, 4));

        graph[4].add(new Edge(4, 1, -1));
    }

    //Edges[]
    static void createGraph(ArrayList<Edge> graph) {
        graph.add(new Edge(0, 1, 2));
        graph.add(new Edge(0, 2, 4));
        graph.add(new Edge(1, 2, -4));
        graph.add(new Edge(2, 3, 2));
        graph.add(new Edge(3, 4, 4));
        graph.add(new Edge(4, 1, -1));
    }

    //Dijkstra's Algorithm
    /*
        Shortest paths from the source to all vertices (weighted graph)

        If we are unable to go directly from src to a vertex then we assume its weight as infinite
        Approach - 
        1. Do BFS (assume that distance from all the vertex to src is infinite)
        2. Traverse neighbors and update distance with their weight 
            Execute that node which is not visited and have shortest distance --
            if dist[u] + wt(u,v) < dist(v) then, dist[v] = dist[u] + dist(u, v)

        1. initialize distance
        2. Create a pair class of node, dist
        3. Create PQ and store pair (because mujhe hamesa shortest distance bahar nikalna hai) -- 
            short on the basis of dist
        4. Do BFS while our PQ is not empty 
           a. curr -> visit
           b. for neighbors check if dist[u] + wt(u,v) < dist(v), do (update) dist[v] = dist[u] + dist(u, v)

        Time Complexity = O(V + ElogV) -- V for visit neighbors and ElogV for sorting pair using PQ
            If we don't use PQ then our TC will go upto O(V*V)
    */
    static class Pair implements Comparable<Pair> {
        int n;
        int path;

        public Pair(int n, int path) {
            this.n = n;
            this.path = path;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.path - p2.path; //path based sorting for my pairs
        }
    }
    public static void dijkstra(ArrayList<Edge>[] graph, int src) {
        int dist[] = new int[graph.length]; //dist[i] -> src to i
        for(int i=0; i<graph.length; i++) {
            if(i != src) { // i == src then src se src tak ka dist to zero hota hai
                dist[i] = Integer.MAX_VALUE; //infinity
            }
        }

        boolean vis[] = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(src, 0));

        while(!pq.isEmpty()) {
            Pair curr = pq.remove();
            if(!vis[curr.n]) {
                vis[curr.n] = true;
                //neighbors
                for(int i=0; i<graph[curr.n].size(); i++) {
                    Edge e = graph[curr.n].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    
                    if(dist[u]+wt < dist[v]) { //update distance of src to v;
                        dist[v] = dist[u] + wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }

        //print all source to vertices shortest dist
        for(int i=0; i<dist.length; i++) {
            System.out.print(dist[i] + " ");
        }
    }



    //Bellman Ford Algorithm
    /*
        If weight is negative then DIJKSTRA don't take gurantee that answer is correct or not
        (So when we have graphs in which negative weight may occur where we don't use DIJKSTRA ALGORITHM)
        So here we use Bellman Form Algorithm -- 
        Shortest paths from the source to all vertices (negative edges)
        Dijkstra is Greedy Based and 
        Bellman Ford is DP Based

        Perform this operation V-1 times
        for all edges (u,v)  ---- these steps is also called relaxation step
        if dist[u]+wt(u,v) < dist[v] 
           dist[v] = dist[u]+wt(u,v)

        Note :- Doesn't work for Negative Weight Cycles 
                (shortest path is never exists in this case)

        Time Complexity -- O(V*E)
    */
    public static void bellmanFord(ArrayList<Edge>[] graph, int src) {
        int dist[] = new int[graph.length];
        for(int i=0; i<dist.length; i++) {
            if(i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }
        int V = graph.length;
        //Total - O(V*E)
        //First loop - O(v)
        for(int i=0; i<V-1; i++) {
            //edges - O(E) (second and third loops)
            for(int j=0; j<graph.length; j++) {
                for(int k=0; k<graph[j].size(); k++) {
                    Edge e = graph[j].get(k);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    //relaxation
                    if(dist[u] != Integer.MAX_VALUE && dist[u]+wt < dist[v]) {
                    /*  we put first condn because if we add any value in infinity it give -ve value, that is always
                          satisfy our if condn and update our dist[v] -- that is wrong  */
                        dist[v] = dist[u]+wt;
                    }
                }
            }
        }

        //print
        for(int i=0; i<dist.length; i++) {
            System.out.print(dist[i] + " ");
        }
    }

    //Updated for our new graph -- same TC
    public static void bellmanFord(ArrayList<Edge> graph, int src, int V) {
        int dist[] = new int[V];
        for(int i=0; i<dist.length; i++) {
            if(i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }
        for(int i=0; i<V-1; i++) {
            for(int j=0; j<graph.size(); j++) {
                Edge e = graph.get(j);
                int u = e.src;
                int v = e.dest;
                int wt = e.wt;
                //relaxation
                if(dist[u] != Integer.MAX_VALUE && dist[u]+wt < dist[v]) {
                    dist[v] = dist[u]+wt;
                }
            }
        }

        //print
        for(int i=0; i<dist.length; i++) {
            System.out.print(dist[i] + " ");
        }
    }


    public static void main(String[] args) {
        // int V = 6;
        int V = 5;

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V]; //null -> empty arraylist
        createGraph(graph);

        // dijkstra(graph, 0);

        bellmanFord(graph, 0);

        //Edge graph for Update Bellman Ford  -- stores only edges
        ArrayList<Edge> edges = new ArrayList<>();
        createGraph(edges);
        System.out.println();
        bellmanFord(edges, 0, V);
    }
}