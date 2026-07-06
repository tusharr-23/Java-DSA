package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

import Graph.GraphTraversal.Edge;



public class TopologicalSort {

    //Create Graph -- Adjacency List
    static void createGraph(ArrayList<Edge> graph[]) {

        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        //Graph for Topologial Sorting
        graph[2].add(new Edge(2, 3, 1));
        graph[3].add(new Edge(3, 1, 1));
        graph[4].add(new Edge(4, 0, 1));
        graph[4].add(new Edge(4, 1, 1));
        graph[5].add(new Edge(5, 0, 1));
        graph[5].add(new Edge(5, 2, 1));
    }


    //Topological Sorting
    /*
        bo kaam jiski kisi aur kaam par dependency hai bo pahale hona chahiye uske baad baki k kaam

        Approach -- We use dfs but add actual stack in it
                    stack is used to track what comes first (want to print who is less dependency)
                    1. visit the curr node
                    2. call for its neighbor (visit neighbor) that is unvisited
                    3. add curr in the stack
                    4. when we remove elements from stack that is our TOPOLOGICAL SORTING ORDER
        
        Time Complexity -- O(V+E) (simply perform DFS)
        Space Complexity -- O(V) (to track my visited and to store my order)
    */
    public static void topologialSorting(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        Stack<Integer> s = new Stack<>();

        for(int i=0; i<graph.length; i++) {
            if(!vis[i]) {
                topologialSortingUtil(graph, i, vis, s);  //modified dfs
            }
        }

        while(!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
    }
    public static void topologialSortingUtil(ArrayList<Edge>[] graph, int curr, boolean vis[], Stack<Integer> s) {
        vis[curr] = true;

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]) {
                topologialSortingUtil(graph, e.dest, vis, s);
            }
        }
        s.push(curr);
    }

    //Topological Sort using BFS - Kahn's Algorithm
    // ****Indegree and Outdegree Concept****
    /*
        Kahn's Algorithm based on in-degree and out-degree
        For a node there are some incoming edges and some outgoing edges, so for a node
        in-degree : incoming edges
        out-degree : outgoing edges
        FACT: A DAG (Directed Acyclic Graph) has at least one vertex with in-degree 0 and one vertex with out-degree 0.
        If we find longest path in DAG i.e. starting from (u) and end at (v) then :-
         u have in-degree 0 and v have out-degree 0
        Here our approach is based on in-degree
        Topological Sort work on dependency
         which node have in-degree 0 that node doesn't have any dependency
         1. Calculate in-degree for every node -- store them in array
         2. We do BFS and add nodes in our queue which have in-degree 0
         3. Remove nodes from queue and Update neighbor - make neighbor in-degree-- and check if there 
            is neighbor whose in-degree is 0
    */
    public static void calcIndeg(ArrayList<Edge>[] graph, int indeg[]) {
        for(int i=0; i<graph.length; i++) {
            for(int j=0; j<graph[i].size(); j++) {
                Edge e = graph[i].get(j);
                indeg[e.dest]++;
            }
        }
    } 
    public static void topSort(ArrayList<Edge>[] graph) {
        int indeg[] = new int[graph.length];
        Queue<Integer> q = new LinkedList<>();
        calcIndeg(graph, indeg);

        for(int i=0; i<indeg.length; i++) {
            if(indeg[i] == 0) {
                q.add(i);
            }
        }
        //BFS
        while(!q.isEmpty()) {
            int curr = q.remove();
            System.out.print(curr + " "); //topological sort print
            
            for(int i=0; i<graph[curr].size(); i++) {
                Edge e = graph[curr].get(i);
                indeg[e.dest]--;
                if(indeg[e.dest] == 0) {
                    q.add(e.dest);
                }
            }
        }
    }


    public static void main(String[] args) {
        int V = 6;

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V]; //null -> empty arraylist
        createGraph(graph);

        topSort(graph);
        System.out.println();
        topologialSorting(graph);
    }
}