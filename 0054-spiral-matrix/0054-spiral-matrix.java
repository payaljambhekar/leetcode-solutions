class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
      int m = matrix.length;
        int n= matrix[0].length;

        List<Integer> result = new ArrayList<>();

        int startRow =0;
        int endRow = m -1;
        int startCol= 0;
        int endCol = n-1;

        while(startRow <= endRow && startCol <= endCol){

            for(int col=startCol; col <= endCol; col++){
                result.add(matrix[startRow][col]);
            }
            startRow++;

            for(int row = startRow ; row <= endRow ; row++){
                result.add(matrix[row][endCol]);
            }
            endCol--;

            if(startRow <= endRow){
                for(int col= endCol; col >= startCol;col--){
                result.add(matrix[endRow][col]);
            }
            endRow--;
            }
            
            if(startCol <= endCol){
                for(int row = endRow ; row >= startRow ; row--){
                result.add(matrix[row][startCol]);
            }
            startCol++;
            }
        }
        return result;

            
    }
}