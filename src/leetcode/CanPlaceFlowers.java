package leetcode;

import java.util.*;

public class CanPlaceFlowers {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n == 0) {
            return true;
        }
        int len = flowerbed.length;
        int i = 0;
        while (i < len) {
            if (flowerbed[i] == 1) {
                i += 2;
            } else if ((i == 0 || flowerbed[i - 1] == 0) && (i == len - 1 || flowerbed[i + 1] == 0)) {
                if (--n == 0) {
                    return true;
                }
                i += 2;
            } else {
                i++;
            }
        }
        return false;
    }
}
