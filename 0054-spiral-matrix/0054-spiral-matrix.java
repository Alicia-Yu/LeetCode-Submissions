class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int rows = matrix.length;
        int columns = matrix[0].length;
        int topRow = 0;
        int leftCol = 0;
        int rightCol = columns - 1;
        int botRow = rows - 1; 
        while (result.size() < rows * columns) {
            //top row
            for (int col = leftCol ; col <= rightCol; col++) {
                result.add(matrix[topRow][col]); 
            }
            //right col
            for (int row = topRow + 1; row <= botRow; row ++) {
                result.add(matrix[row][rightCol]);
            }
            //botom row
            if (topRow != botRow) {
                for (int col = rightCol - 1; col >= leftCol; col --) {
                    result.add(matrix[botRow][col]);
                }
            }
            //left col
            if (leftCol != rightCol) {
                for (int row = botRow - 1; row > topRow; row --) {
                    result.add(matrix[row][leftCol]);
                }
            }
            topRow ++;
            leftCol ++;
            rightCol --;
            botRow --; 
        }
        return result; 
    }
}