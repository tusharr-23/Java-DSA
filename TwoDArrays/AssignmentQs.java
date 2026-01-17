package TwoDArrays;

public class AssignmentQs {

    public static void printSum(int matrix[][]) {
        int sum = 0;
            for(int j=0; j<matrix[0].length; j++) {
                sum += matrix[1][j];
            }

        System.out.println(sum);
    }


    public static void tranposeMatrix(int matrix[][]) {
        int row = 2, col = 4;
        int transpose[][] = new int[col][row]; 
        for(int i=0; i<row; i++) {
            for(int j=0; j<col; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }
        for(int i=0; i<transpose.length; i++) {
            for(int j=0; j<transpose[0].length; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        int matrix[][] = {
            {1, 4, 9, 3},
            {2, 7, 5, 8},
        };
        
        System.out.println("Original Matrix : ");
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Transpose of Matrix : ");
        tranposeMatrix(matrix);

        // printSum(matrix);
    }
}