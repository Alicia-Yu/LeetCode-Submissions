class Solution {
    public int[][] generateMatrix(int n) {
        int[][] res = new int [n][n];
        int topRow = 0;
        int bottomRow = n -1;
        int leftCol = 0;
        int rightCol = n - 1;
        int num  = 1; 
        while (num <= n * n) {
            //top row
            for (int c = leftCol; c <= rightCol; c ++) {
                res[topRow][c] = num; 
                num ++; 
            }
            //right col
            for (int r = topRow + 1; r <= bottomRow; r ++) {
                res[r][rightCol] = num;
                num ++;
            }
            if (topRow != bottomRow) {
                //bottom row
                for (int c = rightCol - 1; c >= leftCol; c --) {
                    res[bottomRow][c] = num;
                    num ++; 
                }
            }
            if (leftCol != rightCol) {
                //leftCol
                for (int r = bottomRow - 1; r > topRow; r --) {
                    res[r][leftCol] = num;
                    num ++; 
                }
            }
            topRow ++;
            bottomRow --;
            leftCol ++;
            rightCol --; 
        }
        return res; 
    }
}