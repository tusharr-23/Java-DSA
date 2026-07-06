package Graph;

import java.util.ArrayList;
import java.util.PriorityQueue;

import Graph.GraphTraversal.Edge;

public class MST {

    static void createGraph(ArrayList<Edge>[] graph) {

        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        //Graph for Prim's Algorithm -- MST
        graph[0].add(new Edge(0, 1, 10));
        graph[0].add(new Edge(0, 2, 15));
        graph[0].add(new Edge(0, 3, 30));

        graph[1].add(new Edge(1, 0, 10));
        graph[1].add(new Edge(1, 3, 40));

        graph[2].add(new Edge(2, 0, 15));
        graph[2].add(new Edge(2, 3, 50));

        graph[3].add(new Edge(3, 1, 40));
        graph[3].add(new Edge(3, 2, 50));
    }

    /*
        Minimum Spanning Tree (MST) -
         A Minimum Spanning Tree (MST) or minimum weight spanning tree is a subset of the edges of a connected,
         edge-weighted undirected graph that connects all the vertices together, without any cycles and with the
         minimum possible total edge weight. 
    */
    //Prim's Algorithm
    /*
        MST(Minimum Spanning Tree) Set

        We make two sets i.e. MST set and not in MST set
        (we make a vis[] to track it i.e. TRUE means vertices is in MST set)
        Initially all the vertices are not in MST set (vis[] for all vertices is FALSE)

        1. We take any of the vertex and place it in MST set, and compare which vertex distance is 
            minimum in non-MST set
        2. We can store min edge (if asked in question) i.e. ArrayList<Edge>mst or simply make a variable
             that stores the cost

        Approach :-
        1. Make a PQ because we have to find min cost/weight vertex at each iteration i.e.
            PQ<vertex, cost> and a vis[] to track our MST set
            a. Initially we can add any vertex and take its weight as 0, here we add 0 vertex --> PQ(0, 0)
        2. Run while loop until our PQ is not empty 
            a. Remove an vertex say curr
            b. check is curr vis or not -- if vis then we don't need to do anything, else
                i. add its cost or store edge (whatever asked in question)
                ii. add its neighbors in PQ
    */
    static class Pair implements Comparable<Pair>{
        int v;
        int cost;

        public Pair(int v, int c) {
            this.v = v;
            this.cost = c;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.cost - p2.cost;
        }
    }
    public static void prims(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int finalCost = 0; //MST cost or total min weight

        pq.add(new Pair(0, 0));

        while(!pq.isEmpty()) {
            Pair curr = pq.remove();
            if(!vis[curr.v]) {
                vis[curr.v] = true;
                finalCost += curr.cost;

                for(int i=0; i<graph[curr.v].size(); i++) {
                    Edge e = graph[curr.v].get(i);
                    pq.add(new Pair(e.dest, e.wt));
                }
            }
        }

        System.out.println("Final(min) cost of MST = " + finalCost);
    }

    public static void main(String[] args) {
        int V = 5;

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V]; //null -> empty arraylist
        createGraph(graph);

        prims(graph);
    }
}