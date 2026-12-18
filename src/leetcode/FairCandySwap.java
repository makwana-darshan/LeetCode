package leetcode;

import java.util.HashSet;
import java.util.Set;

public class FairCandySwap {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int numA = 0;
        int numB = 0;
        for (int a : aliceSizes) {
            numA += a;
        }
        for (int b : bobSizes) {
            numB += b;
        }
        int diff = (numB - numA) / 2;
        Set<Integer> bobSet = new HashSet<>(bobSizes.length);
        for (int b : bobSizes) {
            bobSet.add(b);
        }
        for (int a : aliceSizes) {
            int b = a + diff;
            if (bobSet.contains(b)) {
                return new int[]{a, b};
            }
        }
        return new int[0];
    }
}
