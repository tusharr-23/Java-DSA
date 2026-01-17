package Backtracking;

public class NQueens {

    public static boolean isSafe(String board[][], int row, int col) {
        //Vertical Up
        for(int i=row-1; i>=0; i--) {
           if(board[i][col] == "Q") {
            return false;
           }
        }
        
        //Up Right (diagonal)
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++) {
            if(board[i][j] == "Q") {
                return false;
            }
        }

        //Up Left (diagonal)
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--) {
            if(board[i][j] == "Q") {
                return false;
            }
        }

        return true;
    }

    public static void nQueens(String board[][], int row) {
        //base
        if(row == board.length) {
            printBoard(board);
            return;
        }
        //no of ways
        for(int j=0; j<board.length; j++) {
                if(isSafe(board, row, j)) {
                board[row][j] = "Q";
                nQueens(board, row + 1); //function call
                board[row][j] = "x"; //backtracking step
            }
        }
    }

    public static void printBoard(String arr[][]) {
        System.out.println("--------- Chess Board ----------");
        for(int i=0; i<arr.length; i++) {
            for(int j=0; j<arr.length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 4;
        String board[][] = new String[n][n];

        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board.length; j++) {
                board[i][j] = "x";
            }
        }

        nQueens(board, 0);
    }
}