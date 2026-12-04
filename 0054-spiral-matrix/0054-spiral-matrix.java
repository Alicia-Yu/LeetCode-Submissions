class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> m = new ArrayList<>();
        int rows = matrix.length;
        int columns = matrix[0].length;
        int topRow = 0;
        int bottomRow = rows - 1;
        int leftCol = 0;
        int rightCol =  columns - 1;
        while (m.size() < rows * columns) {
            //top row
            for (int c = leftCol; c <= rightCol; c++) {
                m.add(matrix[topRow][c]); 
            }
            //right col
            for (int r = topRow + 1; r <= bottomRow; r ++) {
                m.add(matrix[r][rightCol]);
            }
            if (topRow != bottomRow) {
                //bottom row
                for (int c = rightCol - 1; c >= leftCol; c --) {
                    m.add(matrix[bottomRow][c]);
                }
            }
            if (rightCol != leftCol) {
                //left col
                for (int r = bottomRow - 1; r > topRow; r --) {
                    m.add(matrix[r][leftCol]);
                }
            }
            topRow ++;
            bottomRow --;
            rightCol --;
            leftCol ++; 
        }
        return m; 
    }
}