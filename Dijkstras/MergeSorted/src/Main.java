import java.util.Arrays;

public class Main {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        // Start from the end of nums1 and nums2
        int i = m - 1; // Pointer for nums1
        int j = n - 1; // Pointer for nums2
        int k = m + n - 1; // Pointer for the end of merged array

        // Merge nums2 into nums1 starting from the end
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }

        // Copy any remaining elements from nums2 into nums1
        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }

        // Print the merged array
        System.out.println("Merged array: " + Arrays.toString(nums1));
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 4, 8, 10, 0, 0, 0}; // Extra space for merging
        int[] arr2 = {2, 3, 9};
        merge(arr1, 4, arr2, 3);
    }
}






