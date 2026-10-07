class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();

        if (n < 2) {
            return s;
        }

        // Transform the string to handle odd/even palindromes uniformly
        char[] t = new char[2 * n + 1];

        for (int i = 0; i < t.length; i++) {
            t[i] = (i % 2 == 0) ? '#' : s.charAt(i / 2);
        }

        int[] p = new int[t.length];

        int center = 0;
        int right = 0;

        int bestCenter = 0;
        int bestLength = 0;

        for (int i = 0; i < t.length; i++) {

            int mirror = 2 * center - i;

            if (i < right) {
                p[i] = Math.min(right - i, mirror >= 0 ? p[mirror] : 0);
            }

            // Expand around i
            while (i + 1 + p[i] < t.length &&
                   i - 1 - p[i] >= 0 &&
                   t[i + 1 + p[i]] == t[i - 1 - p[i]]) {
                p[i]++;
            }

            // Update center and right boundary
            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }

            // Track longest palindrome
            if (p[i] > bestLength) {
                bestLength = p[i];
                bestCenter = i;
            }
        }

        int start = (bestCenter - bestLength) / 2;

        return s.substring(start, start + bestLength);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna