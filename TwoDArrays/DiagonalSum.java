package TwoDArrays;

public class DiagonalSum {

    public static void diagonal_sum(int matrix[][]) {
        int sum = 0;

        //Brute Force

        // for(int i=0; i<matrix.length; i++) {
        //     for(int j=0; j<matrix[0].length; j++) {
        //         //Primary Diagonal
        //         if(i == j) {
        //             sum += matrix[i][j];
        //         }
        //         //Secondary Diagonal
        //         else if(i+j == matrix.length-1) {
        //             sum += matrix[i][j];
        //         }
        //     }
        // }


        //Optimize Solution
        for(int i=0; i<matrix.length; i++) {

            //Primary Diagonal
            sum += matrix[i][i];

            //Secondary Diagonal
            if(i != matrix.length-1-i) { //To avoid the elements that are already added in sum variable in upper case
                sum += matrix[i][matrix.length-1-i];
            }
        }

        System.out.println("Sum of diagonals of matrix is : " + sum);

    }


    public static void main(String[] args) {
        int matrix[][] = {
            {1, 2, 3,4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        diagonal_sum(matrix);
    }
}