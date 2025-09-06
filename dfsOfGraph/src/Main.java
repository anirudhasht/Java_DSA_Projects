import java.util.ArrayList;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {

    public  static void dfs(int V, ArrayList<ArrayList<Integer>>adj, boolean [] visited,int start){
       visited[start]=true;
        System.out.println(start);
       for(Integer child:adj.get(start)){
           if(!visited[child]){
               dfs(V,adj,visited,child);
           }
       }


    }
    public static void main(String[] args) {
        int V=6;
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(2);
        adj.get(2).add(0);
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(1).add(4);
        adj.get(4).add(1);

        adj.get(3).add(4);
        adj.get(4).add(3);

        boolean [] vis=new boolean[V];
        dfs(V,adj,vis,0);

    }
}