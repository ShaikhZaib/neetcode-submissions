class Solution 
{
    public double myPow(double x, int n) 
    {
        // Special cases.
        if (x == 0) return 0;
        if (n == 0) return 1;

        // Convert to long to handle Integer.MIN_VALUE.
        double result = power(x, Math.abs((long) n));

        // Negative exponent:
        // x^-n = 1 / x^n  
        return n >= 0 ? result : 1 / result;
    }

    private double power(double x, long n)
    {
        // x^0 = 1
        if (n == 0) return 1;

        // Solve half of the problem.
        double half = power(x, n / 2);

        // Even exponent:
        // x^8 = x^4 * x^4
        if (n % 2 == 0) return half * half;

        // Odd exponent:
        // x^5 = x * x^2 * x^2 
        return x * half * half;
    }
    // Time Complexity -> O(log n)
    // Space Complexity -> O(log n)
}