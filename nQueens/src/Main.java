
public class Main {
    public static int queens(boolean[][]board,int row){
        // if it reaches base case that means the board is placed by n Queens & returns 1
        if(row==board.length){
            display(board);

            return 1;
        }

        int count=0;
        for(int col=0;col<board.length;col++){
            if(isSafe(board,row,col)){
                board[row][col]=true;
                count+=queens(board,row+1);
                //backtrack
                board[row][col]=false;
            }
        }
        return count;

    }

    private static boolean isSafe(boolean[][] board, int row, int col) {

        //check only for the places above the current row
        // check for the vertical row from the current place
        for(int i=0;i<row;i++){
            if(board[i][col]){
                return false;
            }
        }
        //check for the left diagonal and the number of times it should check should be the minimum of row and col

        int noOfTimes=Math.min(row,col);
        for(int i=1;i<=noOfTimes;i++){
            if(board[row-i][col-i]){
                return false;
            }
        }
        //check for right side diagonal
        int noOfTimes2=Math.min(row,board.length-col-1);
        for(int i=1;i<=noOfTimes2;i++){
            if(board[row-i][col+i]){
                return false;
            }
        }
        return true;


    }



    private static void display(boolean[][] board) {
        for(boolean[]arr:board){
            for(boolean ele:arr){
                if(ele){
                    System.out.print("Q");
                }
                else{
                    System.out.print("X");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int n=4;
        boolean[][]board=new boolean[n][n];
        int ans=queens(board,0);
        System.out.println(ans);

    }
}