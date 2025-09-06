// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static int isDuplicate(int[] arr){
        java.util.Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            int index=i+1;
            if(arr[i]!=index){
                return arr[i];

            }
        }
        return 0;
    }
    public static void main(String[] args) {
        int [] arr={1,2,5,4,3,6,9,9,7};
        int ans=isDuplicate(arr);
        System.out.println(ans);



    }
}