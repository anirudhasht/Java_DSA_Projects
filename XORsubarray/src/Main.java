// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public  static int subarraysWithXorK(int[] nums, int k) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int xor = 0;
            for (int j = i; j < nums.length; j++) {
                xor ^= nums[j] ;
                if (xor == k) {
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int [] arr={5, 6, 7, 8, 9};
       int ans= subarraysWithXorK(arr,5);
        System.out.println(ans);


    }
}