// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public  static void merge(int[] nums1, int m, int[] nums2, int n) {
                int [] arr=new int[m+n];

                int f=0,s=0,i=0,me=0,ne=0;

                while(f<m && s<n){
                    if(nums1[f]<=nums2[s]){
                        arr[i]=nums1[f];
                        f++;
                        i++;
                    }
                    else{
                        arr[i]=nums2[s];
                        s++;
                        i++;
                    }
                }
                while(f<m){
                    arr[i]=nums1[f];
                    f++;
                    i++;
                }
                while(s<n){
                    arr[i]=nums1[s];
                    s++;
                    i++;
                }
                for(int j=0;j<m;j++){
                    nums1[me]=arr[j];
                    me++;
                }
                for(int j=0;j<n;j++){
                    nums2[ne]=arr[m+j];
                    ne++;
                }
                for(int p=0;p<nums1.length;p++){
                    System.out.println(nums1[p]);
                }
                  for(int q=0;q<nums2.length;q++){
                System.out.println(nums2[q]);
                 }


            }
    public static void main(String[] args) {
        int[] arr1 = {7,8,9,10}; // Extra space for merging
        int[] arr2 = {4,5,6,7};
           merge(arr1, 4, arr2, 4);
        }
}