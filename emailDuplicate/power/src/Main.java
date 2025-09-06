// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void powerCal(double x,int n){
        double ans=1;
        for(int i=1;i<=n;i++){
            ans*=x;


        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        powerCal(2.10000,3);

    }
}