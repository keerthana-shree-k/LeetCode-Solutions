class Solution {
    public int mostWordsFound(String[] sentences) {
        int max = 0;
        for(int i=0;i<sentences.length;i++) {
            int a = countSpaces(sentences[i]);
            if(a > max) {
                max = a;
            }
        }
        return max;
    }
    public int countSpaces(String s) {
        int count = 1;
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i) == ' '){
                count++;
            }
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna