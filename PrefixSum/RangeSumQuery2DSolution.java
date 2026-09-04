public class RangeSumQuery2DSolution {

    private int[][] prefix;

        public RangeSumQuery2DSolution(int[][] matrix) {
                // Handle empty or null input; leave prefix null in that case
                        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
                                    return;
                                            }

                                                    int m = matrix.length;
                                                            int n = matrix[0].length;

                                                                    // prefix[i][j] will hold the sum of all elements in matrix[0..i][0..j]
                                                                            prefix = new int[m][n];

                                                                                    for (int i = 0; i < m; i++) {
                                                                                                for (int j = 0; j < n; j++) {
                                                                                                                // Sum from the row above (0 if we're in the first row)
                                                                                                                                int top = (i > 0) ? prefix[i - 1][j] : 0;
                                                                                                                                                // Sum from the column to the left (0 if we're in the first column)
                                                                                                                                                                int left = (j > 0) ? prefix[i][j - 1] : 0;
                                                                                                                                                                                // Top-left cell is counted in both top and left, so subtract it back out
                                                                                                                                                                                                int topLeft = (i > 0 && j > 0) ? prefix[i - 1][j - 1] : 0;

                                                                                                                                                                                                                // Inclusion-exclusion: current cell + row sum + column sum - double-counted corner
                                                                                                                                                                                                                                prefix[i][j] = matrix[i][j] + top + left - topLeft;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                            public int sumRegion(int row1, int col1, int row2, int col2) {
                                                                                                                                                                                                                                                                    // Start with the full prefix sum up to the bottom-right corner of the region
                                                                                                                                                                                                                                                                            int total = prefix[row2][col2];

                                                                                                                                                                                                                                                                                    // Remove everything above row1
                                                                                                                                                                                                                                                                                            int top = (row1 > 0) ? prefix[row1 - 1][col2] : 0;
                                                                                                                                                                                                                                                                                                    // Remove everything left of col1
                                                                                                                                                                                                                                                                                                            int left = (col1 > 0) ? prefix[row2][col1 - 1] : 0;
                                                                                                                                                                                                                                                                                                                    // Add back the corner that got subtracted twice by the two lines above
                                                                                                                                                                                                                                                                                                                            int topLeft = (row1 > 0 && col1 > 0) ? prefix[row1 - 1][col1 - 1] : 0;

                                                                                                                                                                                                                                                                                                                                    return total - top - left + topLeft;
                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                        