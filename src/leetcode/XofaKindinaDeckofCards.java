package leetcode;

public class XofaKindinaDeckofCards {
    public boolean hasGroupsSizeX(int[] deck) {
        int max = 0;
        for (int card : deck) {
            if (card > max) max = card;
        }

        int[] count = new int[max + 1];
        for (int card : deck) {
            count[card]++;
        }
        int g = 0;
        for (int c : count) {
            if (c > 0) {
                g = gcd(g, c);
            }
        }
        return g >= 2;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}
