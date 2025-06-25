package com.company.Test.tasks.matrixDiagonalSum;

public class Test {
    public static void main(String[] args) {
        int[][] mat = {{1, 2, 3},
                {4, 5, 6},
                {7, 8, 9,}};

        int[][] mat1 ={{0}};

        int[][] mat2 = {{1,1,1,1,},
                        {1,1,1,1},
                        {1,1,1,1},
                        {1,1,1,1}};

        System.out.println(sum(mat));
    }

   static int sum(int[][] mat) {
        int sum = 0;
        for (int i = 0, j = mat[0].length-1; i <= mat[0].length-1; i++, j--) {
            if (j != i) {
                sum = sum + mat[i][j];
            }
            sum = sum + mat[i][i];
        }
        return sum;
    }
}
