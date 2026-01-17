package TwoDArrays;

public class SearchInSortedMatrix {

    public static boolean staircaseSearch(int matrix[][], int key) {

        //1st Approach -- key < cell value(move - left), key > cell value(move - bottom)
        //And iterate from m-1 to 0
        // int row = 0;
        // int col = matrix[0].length-1;

        // while(row < matrix.length && col >= 0) {
        //     if(matrix[row][col] == key) {
        //         System.out.println("Found at (" + row + "," + col + ")");
        //         return true;
        //     }
        //     else if(key < matrix[row][col]) {
        //         col--;
        //     }
        //     else {
        //         row++;
        //     }
        // }
        // System.out.println("Not Found");
        // return false;


        //2nd Approach -- key < cell value(move - top), key > cell value(move - right)
        //And iterate from 0 to n-1
        int row = matrix.length-1;
        int col = 0;

        while(row >= 0 && col < matrix[0].length) {
            if(matrix[row][col] == key) {
                System.out.println("Found at (" + row + "," + col + ")");
                return true;
            }
            else if(key < matrix[row][col]) {
                row--;
            }
            else {
                col++;
            }
        }
        System.err.println("Not Found");
        return false;

    }


    public static void main(String[] args) {
        int matrix[][] = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {27, 29, 37, 48},
            {32, 33, 39, 50}
        };

        staircaseSearch(matrix, 33);
    }

}