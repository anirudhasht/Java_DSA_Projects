import java.util.Hashtable;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public  static boolean isPermutation(String str1,String str2){
        Hashtable<Character,Integer> hs1=new Hashtable<Character,Integer>();
        Hashtable<Character,Integer> hs2=new Hashtable<Character,Integer>();
        char[] ch1=str1.toCharArray();
        char[] ch2=str1.toCharArray();
        int a=str1.length();
        int b=str2.length();
        if(a!=b){
            return false;
        }

        for(int i=0;i<str1.length();i++) {
            if (hs1.get(ch1[i]) == null)
            {
                hs1.put(ch1[i], 1);
            }
            else
            {
                Integer count = (int)hs1.get(ch1[i]);
                hs1.put(ch1[i], ++count);
            }
        }
        for(int i=0;i<str1.length();i++){
                if(hs2.get(ch2[i])==null)
                {
                    hs2.put(ch2[i],1);
                }
                else
                {
                    Integer count=(int)hs2.get(ch2[i]);
                    hs2.put(ch2[i],++count);
                }
        }
        if(hs1.equals(hs2)){
            return true;
        }
        return false;


    }
//    public static String sorting(String s){
//        char [] ch=s.toCharArray();
//        java.util.Arrays.sort(ch);
//        return new String(ch);
//    }
//    public static boolean isPermutation(String str1,String str2){
//        String s=sorting(str1);
//        String d=sorting(str2);
//        if(s.length() != d.length()){
//            return false;
//        }
//
//        return s.equals(d);
//
//    }

    public static void main(String[] args) {
        String str1="hdurina";
        String str2="anirud";
        boolean ans=isPermutation(str1,str2);
        System.out.println(ans);


    }
}