
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long l = 1;
        long h = Integer.MAX_VALUE;
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);
        while (l < h) {
            long mid = l + (h - l) / 2;
            long cnt = mid / a + mid / b + mid / c - mid / ab - mid / bc - mid / ac + mid / abc;
            if (cnt < n) l = mid + 1;
            else h = mid;
        }
        return (int) l;
    }
    public long gcd(long a, long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
    public long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}
