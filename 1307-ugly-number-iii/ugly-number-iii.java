import java.math.BigInteger;
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), ac = lcm(a, c), bc = lcm(b, c), abc = lcm(ab, c);
        LongUnaryOperator count = x -> x / a + x / b + x / c - x / ab - x / bc - x / ac + x / abc;
        long x = BigInteger.valueOf(n).multiply(BigInteger.valueOf(abc))  
                .divide(BigInteger.valueOf(count.applyAsLong(abc))).longValue();
        x = Math.max(x / a * a, Math.max(x / b * b, x / c * c));  
        long have = count.applyAsLong(x);
        while (have < n) {  
            x = Math.min(x - x % a + a, Math.min(x - x % b + b, x - x % c + c));
            have++;
        }
        while (have > n) {  
            x--;
            x = Math.max(x / a * a, Math.max(x / b * b, x / c * c));
            have--;
        }
        return (int) x;
    }
    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }
    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}