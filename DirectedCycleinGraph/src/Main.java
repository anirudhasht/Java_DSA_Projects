import java.util.ArrayList;

class Solution {
    private static ArrayList<ArrayList<Integer>> List(int [][] edges, int V, ArrayList<ArrayList<Integer>>adj){
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int [] edge:edges){
            int u=edge[0];
            int v=edge[1];

            adj.get(u).add(v);

        }
        return adj;
    }
    public boolean isCyclic(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        boolean[] visited=new boolean[V];
        boolean[] newVis=new boolean[V];
        adj =List(edges,V,adj);
        for(int i=0;i<V;i++){
            if(!visited[i]){
                if(dfs(i,visited,newVis,adj,V)){
                    return  true;
                }
            }

        }
        return false;



    }
    private  static boolean  dfs(int node,boolean[] visited,boolean[]newVis,ArrayList<ArrayList<Integer>>adj,int V){
        visited[node]=true;
        newVis[node]=true;

        for(int neighbor:adj.get(node)){
            if(!visited[neighbor]){
                if(dfs(neighbor,visited,newVis,adj,V)){
                    return true;
                }
            }
            if( newVis[neighbor]){
                return true;
            }
        }
        newVis[node]=false;
        return false;

    }
}