class Solution {
    public int maximum69Number (int num) {
        int p= 1;
        while (p <= num / 10)
            p *= 10;
        while (p > 0 && num / p % 10 != 6)
            p /= 10;
        return p == 0 ? num : num + 3 * p;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna