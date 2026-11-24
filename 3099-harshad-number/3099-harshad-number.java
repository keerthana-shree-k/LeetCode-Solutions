
class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int t = x, sum = 0;

        while (t > 0) {
            sum += t % 10;
            t /= 10;
        }

        return (x % sum == 0) ? sum : -1;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna