public class SortedArrayMerger {

        public void merge(int[] nums1, int m, int[] nums2, int n) {
                int i = m - 1;      // points at the last real element in nums1
                        int j = n - 1;      // points at the last element in nums2
                                int k = m + n - 1;  // points at the last empty slot in nums1 — this is where we write next

                                        // Runs as long as j >= 0. Once j drops below zero, every element
                                                // from nums2 has already been placed into nums1, so there's nothing left to merge.
                                                        while (j >= 0) {
                                                                    if (i >= 0 && nums1[i] > nums2[j]) {
                                                                                    // nums1[i] is the bigger value, so it belongs at the back — place it, move i left
                                                                                                    nums1[k] = nums1[i];
                                                                                                                    i--;
                                                                                                                                } else {
                                                                                                                                                // nums1[i] is less than or equal to nums2[j] (or nums1 is exhausted),
                                                                                                                                                                // so nums2[j] belongs at the back instead — place it, decrement j
                                                                                                                                                                                nums1[k] = nums2[j];
                                                                                                                                                                                                j--;
                                                                                                                                                                                                            }
                                                                                                                                                                                                                        k--; // k marks which position has just been filled, so it moves back one slot after every write
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    
}