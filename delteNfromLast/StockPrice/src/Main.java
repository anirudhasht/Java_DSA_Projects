

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static int maxProfit(int [] arr){
        int min=arr[0];
        int maxi=0,profit;
        if (arr == null || arr.length == 0) return 0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
            else{
                profit=arr[i]-min;;
                if(profit>maxi){
                    maxi=profit;
                }
            }
        }
        return maxi;

    }
    public static void main(String[] args) {
        int [] arr={7,6,4,3,1};
         int ans=maxProfit(arr);
        System.out.println(ans);

    }
}