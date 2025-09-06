import java.util.*;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public  static List<List<Integer>> fourSum(int[] nums, int target) {
        int sum=0;
        Set<List<Integer>> set=new HashSet<>();
        for(int i=0;i<nums.length-3;i++){
            for(int j=i+1;j<nums.length-2;j++){
                for(int k=j+1;k<nums.length-1;k++){
                    for(int l=k+1;l<nums.length;l++){
                        sum+=nums[i]+nums[j];
                        sum+=nums[k];
                        sum+=nums[l];
                        if(sum==target){
                            List<Integer>temp= Arrays.asList(nums[i],nums[j],nums[k],nums[l]);
                            set.add(temp);
                        }

                    }
                }
            }


        }
        List<List<Integer>> ans = new ArrayList<>(set);
        return ans;
    }
    public static void main(String[] args) {
        int [] arr={1,0,-1,0,-2,2};
        List<List<Integer>>ans= fourSum(arr,0);
        System.out.println(ans);

    }
}