import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int m = words.length;
        int len = words[0].length();

        if ((long) m * len > n) return ans;

        HashMap<String, Integer> ids = new HashMap<>(m * 2);
        int[] need = new int[m];
        int unique = 0;

        for (String w : words) {
            Integer id = ids.get(w);

            if (id == null) {
                id = unique++;
                ids.put(w, id);
            }

            need[id]++;
        }

        int[] have = new int[unique];

        for (int offset = 0; offset < len; offset++) {
            Arrays.fill(have, 0);

            int left = offset;
            int count = 0;

            for (int right = offset; right + len <= n; right += len) {
                Integer id = ids.get(s.substring(right, right + len));

                if (id == null) {
                    while (left < right) {
                        int old = ids.get(
                            s.substring(left, left + len)
                        );
                        have[old]--;
                        left += len;
                    }

                    left = right + len;
                    count = 0;
                    continue;
                }

                have[id]++;
                count++;

                while (have[id] > need[id]) {
                    int old = ids.get(
                        s.substring(left, left + len)
                    );

                    have[old]--;
                    left += len;
                    count--;
                }

                if (count == m) {
                    ans.add(left);

                    int old = ids.get(
                        s.substring(left, left + len)
                    );

                    have[old]--;
                    left += len;
                    count--;
                }
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna