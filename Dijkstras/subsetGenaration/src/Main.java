// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static  void subsetEx(String ans,String org){
        if(org.isEmpty()){
            System.out.println(ans);
            return;
        }
        char ch=org.charAt(0);
        subsetEx(ans+ch,org.substring(1));
        subsetEx(ans,org.substring(1));

    }


    public static void main(String[] args) {
        subsetEx("","abc");
    }
    }
