package leetcode;

public class CountBinarySubstrings {
    public int countBinarySubstrings(String s) {
        int n = s.length();
        if (n < 2) {
            return 0;
        }
        int prevRun = 0;
        int currRun = 1;
        int ans = 0;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                currRun++;
            } else {
                ans += Math.min(prevRun, currRun);
                prevRun = currRun;
                currRun = 1;
            }
        }
        return ans + Math.min(prevRun, currRun);
    }
}
