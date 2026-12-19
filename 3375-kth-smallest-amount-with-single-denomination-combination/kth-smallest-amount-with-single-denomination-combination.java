import java.util.Arrays;

class Solution {
    public long findKthSmallest(int[] coins, int k) {
        int n = coins.length;
        int minCoin = Integer.MAX_VALUE;
        for (int c : coins) {
            minCoin = Math.min(minCoin, c);
        }

        long left = 1;
        long right = (long) minCoin * k;

        int totalSubsets = 1 << n;
        long[] lcms = new long[totalSubsets];
        int[] signs = new int[totalSubsets];

        for (int mask = 1; mask < totalSubsets; mask++) {
            long currentLcm = 1;
            int bits = Integer.bitCount(mask);
            signs[mask] = (bits % 2 == 1) ? 1 : -1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    currentLcm = lcm(currentLcm, coins[i], right);
                    if (currentLcm > right) {
                        break;
                    }
                }
            }
            lcms[mask] = currentLcm;
        }

        while (left < right) {
            long mid = left + (right - left) / 2;
            if (countMultiples(mid, lcms, signs, totalSubsets) >= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private long countMultiples(long x, long[] lcms, int[] signs, int totalSubsets) {
        long count = 0;
        for (int mask = 1; mask < totalSubsets; mask++) {
            if (lcms[mask] <= x) {
                count += signs[mask] * (x / lcms[mask]);
            }
        }
        return count;
    }

    private long lcm(long a, long b, long limit) {
        long g = gcd(a, b);
        long div = b / g;
        if (a > limit / div) {
            return limit + 1;
        }
        return a * div;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}
