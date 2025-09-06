import java.util.Arrays;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void  printRec(int n) {
        if (n > 5) {
           return;
        }
        System.out.println(n);
        printRec(n + 1);
    }
    public static int fibnoDp(int n,int[]dp){
        if(n<2){
            return n;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        else{
          return  dp[n]= fibnoDp(n-1,dp)+fibnoDp(n-2,dp);
        }
    }

    public static int  fact(int n){
        if(n==0){
            return 1;
        }
        return n*fact(n-1);

    }
    public static int  linearRec(int []arr,int target,int index){
        if(index==arr.length){
            return -1;
        }
        if(arr[index]==target){
            return index;
        }
        else{
            return linearRec(arr,target,index+1);
        }
    }

    public static void main(String[] args) {
        int [] arr={1,2,3,4,55};
        int ans= linearRec(arr,3,0);
        System.out.println(ans);


        }
    }
