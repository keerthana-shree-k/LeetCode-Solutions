
class Solution {
    public int addDigits(int num) {
        int rem = num % 9;
        return (rem == 0 && num != 0) ? 9 : rem;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna