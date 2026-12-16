class Solution {
    public String reverseWords(String s) {
        char[] strArr = s.toCharArray();
        int start = 0;
        int spaceIndex = s.indexOf(" ", start);
        while(spaceIndex != -1) {
            swap(strArr, start, spaceIndex - 1);
            start = spaceIndex + 1;
            spaceIndex = s.indexOf(" ", start);
        }
        swap(strArr, start, strArr.length-1);
        return new String(strArr);
    }
    private void swap(char[] strArr, int start, int end) {
        while (start < end) {
                char temp = strArr[start];
                strArr[start] = strArr[end];
                strArr[end] = temp;
                start++;
                end--;
            }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna