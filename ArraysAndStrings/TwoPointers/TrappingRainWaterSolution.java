class TrappingRainWaterSolution {
    public int trap(int[] height) {
            int L = height.length;
                    int[] lMax = new int[L];
                            int[] rMax = new int[L];

                                    // base cases: edges can only hold water up to their own height
                                            lMax[0] = height[0];
                                                    rMax[L-1] = height[L-1];

                                                            // build max height seen so far from the left
                                                                    for (int i = 1; i < L; i++) {
                                                                                lMax[i] = Math.max(lMax[i-1], height[i]);
                                                                                        }

                                                                                                // build max height seen so far from the right
                                                                                                        for (int i = L-2; i >= 0; i--) {
                                                                                                                    rMax[i] = Math.max(rMax[i+1], height[i]);
                                                                                                                            }

                                                                                                                                    int water = 0;
                                                                                                                                            for (int i = 0; i < L; i++) {
                                                                                                                                                        // water at i is bounded by the shorter of the two walls, minus the bar itself
                                                                                                                                                                    water = water + (Math.min(lMax[i], rMax[i]) - height[i]);
                                                                                                                                                                            }

                                                                                                                                                                                    return water;
                                                                                                                                                                                        }
                                                                                                                                                                                        }