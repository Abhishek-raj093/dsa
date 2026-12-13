import java.util.*;

class Solution {
    long ab, bc, ac, abc;

    public int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);

        long l = 1, r = 2_000_000_000L, ans = 0;

        while (l <= r) {
            long m = l + (r - l) / 2;

            if (countUglyNumbers(a, b, c, m) >= n) {
                ans = m;
                r = m - 1;
            } else {
                l = m + 1;
            }
        }

        return (int) ans;
    }

    public long countUglyNumbers(long a, long b, long c, long m) {
        return m / a + m / b + m / c
                - m / ab - m / bc - m / ac
                + m / abc;
    }

    public long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}