// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public  static boolean isStringUnique(String str) {
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j < str.length(); j++) {
                char a = str.charAt(i);
                char b = str.charAt(j);
                if (a == b) {
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str="abdeff";
        boolean ans=isStringUnique(str);
        System.out.println(ans);


    }
}