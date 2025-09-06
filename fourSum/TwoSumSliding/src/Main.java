import java.util.Arrays;
import java.util.HashMap;


public class Main {
    public static int[] twoSum(int [] arr,int target){
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int num=arr[i];
            int need=target-num;
            if(hm.containsKey(need)){
                return new int[]{arr[hm.get(need)],arr[i]};
            }
            hm.put(arr[i],i);
        }
        return new int[]{-1,-1};

    }
    public static void main(String[] args) {
        int []nums={2,6,5,8,11};
        int ans[]= twoSum(nums,14);
        System.out.println(Arrays.toString(ans));

    }
}