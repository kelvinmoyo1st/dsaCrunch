class PivotSolutionOne {
        public int pivotIndex(int[] nums) {
                int n = nums.length;
                        if (n <= 1) { return 0; } // trivial case: 0 or 1 elements, index 0 is the pivot

                                int[] sumLeft = new int[n];
                                        sumLeft[0] = 0;       // nothing to the left of index 0
                                                sumLeft[1] = nums[0];
                                                        int[] sumRight = new int[n];
                                                                sumRight[n - 1] = 0;  // nothing to the right of the last index

                                                                        // build prefix sums of everything strictly left of i
                                                                                for (int i = 2; i < n; i++) {
                                                                                            sumLeft[i] = sumLeft[i - 1] + nums[i - 1];
                                                                                                    }
                                                                                                            // build suffix sums of everything strictly right of i
                                                                                                                    for (int i = n - 2; i >= 0; i--) {
                                                                                                                                sumRight[i] = sumRight[i + 1] + nums[i + 1];
                                                                                                                                        }
                                                                                                                                                // pivot is where left and right sums balance
                                                                                                                                                        for (int i = 0; i < n; i++) {
                                                                                                                                                                    if (sumLeft[i] == sumRight[i]) {
                                                                                                                                                                                    return i;
                                                                                                                                                                                                }
                                                                                                                                                                                                        }
                                                                                                                                                                                                                return -1; // no pivot found
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    }
}