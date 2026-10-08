class Solution {
    public String removeOuterParentheses(String s) {
        int n = s.length();
        char[] res = new char[n];
        int j = 0, depth = 0;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (c == '(') {
                if (depth++ > 0) {
                    res[j++] = c;
                }
            } else {
                if (--depth > 0) {
                    res[j++] = c;
                }
            }
        }

        return new String(res, 0, j);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna