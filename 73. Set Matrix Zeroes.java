class Solution {
    public void setZeroes(int[][] mat) {
        boolean firstcol = false;
        for (int row = 0; row < mat.length; row++) {
            if (mat[row][0] == 0)
                firstcol = true;
            for (int col = 1; col < mat[0].length; col++) {
                if (mat[row][col] == 0) {
                    mat[row][0] = 0;
                    mat[0][col] = 0;
                }
            }
        }
        for (int row = mat.length - 1; row >= 0; row--) {
            for (int col = mat[0].length - 1; col >= 1; col--) {
                if (mat[row][0] == 0 || mat[0][col] == 0) {
                    mat[row][col] = 0;
                }
            }
            if (firstcol)
                mat[row][0] = 0;
        }
    }
}
