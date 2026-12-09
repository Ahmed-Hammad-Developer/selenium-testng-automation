package CoreJava;

/*
 * ============================================================================
 * ARRAYS IN JAVA: DEFINITION & USAGES
 * ============================================================================
 *
 * 1. WHAT IS AN ARRAY?
 *    - A container object that stores multiple values of the SAME data type.
 *    - Fixed size: Once created, its length cannot be changed.
 *    - Zero-indexed: First element is at index, last is at [length - 1].
 *
 * 2. COMMON USAGES:
 *    - Grouping related data (e.g., marks, prices, test inputs).
 *    - Fast lookup/update by index (e.g., arr[2]).
 *    - Looping through data for calculations, searching, or sorting.
 *    - Storing 2D tabular data (rows & columns) for matrices or test data.
 *
 * 3. TWO WAYS TO DECLARE & INITIALIZE:
 *    - Way 1 (Traditional):  int[] a = new int[5];  // Allocates memory first
 *    - Way 2 (Array Literal): int[] b = {1, 4, 3, 5, 7}; // Direct values
 * ============================================================================
 */

public class ArrayDemo {

    public static void main(String[] args) {

    	int x ; 
    	x = 4 ; 
    	
    	//- A container which  stores multiable values of the same data type
    	
        // --- 1. Traditional Way (Declare size first, assign values later) --- Declare and allocate memory size for the values
        int[] a = new int[5];
        a[0] = 2;
        a[1] = 6;
        a[2] = 1;
        a[3] = 9;
        a[4] = 12; // Initialize values into that array

        System.out.println("--- 1D Array (Standard Loop) ---");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();

        // --- 2. Array Literal Way (Memory allocated dynamically from values) ---
        int[] b = {10, 20, 30, 40};

        System.out.println("--- 1D Array (Enhanced For-Each Loop) ---");
        for (int num : b) {
            System.out.print(num + " ");
        }
        System.out.println();

        // --- 3. Multi-Dimensional (2D) Array (Rows and Columns) ---
        int[][] matrix1= new int[2][3]  ;
        matrix1[0][0] = 0;
        matrix1[0][1] = 1;
        matrix1[0][2] = 2;
        matrix1[1][0] = 3;
        matrix1[1][1] = 4;
        matrix1[1][2] = 5;

        System.out.print(matrix1[1][0] + " ");
        System.out.println("--- 2D Array (Matrix1) ---");
        for (int row = 0; row < matrix1.length; row++) {  // row
            for (int col = 0; col < matrix1[row].length; col++) { // column
                System.out.print(matrix1[row][col] + " ");
            }
            System.out.println();
        }
        int[][] matrix = {
            {2, 4, 5},  // Row 0
            {3, 2, 10},  // Row 1
            {1, 2,0}   // Row 2
        };

        System.out.println("--- 2D Array (Matrix) ---");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }
        
        // print minimum number from the above matrix 
        int min = matrix[0][0] ; 
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                // System.out.print(matrix[row][col] + " ");
                min = (matrix[row][col] <= min) ? matrix[row][col] : min ; 
            }
            System.out.println();
        }
        System.out.println("min is : " + min );
        
        // Cisco Interview question on Arrays : find the maximum number in the column that contain the minimum number in the raw
        int c = 0, r = 0 ; 
        min = matrix[0][0] ; 
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
                if(min > matrix[row][col])
                {
                	min =  matrix[row][col];
                	r = row ; 
                	c = col ; 
                }
            }
            System.out.println();
        }
        System.out.println("min is : " + min  + " at row :" + r +" and col: " + c);
        int max = matrix[0][c];
        for (int row = 0; row < matrix.length; row++)
        {
        	if(max< matrix[row][c])
        	{
        		max = matrix[row][c];
        	}
        }
        System.out.print("max is : " + max );
    }
}
