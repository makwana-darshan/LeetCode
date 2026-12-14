package leetcode;

public class ShortestDistancetoaCharacter {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] res = new int[n];
        int prevPos = -n;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) {
                prevPos = i;
            }
            res[i] = i - prevPos;
        }

        int nextPos = 2 * n;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == c) {
                nextPos = i;
            }
            res[i] = Math.min(res[i], nextPos - i);
        }
        return res;
    }
}
