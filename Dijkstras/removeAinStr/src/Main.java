// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
//    public static StringBuilder removeA(String str){
//        char []charArr=str.toCharArray();
//        StringBuilder ans=new StringBuilder();
//        for(char ch:charArr){
//            if(ch!='a'){
//                ans.append(ch);
//            }
//
//        }
//        return ans;
//    }
    public static void skip(String ans,String org){
        if(org.isEmpty()){
            System.out.println(ans);
           return;
        }
        char ch=org.charAt(0);
        if(ch=='a'){
            skip(ans,org.substring(1));
        }
        else{
            skip(ans+ch,org.substring(1));
        }
    }
    public static void main(String[] args) {
       skip("","baccadaab");
//        System.out.println(ans);

    }
}