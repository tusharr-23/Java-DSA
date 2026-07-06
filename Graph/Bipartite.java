package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

import Graph.GraphTraversal.Edge;

public class Bipartite {

        static void createGraph(ArrayList<Edge>[] graph) {

            for(int i=0; i<graph.length; i++) {
                graph[i] = new ArrayList<>();
            }

            graph[0].add(new Edge(0, 1, 1));
            graph[0].add(new Edge(0, 2, 1));

            graph[1].add(new Edge(1, 0, 1));
            graph[1].add(new Edge(1, 3, 1));

            graph[2].add(new Edge(2, 0, 1));
            graph[2].add(new Edge(2, 3, 1));
            // graph[2].add(new Edge(2, 4, 1));

            graph[3].add(new Edge(3, 1, 1));
            graph[3].add(new Edge(3, 2, 1));
            // graph[3].add(new Edge(3, 4, 1));

            // graph[4].add(new Edge(4, 2, 1));
            // graph[4].add(new Edge(4, 3, 1));
        }

    //Bipartite Graph
    /*
        If we break this word then BI -- two and PARTITE -- parts/partition (Both directed and indireced)
        Bipartite Graph are the graphs which can be divided into two parts such that graph k andar ma kisi bhi edge ko
        le lu jo node(u) se lekar node(v) tak ja raha hai, ma apne graph ko iss tarah divide kar lu jo u wale node
        first part ma aa jayge aur v wale node second part ma aa jayge -- in simple words we can divide our graph in 
        two sets. Koi bhi edge agar do nodes ko connect kar raha hai to bo dono nodes same set kai andar nhi aani chaheye


        We perform BFS and colouring each node (initially all nodes doesn't have any colour)
            a. -1 = Colour is not assigned till now
            b. 0 = Yellow color (Node is in a set1)
            c. 1 = Blue colour (Node is in a set2)

        We make a colour array -- which stores colour for each vertices

        Conditions :-
         i. if a node have a colour then three cases arises 
            a. neighbors also have same colour -- Not a Bipartite Graph (return false)
            b. neighbors have colour but different -- May be Bipartite or may be not -- continue (do nothing)
            c. neighbors doesn't have any colour -- assign opposite colour and push in queue

        Time Complexity -- O(V+E) (Perform BFS with modifications)
        Space Complexity -- O(V) (i.e. using queue - O(V) + colour array - O(V))
    */
    public static boolean isBipartite(ArrayList<Edge>[] graph) {
        int col[] = new int[graph.length];
        for(int i=0; i<col.length; i++) {
            col[i] = -1;    //no colour
        }

        Queue<Integer> q = new LinkedList<>();
        
        for(int i=0; i<graph.length; i++) {
            if(col[i] == -1) {  //BFS
                q.add(i);
                col[i] = 0;  //Yellow
                while(!q.isEmpty()) {
                    int curr = q.remove();

                    for(int j=0; j<graph[curr].size(); j++) {
                        Edge e = graph[curr].get(j);
                        if(col[e.dest] == -1) {
                            int nextCol = col[curr] == 0 ? 1 : 0;
                            col[e.dest] = nextCol;
                            q.add(e.dest);
                        } else if(col[e.dest] == col[curr]) {
                            return false;   //NOT Bipartite
                        }
                    }
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // int V = 5;
        int V = 4;

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V]; //null -> empty arraylist
        createGraph(graph);

        System.out.println(isBipartite(graph));
    }
}