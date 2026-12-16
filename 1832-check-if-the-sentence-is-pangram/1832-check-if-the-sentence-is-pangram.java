class Solution {
    public boolean checkIfPangram(String sentence) {
        for(char c='a';c<='z';c++){
            if(sentence.indexOf(c)==-1)
            return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna