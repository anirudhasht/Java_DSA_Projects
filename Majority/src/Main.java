import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static ArrayList<Integer> majority(int [] arr){
        HashMap<Integer,Integer> hs=new HashMap<>();
        ArrayList<Integer> temp=new ArrayList<Integer>();

        for(int i=0;i<arr.length;i++){
            int count=hs.getOrDefault(arr[i],0);
             hs.put(arr[i],count+1);
        }
        for(Map.Entry<Integer,Integer> it: hs.entrySet()){
            if(it.getValue()>(arr.length/3)){
               temp.add(it.getKey());

            }
        }
        return temp;
    }
    public static void main(String[] args) {
        int [] arr={11,33,1,12,11,11};
        ArrayList<Integer> ans=majority(arr);
        System.out.println(ans);




    }
}