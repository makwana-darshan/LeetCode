package leetcode;

public class VerifyinganAlienDictionary {
    public boolean isAlienSorted(String[] words, String order) {
        int[] rank = new int[26];
        for (int i = 0; i < 26; i++) {
            rank[order.charAt(i) - 'a'] = i;
        }
        int n = words.length;
        for (int i = 0; i < n - 1; i++) {
            if (!inOrder(words[i], words[i + 1], rank)) {
                return false;
            }
        }
        return true;
    }

    private boolean inOrder(String w1, String w2, int[] rank) {
        int len1 = w1.length();
        int len2 = w2.length();
        int minLen = Math.min(len1, len2);

        for (int i = 0; i < minLen; i++) {
            char ch1 = w1.charAt(i);
            char ch2 = w2.charAt(i);

            if (ch1 != ch2) {
                return rank[ch1 - 'a'] < rank[ch2 - 'a'];
            }
        }
        return len1 <= len2;
    }
}
