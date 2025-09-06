// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static int invalidNo(int n){
        int res=2;
        int ans=(n-1)*10+res;
        return ans;
    }
    public static void main(String[] args) {
       int m= invalidNo(0);
       System.out.println(m);
    }
}