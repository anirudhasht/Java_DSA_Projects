// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public  static int[] findMissingRepeatingNumbers(int[] nums) {
        java.util.Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            int index=nums[i];
            if(nums[i+1]!=index){
                return new int[]{nums[i],index};
            }
        }
        return new int[]{0,0};

    }
    public static void main(String[] args) {
        int [] arr={3, 5, 4, 1, 1};
        int[] ans=findMissingRepeatingNumbers(arr);
        System.out.println(ans);


    }
}