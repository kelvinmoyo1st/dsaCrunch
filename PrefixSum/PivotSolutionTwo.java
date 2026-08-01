class PivotSolutionTwo {
        public int pivotIndex(int[] nums) {
                int total = 0;
                        for (int num : nums) {
                                    total += num; // sum of the whole array, computed once
                                            }

                                                    int leftSum = 0;
                                                            for (int i = 0; i < nums.length; i++) {
                                                                        int rightSum = total - leftSum - nums[i]; // derive right sum instead of storing it
                                                                                    if (leftSum == rightSum) {
                                                                                                    return i;
                                                                                                                }
                                                                                                                            leftSum += nums[i]; // extend left sum for the next index
                                                                                                                                    }
                                                                                                                                            return -1; // no pivot found
                                                                                                                                                }
                                                                                                                                                }
}