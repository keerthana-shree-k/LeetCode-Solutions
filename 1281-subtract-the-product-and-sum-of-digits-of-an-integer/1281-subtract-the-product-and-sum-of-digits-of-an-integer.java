class Solution {
    public int subtractProductAndSum(int n) {
        int p=1,s=0,d;
        while(n>0)
        {
            d=n%10;
            s+=d;
            p*=d;
            n/=10;
        }
        return p-s;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna