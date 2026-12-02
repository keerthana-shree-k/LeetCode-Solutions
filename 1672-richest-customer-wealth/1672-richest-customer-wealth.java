class Solution {
    public int maximumWealth(int[][] accounts) {
        int max=0;
        int n=accounts.length;
        int k=accounts[0].length;
        for(int i=0;i<n;i++)
        {
            int sum=0;
            for(int j=0;j<k;j++)
            {
               sum+=accounts[i][j];
            }
            max=Math.max(max,sum);
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna