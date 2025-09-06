// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void perm(String ans,String org ){
        if(org.isEmpty()){
            System.out.println(ans);
            return;
        }
        char ch=org.charAt(0);

        for(int i=0;i<=ans.length();i++){
            String fir=ans.substring(0,i);
            String sec=ans.substring(i,ans.length());
            perm(fir+ch+sec,org.substring(1));
        }
    }
    public static void main(String[] args) {
        perm("","abc");
    }
}