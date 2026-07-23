class threeSumOptimizedSolution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplets = new ArrayList<>();
        
        // Base case: a triplet requires at least 3 elements
        if (nums.length < 3) return triplets; 

        // Sort array to enable two-pointer traversal and simple duplicate skipping
        Arrays.sort(nums); 

        // Loop up to nums.length - 2 to leave room for the remaining two pointers
        for (int i = 0; i < nums.length - 2; i++) {
            // Early exit: smallest remaining number is > 0, so no sum can equal 0
            if (nums[i] > 0) break; 

            // Skip duplicate values for the fixed first element
            if (i > 0 && nums[i] == nums[i - 1]) continue; 

            int l = i + 1;
            int r = nums.length - 1;
            int compliment = 0 - nums[i];

            while (l < r) {
                int currSum = nums[l] + nums[r];

                if (currSum == compliment) {
                    triplets.add(new ArrayList<>(List.of(nums[i], nums[l], nums[r])));

                    // Skip duplicate values for second and third elements
                    while (l < r && nums[l] == nums[l + 1]) l++;
                    while (l < r && nums[r] == nums[r - 1]) r--;

                    l++;
                    r--;
                } else if (currSum < compliment) {
                    l++; // Sum is too small, move left pointer right
                } else {
                    r--; // Sum is too large, move right pointer left
                }
            }
        }
        return triplets;
    }
}