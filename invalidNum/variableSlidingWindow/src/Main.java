import java.util.HashMap;
import java.util.Map;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static int atMostKDistinct(String s,int k){

        int maxL=0;
        Map<Character,Integer> map=new HashMap<>();
        int l=0;
        for(int r=0;r<s.length();r++){
            char ch=s.charAt(r);
            if(!map.containsKey(ch) || map.get(ch)==0){
                k--;
            }
            map.put(ch,map.getOrDefault(ch,0)+1);


            while( k<0){
              char leftChar=s.charAt(l);
              map.put(leftChar,map.get(leftChar)-1);

                l++;
                if(map.get(leftChar)==0){
                    map.remove(leftChar);
                    k++;
                }

            }



            maxL=Math.max(maxL,r-l+1);
        }
        return maxL;

    }
    public static void main(String[] args) {
        String s ="eceebaeeeee";
        int k=2;
         int ans=atMostKDistinct(s,k);
         System.out.println(ans);

    }
}