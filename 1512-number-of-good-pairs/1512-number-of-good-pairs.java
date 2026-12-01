 class Solution {
    public int numIdenticalPairs(int[] nums) {
        int[] count = new int[101]; // constraints: 1 <= nums[i] <= 100
        int pairs = 0;

        for (int num : nums) {
            pairs += count[num];
            count[num]++;
        }

        return pairs;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna