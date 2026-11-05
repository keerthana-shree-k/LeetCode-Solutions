class Solution {
    public int divide(int dividend, int divisor) {

        if (dividend == Integer.MIN_VALUE && divisor == -1)
            return Integer.MAX_VALUE;

        if (divisor == 1) return dividend;
        if (divisor == -1) return -dividend;

        int a = dividend > 0 ? -dividend : dividend;
        int b = divisor > 0 ? -divisor : divisor;

        int quotient = 0;

        while (a <= b) {
            int value = b;
            int multiple = -1;

            while (value >= -1073741824 &&
                   a <= value + value) {
                value += value;
                multiple += multiple;
            }

            a -= value;
            quotient += multiple;
        }

        return ((dividend ^ divisor) < 0)
                ? quotient : -quotient;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna