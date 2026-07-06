package Graph;

import java.util.ArrayList;

import Graph.GraphTraversal.Edge;

public class GraphClass {

    //Create Graph -- Adjacency List
    static void createGraph(ArrayList<Edge> graph[]) {

        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // graph[0].add(new Edge(0, 1, 1));
        // graph[0].add(new Edge(0, 2, 1));

        // graph[1].add(new Edge(1, 0, 1));
        // graph[1].add(new Edge(1, 3, 1));

        // graph[2].add(new Edge(2, 0, 1));
        // graph[2].add(new Edge(2, 4, 1));

        // graph[3].add(new Edge(3, 1, 1));
        // graph[3].add(new Edge(3, 4, 1));
        // graph[3].add(new Edge(3, 5, 1));

        // graph[4].add(new Edge(4, 2, 1));
        // graph[4].add(new Edge(4, 3, 1));
        // graph[4].add(new Edge(4, 5, 1));

        // graph[5].add(new Edge(5, 3, 1));
        // graph[5].add(new Edge(5, 4, 1));
        // graph[5].add(new Edge(5, 6, 1));

        // graph[6].add(new Edge(6, 5, 1));

        //Graph for to print all paths from src to dest -- Directed Graph
        graph[2].add(new Edge(2, 3, 1));
        graph[3].add(new Edge(3, 1, 1));
        graph[4].add(new Edge(4, 0, 1));
        graph[4].add(new Edge(4, 1, 1));
        graph[5].add(new Edge(5, 0, 1));
        graph[5].add(new Edge(5, 2, 1));
    }


    //Has Path
    /*
        For a given src & dest, tell if a path exists from src to dest
 
          1 --- 3                 src = 0, dest = 5
         /      | \               
        0       |   5 --- 6  
         \      | /   
          2 --- 4 

                Possible paths --
                 i. 0->1->3->5
                 ii. 0->2->4->5
                 iii. 0->1->3->4->5
                 iv. 0->2->4->3->5


            Path kab exists nahi karte jab mere pass disjoint graph hote hai

            Approach -- We use DFS
                        Return true if
                        i. src == dest
                        ii. our neighbor know the dest (dest found)

            Time Complexity = O(V+E) 
    */
    public static boolean hasPath(ArrayList<Edge>[] graph, int src, int dest, boolean vis[]) {
        if(src == dest) {
            return true;
        }
        vis[src] = true;
        for(int i=0; i<graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            if(!vis[e.dest] && hasPath(graph, e.dest, dest, vis)) {  //e.dest = neighbor
                return true;
            }
        }

        return false;
    }

    //All paths from Source to Target - Directed Graph
    /*
        Why we don't take undirected graph -- Because in undirected graph there exists a path for every src to dest
        (undirected graph k andar har src se har dest ka rasta exists karta hai agar beech ma edges ka connection hai to)
        But in directed graph this is not mandatory

        Approach -
         1. Perform DFS
         2. if src is equal to dest -- print path, else traverse on neighbors and add src in our path
         3. Backtrack -- remove last added node

        Time Complexity -- O(V^V) (exponential) -- Because in recursion ham src se dest k sare possible path dekh rahe hai
        Worst case -- agar kisi node se v edges niklete hai jo sare vertex par jati hai
    */
    public static void printAllPath(ArrayList<Edge>[] graph, int src, int dest, String path) {
        if(src == dest) {
            System.out.println(path+dest);
            return;
        }
        for(int i=0; i<graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            printAllPath(graph, e.dest, dest, path+src);
        }
    }

    public static void main(String[] args) {
        // int V = 7;
        int V = 6;

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V]; //null -> empty arraylist
        createGraph(graph);
        
        // boolean vis[] = new boolean[graph.length];
        // System.out.println(hasPath(graph, 0, 5, vis));

        printAllPath(graph, 5, 1, "");
    }
}