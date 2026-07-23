class ContainerwithMostWaterSolution {
    public int maxArea(int[] height) {
        int L = height.length;
        int maximumArea = Integer.MIN_VALUE;
    
        // Two pointers starting at opposite ends
        int l = 0;
        int r = L - 1;

        while (l < r) {
            // Calculate area constrained by the shorter line
            int currArea = (r - l) * Math.min(height[l], height[r]);
            maximumArea = Math.max(maximumArea, currArea);

            // Move the pointer pointing to the shorter line to try finding a taller height
            if (height[l] <= height[r]) {
                l++;
            } else {
                r--;
            }
        }
        
        return maximumArea;
    }
}