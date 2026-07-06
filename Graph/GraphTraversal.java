package Graph;

import java.util.*;

public class GraphTraversal {

    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    //Create Graph -- Adjacency List
    static void createGraph(ArrayList<Edge> graph[]) {

        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        //0 vertex
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        //1 vertex
        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        //2 vertex
        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        //3 vertex
        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        //4 vertex
        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        //5 vertex
        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        //6 vertex
        graph[6].add(new Edge(6, 5, 1));
    }    

    //Graph Traversal
    /*
        In a graph :- we usually start trversal from a src (starting point), in tree we have a fix node called root
        but in graph we don't have any fix starting point, so we take any node as our starting point
        We have many ways to treverse a Graph, but we talk about two fix methods i.e. BFS and DFS
    */

    //Breadth First Search (BFS)
    /*
        BFS -- Go to immediate neighbors first
                (Very similiar to Level order traversal)

          1 --- 3
         /      | \    
        0       |   5 --- 6         BFS of this GRAPH -- 0 1 2 3 5 6
         \      | /   
          2 --- 4 

                Make a Queue and a boolean array -- we called it visited
                    i. If visited is false -- then we don't travel that particular node till now
                    ii. If true -- then we travel that node
                    **LOGIC behind to take this visited array -- Beacuse graph have cycles (If we don't take it 
                        then one node may print multiple times -- Each node is visited once)

                 1. Initially add our src
                 2. Loop on queue
                 3. Remove from queue and check is that node visited or not
                    a. If not visited -- mark TRUE, print node and push all immediate neighbors of it
                    b. If visited -- skip
                       (we only print nodes that are not visited)      
                       
                Time Complexity = O(n), where n is the number of nodes present in graph  
                                  O(V+E) -- in this type of implementation of graph (i.e. Adjacency List) 
                                            (because we traverse all vertices and edges at least once)  
                                  O(V*V) -- in Adjacency Matrix  
    */
    public static void bfs(ArrayList<Edge>[] graph) {
        Queue<Integer> q = new LinkedList<>();
        boolean vis[] = new boolean[graph.length];

        // q.add(graph[0].get(0).src);
        q.add(0);  //source = 0

        while(!q.isEmpty()) {
            int curr = q.remove();

            if(!vis[curr]) { //visit curr
                System.out.print(curr + " ");  //print node
                vis[curr] = true;  //mark TRUE
                for(int i=0; i<graph[curr].size(); i++) {  //push all immediate neighbors
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }

    /*
        BFS is divided into bfs() and bfsUtil(), ensuring correct traversal of 
        disconnected graphs (multiple components) and better code clarity.
    */

    // public static void bfs(ArrayList<Edge>[] graph) {
    //     boolean vis[] = new boolean[graph.length];

    //     for(int i=0; i<graph.length; i++) {
    //         if(!vis[i]) {
    //             bfsUtil(graph, vis);
    //         }
    //     }
    // }
    // public static void bfsUtil(ArrayList<Edge>[] graph, boolean vis[]) {
    //     Queue<Integer> q = new LinkedList<>();
    //     q.add(0);

    //     while(!q.isEmpty()) {
    //         int curr = q.remove();

    //         if(!vis[curr]) {
    //             System.out.print(curr + " ");
    //             vis[curr] = true;

    //             for(int i=0; i<graph[curr].size(); i++) {
    //                 Edge e = graph[curr].get(i);
    //                 q.add(e.dest);
    //             }
    //         }
    //     }
    // }


    

    //Depth First Search (DFS)
    /*
        DFS -- Keep going to the 1st neighbor

          1 --- 3
         /      | \    
        0       |   5 --- 6         DFS of this GRAPH -- 0 1 3 4 2 5 6
         \      | /   
          2 --- 4 

                We implement DFS in the form of recursive function (implicit stack) Or we use a stack.
                Make a boolean array to track our nodes (visited or not)

                 1. Start from any src
                 2. Print, mark visit to our curr node
                 3. Visit all neighbor if they are unvisited -- call dfs for neighbors

                Time Complexity = O(V+E) 
    */
    public static void dfs(ArrayList<Edge>[] graph, int curr, boolean vis[]) {
        //visit curr
        System.out.print(curr + " ");
        vis[curr] = true;
        for(int i=0; i<graph[curr].size(); i++) {  //visit all neighbor 
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]) {
                dfs(graph, e.dest, vis);  //call if they are unvisited
            }
        }
    }

    /*
        DFS is divided into dfs() and dfsUtil() to separate graph traversal control from 
        recursive DFS logic, ensuring correct traversal of disconnected graphs (multiple 
        components) and better code clarity.
    */

    public static void dfs(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];

        for(int i=0; i<graph.length; i++) {
            if(!vis[i]) {
                dfsUtil(graph, i, vis);
            }
        }
    }
    public static void dfsUtil(ArrayList<Edge>[] graph, int curr, boolean vis[]) {
        System.out.print(curr + " ");
        vis[curr] = true;

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]) {
                dfsUtil(graph, e.dest, vis);
            }
        }
    }
    

    public static void main(String[] args) {

    }
}