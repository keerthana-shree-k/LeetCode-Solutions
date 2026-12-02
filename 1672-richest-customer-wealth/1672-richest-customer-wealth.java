import java.util.HashMap;
class Solution {
    public int maximumWealth(int[][] accounts) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < accounts.length; i++) {
            int wealth = 0;
            for (int j = 0; j < accounts[i].length; j++) {
                wealth += accounts[i][j];
            }
            map.put(i, wealth);
        }
        int max = 0;
        for (int wealth : map.values()) {
            max = Math.max(max, wealth);
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna