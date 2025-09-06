import java.util.*;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {

    public static boolean isPar(ArrayList<ArrayList<Integer>>adj,int V){
        Queue<Integer> q=new LinkedList<>();
        Set<Integer> set1=new HashSet<>();
        Set<Integer> set2=new HashSet<>();
        int [] color=new int[V];

        for(int i=0;i<V;i++){
            if(color[i]==0){
                q.offer(i);
                set1.add(i);
                color[i]=1;

                while(!q.isEmpty()){
                    int curr=q.poll();
                    int currentSet=color[curr];
                    int oppositeSet=(currentSet==1)?2:1;

                    for(int neighbor:adj.get(curr)){
                        if(color[neighbor]==0){

                            if(currentSet==1){
                                set2.add(neighbor);
                                color[neighbor]=oppositeSet;
                            }
                            else{
                                set1.add(neighbor);
                                color[neighbor]=oppositeSet;
                            }
                            q.offer(neighbor);
                        }
                        else if(currentSet==color[neighbor]){
                            System.out.println(set1);
                            System.out.println(set2);
                            return false;


                        }
                    }
                }
            }

        }
        System.out.println(set1);
        System.out.println(set2);
        return true;

    }
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        int V=4;
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<Integer>());

        }
        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(0).add(3);

        adj.get(1).add(0);
        adj.get(1).add(2);

        adj.get(2).add(0);
        adj.get(2).add(1);
        adj.get(2).add(3);

        adj.get(3).add(0);
        adj.get(3).add(2);

         boolean ans=isPar(adj,V);
        System.out.println(ans);

    }
}