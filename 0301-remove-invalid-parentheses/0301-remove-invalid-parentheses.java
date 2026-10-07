class Solution {
    public List<String> removeInvalidParentheses(String s) {
        List<String> ans = new ArrayList<>();
        remove(s, 0, 0, new char[]{'(', ')'}, ans);
        return ans;
    }

    private void remove(String s, int checkStart, int removeStart,
                        char[] par, List<String> ans) {

        int balance = 0;

        for (int i = checkStart; i < s.length(); i++) {
            if (s.charAt(i) == par[0]) {
                balance++;
            } else if (s.charAt(i) == par[1]) {
                balance--;
            }

            // Too many closing parentheses
            if (balance < 0) {
                for (int j = removeStart; j <= i; j++) {

                    if (s.charAt(j) != par[1]) {
                        continue;
                    }

                    // Skip duplicate removals
                    if (j > removeStart && s.charAt(j) == s.charAt(j - 1)) {
                        continue;
                    }

                    remove(
                        s.substring(0, j) + s.substring(j + 1),
                        i,
                        j,
                        par,
                        ans
                    );
                }

                return;
            }
        }

        // No invalid parentheses in this direction.
        // Reverse and check the opposite direction.
        String reversed = new StringBuilder(s).reverse().toString();

        if (par[0] == '(') {
            remove(reversed, 0, 0, new char[]{')', '('}, ans);
        } else {
            // Completely valid string
            ans.add(reversed);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna