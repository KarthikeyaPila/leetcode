class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int ROWS = matrix.length; 
        int COLS = matrix[0].length;

        int l = 0; 
        int r = ROWS*COLS - 1; // treat 2d as 1d. rows*cols = length, -1 for indexing.

        while(l <= r) {
            int m = l + (r-l)/2;

            int row = m / COLS; 
            int col = m % COLS;

            if(target > matrix[row][col]) {
                l = m + 1; // you change l if the target is larger that matrix[mid];
            } else if (target < matrix[row][col]) {
                r = m - 1; // you change r if the target is smaller than matrix[mid];
            } else {
                return true; // target found.
            }
        }

        return false; // not found.
    }
}