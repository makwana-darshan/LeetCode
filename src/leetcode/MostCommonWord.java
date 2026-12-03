package leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MostCommonWord {
    public String mostCommonWord(String paragraph, String[] banned) {
        Set<String> bannedSet = new HashSet<>(Arrays.asList(banned));
        Map<String, Integer> counts = new HashMap<>();

        int n = paragraph.length();
        char[] buf = new char[n];
        String ans = "";
        int maxCount = 0;
        int i = 0;

        while (i < n) {
            while (i < n && !isLetter(paragraph.charAt(i))) {
                i++;
            }

            int len = 0;
            while (i < n && isLetter(paragraph.charAt(i))) {
                buf[len++] = (char) (paragraph.charAt(i) | 32);
                i++;
            }

            if (len > 0) {
                String word = new String(buf, 0, len);
                if (!bannedSet.contains(word)) {
                    int newCount = counts.getOrDefault(word, 0) + 1;
                    counts.put(word, newCount);
                    if (newCount > maxCount) {
                        maxCount = newCount;
                        ans = word;
                    }
                }
            }
        }

        return ans;
    }

    private boolean isLetter(char c) {
        char lower = (char) (c | 32);
        return lower >= 'a' && lower <= 'z';
    }
}