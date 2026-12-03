class Solution {
    public int[][] generateMatrix(int n) {
        int[][] m = new int [n][n]; 
        int topRow = 0;
        int bottomRow = n - 1;
        int leftCol = 0;
        int rightCol = n - 1;
        int count = 1;
        while (count <= n * n) {
            // top row
            for (int c = leftCol; c <= rightCol; c ++) {
                m[topRow][c] = count; 
                count ++; 
            }
            // right col 
            for (int r = topRow + 1; r <= bottomRow; r ++) {
                m[r][rightCol] = count;
                count ++; 
            }
            //bottom row
            for (int c = rightCol-1; c >= leftCol; c --) {
                m[bottomRow][c] = count;
                count ++; 
            }
            //left col
            for (int r = bottomRow - 1; r > topRow; r --) {
                m[r][leftCol] = count;
                count ++; 
            }
            topRow ++;
            bottomRow --;
            leftCol ++;
            rightCol --; 
        }
        return m; 
    }
}