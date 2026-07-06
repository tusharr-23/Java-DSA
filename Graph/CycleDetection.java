package Graph;

import java.util.*;

//import Edge class from Graph Traversal file
import Graph.GraphTraversal.Edge;

public class CycleDetection {

    //Cycle Detection
    /*
        For a node we have three cases
            case 1: neighbor is visited but that is not parent -- cycle exists return true
                    **parent -- jiske through ham curr par aate hai bo parent ban jata hai
            case 2: neighbor is visited and also parent -- Not mandatory that cycle exists - continue (cycle may or
                            may not be exists)
            case 3: neighbor is not visited -- normal DFS call(visit) - If upper functions ma cycle exists karti
                            hai to return true. (Do visit and check for next node -- call func)
                            
            why we use loop in detect cycle func --

             lets suppose there exists multiple components for a graph -- so we have to check for each components
                will cycle exists or not  -- if all components return false then we return false otherwise either any
                one component return true then cycle exists and we return true form the function 
               
                Graph:-     1           4
                           / \        /   \
                          2   3      5 --- 6

                          This graph have multiple components, if we don't use loop then first component return false
                          and we return false from the function, but in this graph cycle exists, so that is why
                          we use loop
    */
    public static boolean detectCycle(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        for(int i=0; i<graph.length; i++) {
            if(!vis[i]) {
                if(detectCycleUtil(graph, vis, i, -1)) {
                    return true;    //cycle exists in one of the parts    
                }
            }
        }

        return false;
    }
    public static boolean detectCycleUtil(ArrayList<Edge>[] graph, boolean vis[], int curr, int par) {
        vis[curr] = true;

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            //case 3
            if(!vis[e.dest]) {
                if(detectCycleUtil(graph, vis, e.dest, curr)) {
                    return true;
                }
            }
            //case 1
            else if(vis[e.dest] && e.dest != par) {
                return true;
            }
            //case 2 -> do nothing -> continue
        }

        return false;
    }

    //Cycle Detection in Directed Graph
    /*
        Using DFS
        Why undirected DFS approach FAILS ?
            parent with DFS fail because mere kuch neighbors hoge jo visited hoge par mere parent nahi hoge
            -so here we don't use parent dfs technique 

        Approach - Perform normal DFS + Stack -> recursion stack(explicit) --> It is explicit but we use nodes that
                   can be used at a time of recursion. Type - boolean (works as visited). It is used to track
                   currently which nodes is in the memory stack (This is not an actual stack)

                   1. make vis[curr] -> true, as well as stack[curr] -> true
                   2. loop on all neighbor
                      a. stack[neighbor] = true -> cycle exists return true
                      b. if not vis[neighbor] -> do recursive call for next nodes (& return what will come from here)
                      c. make stack[curr] = false -> backtrack
                   3. If cycle is not exist return false at end

        Time Complexity -- O(V+E) (Perform DFS with modifications)
        Space Complexity -- O(V) (i.e. using vis array - O(V) + stack array - O(V))
    */
    //3 k liye call he nahi lagegi --> stack ma bhi nahi hai aur vis bhii hai 
    public static boolean isCycle(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];

        for(int i=0; i<graph.length; i++) {
            if(!vis[i]) {
                if(isCycleUtil(graph, i, vis, stack)) {
                    return true;
                }
            }
        }

        return false;
    }
    public static boolean isCycleUtil(ArrayList<Edge>[] graph, int curr, boolean vis[], boolean stack[]) {
        vis[curr] = true;
        stack[curr] = true;

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if(stack[e.dest]) return true;

            if(!vis[e.dest] && isCycleUtil(graph, e.dest, vis, stack)) {
                return true;
            }
        }
        stack[curr] = false;

        return false;
    }


    public static void main(String[] args) {

    }
}