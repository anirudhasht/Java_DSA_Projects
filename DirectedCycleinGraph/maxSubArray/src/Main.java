import static java.lang.Math.max;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static int maxSubarray(int [] arr){

        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<arr.length-1;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){

                sum+=arr[j];
                maxi=max(maxi,sum);
            }

        }
        return maxi;
    }
    public static void main(String[] args) {
        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4};

        int maxSum =maxSubarray(arr);
        System.out.println("The maximum subarray sum is: " + maxSum);


    }
}