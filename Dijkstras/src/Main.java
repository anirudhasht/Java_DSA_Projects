import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class Pair implements Comparable<Pair> {
    int node;
    int weight;

    Pair(int node, int weight) {
        this.node = node;
        this.weight = weight;
    }

    @Override
    public int compareTo(Pair other) {
        // Min-heap based on the weight (distance)
        return Integer.compare(this.weight, other.weight);
    }
}


public class Main {


    public static int [] dijkstra(int V,List<List<Pair>>adj,int src){

        int [] distance=new int[V];
        PriorityQueue<Pair>pq=new PriorityQueue<>();
        Arrays.fill(distance,Integer.MAX_VALUE);
        distance[src]=0;
        pq.add(new Pair(src,0));

        while(!pq.isEmpty()){
            Pair curr=pq.poll();
            int node=curr.node;
            int d=curr.weight;

            for(Pair ad:adj.get(node)){
                int adjn=ad.node;
                int weight=ad.weight;

                if(weight+distance[node]<distance[adjn]){
                    distance[adjn]=weight+distance[node];
                    pq.add(new Pair(adjn,weight));
                }



            }

        }
        return distance;




    }
    public static void main(String[] args) {
        int n =5; // number of nodes
// List of lists: Each node has a list of its (neighbor, weight) pairs
        List<List<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(new Pair(1, 4));
        adj.get(0).add(new Pair(2, 7));
        adj.get(1).add(new Pair(4, 6));
        adj.get(2).add(new Pair(3, 1));
        adj.get(3).add(new Pair(4, 1));
// Add reverse direction for undirected graphs
         int [] ans=dijkstra(n,adj,0);
         for(int i=0;i<ans.length;i++){
             System.out.println(ans[i]);
         }




    }
}