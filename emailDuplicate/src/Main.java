import java.util.HashSet;
import java.util.Set;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public  static int duplicateDetect(int [] arr){
        Set<Integer> set=new HashSet<>();
        int count=0;
        for(int a:arr){
            if(set.contains(a)){
                count++;
            }
            else{
                set.add(a);
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int [] arr={101, 102, 103, 101, 104, 102, 105, 103};
        int ans=duplicateDetect(arr);
        System.out.println(ans);

    }
}