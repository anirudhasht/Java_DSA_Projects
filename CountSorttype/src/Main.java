class Solution {
    public static int[] findMissingRepeatingNumbers(int[] nums) {
        java.util.Arrays.sort(nums);
        int index = 1;
        for (int i = 0; i <nums.length; i++) {
            if (nums[i] != index) {
                return new int[]{nums[i], index};
            }
            index++;
        }
        return new int[]{0, 0};

    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 6, 7, 5, 7};
        int[] ans = findMissingRepeatingNumbers(nums);
        for (int i = 0; i < ans.length; i++) {
            System.out.println(ans[i]);
        }
    }
}