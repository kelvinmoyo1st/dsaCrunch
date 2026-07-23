class threeSumSolution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplets = new ArrayList<>();
        
        // Sort array to enable two-pointer approach and easy duplicate skipping
        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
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