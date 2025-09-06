// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public  static void callMyName(int n){
        if (n==10){return;}
        System.out.println("ANirudh");
        callMyName(n+1);
    }


    public static void main(String[] args) {
        callMyName(3);

    }
}