public class sumOfN {

    public static int  sumOfNNum(int Num) {

        if(Num==0){return 1;}

         return Num*sumOfNNum(Num-1);


    }

    public static void main(String[] args) {
        System.out.println(sumOfNNum(6));

    }
    }

