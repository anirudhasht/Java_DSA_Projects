// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public  static int longestConsecutive(int[] nums) {
        int count=1,maxL=0;
        java.util.Arrays.sort(nums);
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]+1==nums[i+1]){
                count++;
                maxL=Math.max(maxL,count);
            }
        }
        return maxL;
    }
    public static void main(String[] args) {
        int [] arr={0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
         int ans=longestConsecutive(arr);
        System.out.println(ans);

    }
}