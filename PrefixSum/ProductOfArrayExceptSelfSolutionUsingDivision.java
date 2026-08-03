





class ProductOfArrayExceptSelfSolutionUsingDivision {
public int[] productExceptSelf(int[] nums) {
int L = nums.length;
int[] prefixProduct = new int[L];
prefixProduct[0] = nums[0];

int zeroCount = 0;
int max = 1; // product of all non-zero elements

for (int i = 0; i < L; i++) {
if (nums[i] == 0) zeroCount++;
if (nums[i] != 0) {
max *= nums[i];
}
}

if (zeroCount == 0) {
// no zeros: each answer is total product divided by that element
for (int i = 0; i < L; i++) {
prefixProduct[i] = max / nums[i];
}
}

if (zeroCount == 1) {
// exactly one zero: only the zero's position gets the product
// of everything else; every other position becomes 0
for (int i = 0; i < L; i++) {
if (nums[i] == 0) {
prefixProduct[i] = max;
} else {
prefixProduct[i] = 0;
}
}
}

if (zeroCount > 1) {
// two or more zeros: every product will include at least
// one zero, so the whole answer array is 0
for (int i = 0; i < L; i++) {
prefixProduct[i] = 0;
}
}

return prefixProduct;
}
}
