// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static int noOfPaths(int row, int col) {
        if (row == 1 || col == 1) {
            return 1;
        }
        int back = noOfPaths(row, col - 1);
        int up = noOfPaths(row - 1, col);
        return back + up;

    }

    public static void printPath(String ans, int r, int c) {
        if (r == 1 && c == 1) {
            System.out.println(ans);
            return;
        }
        if (r > 1) {
            printPath(ans + 'D', r - 1, c);
        }
        if (c > 1) {
            printPath(ans + 'R', r, c - 1);
        if(r>1 && c>1){
            printPath(ans+"X",r-1,c-1);
        }
        }


    }

    public static int noOfPathsDiag(int row, int col) {
        if (row == 1 || col == 1) {
            return 1;
        }
        int back = noOfPathsDiag(row, col - 1);
        int up = noOfPathsDiag(row - 1, col);
        int diag = noOfPaths(row - 1, col - 1);
        return back + up + diag;

    }  public static void printPathObstacle(String ans,char[][]maze,int r, int c) {
        if (r == maze.length-1 && c == maze[0].length-1) {
            System.out.println(ans);
            return;
        }
        if(maze[r][c]=='X'){
            return;
        }
        if (r <maze.length-1) {
            printPathObstacle(ans + 'D',maze, r + 1, c);
        }
        if (c <maze[0].length-1) {
            printPathObstacle(ans + 'R', maze,r, c + 1);
        }


    }

    public static void main(String[] args) {
//        int ans = noOfPathsDiag(2, 2);
//        System.out.println(ans);
        char[][]maze={
                {'A','A','A'},
                {'A','X','A'},
                {'A','X','A'},
        };
//        printPath("",3,3);
        printPathObstacle("",maze,0,0);

    }
}