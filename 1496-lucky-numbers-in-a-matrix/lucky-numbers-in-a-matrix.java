class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < matrix.length; i++) {
            int min = matrix[i][0];
            for (int j = 1; j < matrix[0].length; j++) {
                min = Math.min(min, matrix[i][j]);
            }
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == min) {
                    int max = min;
                    for (int k = 0; k < matrix.length; k++) {
                        max = Math.max(max, matrix[k][j]);
                    }
                    if (max == min) {
                        ans.add(min);
                    }
                }
            }
        }
        return ans;
    }
}