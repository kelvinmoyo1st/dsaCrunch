







class ProductOfArrayExceptSelfSolutionWithoutDivision {
public int[] productExceptSelf(int[] nums) {
int L = nums.length;
int[] answer = new int[L];

// Step 1: answer[i] starts as the product of everything to the LEFT of i
answer[0] = 1; // nothing to the left of index 0
for (int i = 1; i < L; i++) {
answer[i] = answer[i - 1] * nums[i - 1];
}

// Step 2: multiply in the product of everything to the RIGHT of i,
// building it up from the end using a running suffix product
int rightProduct = 1; // nothing to the right of the last index
for (int i = L - 1; i >= 0; i--) {
answer[i] *= rightProduct;
rightProduct *= nums[i];
}

return answer;
}
}
