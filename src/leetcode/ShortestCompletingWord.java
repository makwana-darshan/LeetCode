package leetcode;

import java.util.Arrays;

public class ShortestCompletingWord {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        int[] target = new int[26];
        int requiredLen = 0;
        int n = licensePlate.length();
        for (int i = 0; i < n; i++) {
            char ch = licensePlate.charAt(i);
            ch |= 32;
            if (ch >= 'a' && ch <= 'z') {
                target[ch - 'a']++;
                requiredLen++;
            }
        }
        String ans = null;
        int[] count = new int[26];

        for (String word : words) {
            int len = word.length();
            if (len < requiredLen || (ans != null && len >= ans.length())) {
                continue;
            }

            if (matches(word, target, count)) {
                ans = word;
            }
        }

        return ans;
    }

    private boolean matches(String word, int[] target, int[] count) {
        Arrays.fill(count, 0);
        for (int i = 0; i < word.length(); i++) {
            count[word.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (count[i] < target[i]) {
                return false;
            }
        }

        return true;
    }
}
