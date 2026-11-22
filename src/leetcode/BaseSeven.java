package leetcode;

public class 86 {
    public String convertToBase7(int num) {
        if (num == 0) {
            return "0";
        }
        boolean isNegative = num < 0;
        int n = Math.abs(num);

        char[] buf = new char[10];
        int idx = 10;

        while (n > 0) {
            buf[--idx] = (char) ('0' + (n % 7));
            n /= 7;
        }
        if (isNegative) {
            buf[--idx] = '-';
        }
        return new String(buf, idx, 10 - idx);
    }
}
