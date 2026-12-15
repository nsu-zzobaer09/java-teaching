import java.util.Random;
import java.util.Scanner;

class basic {
    public static int[][] transpose(int matrix[][],int m, int n){

        int [][] transpose_matrix = new int[n][m];
        
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                transpose_matrix[i][j] = matrix[j][i];
            }
        }
        return transpose_matrix;
    }
    public static void main(String[] args) {

        int n,m;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter m and n: ");
        m = sc.nextInt();
        n = sc.nextInt();

        int [][] matrix = new int[m][n];

        Random r = new Random();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
              matrix[i][j] = r.nextInt()%100;  
            }
        }

        int[][] transpose_matrix = transpose(matrix,m,n);
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
              System.out.print(matrix[i][j]);
              System.out.print(" ");
            }
            System.out.println();
        }


        System.out.println();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
              System.out.print(transpose_matrix[i][j]);
              System.out.print(" ");
            }
            System.out.println();
        }


        int i =23;
        System.out.println(i++);
        
    }
}


// 23 => (0,2) --> (2,0)

// 3,  5,  23         3,23,34
// 23, 53, 23   ==> 5,53,2
// 34, 2 , 5        23, 23, 5 


//i++, ++i


// i=0; j=0;

// i=0,j=0,n=3
//     3-0-1       3-1-1       3-2-1
// (i,n-j-1) -> (i,n-j-1)->(i,n-j-1)


// m[1][1]
