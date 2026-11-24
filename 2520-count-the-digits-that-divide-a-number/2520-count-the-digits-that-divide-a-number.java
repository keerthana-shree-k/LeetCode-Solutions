
class Solution {
    public int countDigits(int n) {
        int t= n, c = 0;
        while (t > 0) {
            int d = t % 10;
            c += (n % d == 0) ? 1 : 0;
            t /= 10;
        }
        return c;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna