package leetcode;

public class PrimeNumberofSetBitsinBinaryRepresentation {
    public int countPrimeSetBits(int left, int right) {
        int primeMask = 665772;
        int count = 0;
        for (int i = left; i <= right; i++){
            count += (primeMask >> Integer.bitCount(i)) & 1;
        }
        return count;
    }
}
