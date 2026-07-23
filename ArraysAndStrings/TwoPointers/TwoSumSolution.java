import java.util.HashMap;
import java.util.Map;

class twoSumSolution {
    public int[] twoSum(int[] nums, int target) {
        // Create a HashMap to store values as keys and their array indices as values
        Map<Integer, Integer> map = new HashMap<>();
        
        // Loop through the array one element at a time
        for (int i = 0; i < nums.length; i++) {
            // Calculate the number needed to reach the target sum
            int compliment = target - nums[i];
            
            // Check if the required number was already seen in a previous iteration
            if (map.containsKey(compliment)) {
                // Return the index of the matching pair and the current index
                return new int[]{map.get(compliment), i};
            }
            
            // Save the current number and its index in the map for future checks
            map.put(nums[i], i);
        }
        
        // Return an empty array if no pair is found that adds up to the target
        return new int[]{};
    }
}