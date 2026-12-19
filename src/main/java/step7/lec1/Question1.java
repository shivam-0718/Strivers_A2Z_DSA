package step7.lec1;

/**
 * Implement the power function pow(x, n) , which calculates the x raised to n i.e. x^n.
 */
public class Question1 {
    // brute-force solution
    public double myPowerFunction(double x, int n) {
        if(n == 0 || x == 1.0) {
            return 1;
        }

        long pow = n; // to avoid integer overflow

        // handling negative exponents
        if(n < 0) {
            x = 1/x; // take reciprocal of x as per exponent formula
            pow = -1L * n; // to make negative exponents into positive exponents
        }

        double ans = 1;
        for(int i = 0; i < pow; i++) {
            ans *= x;
        }

        return ans;
    }
    // Time Complexity: O(N)
    // Space Complexity: O(1)

    // optimal solution - iterative approach
    public double myPower(double x, int n) {
        double ans = 1;
        long num = n;

        if(n < 0) {
            x = 1 / x;
            num = -1L * n;
        }

        while(num > 0) {
            if(num % 2 != 0) { // if num is odd power, take one base out, multiply with ans, and
                ans = ans * x;
                num = num - 1;
            } else {
                x = x * x; // multiply the base by itself if num is even power
                num = num / 2;
            }
        }

        return ans;
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(1)

    // optimal solution - recursive approach
    public double myPow(double x, int n) {
        // recursion approach
        long num = n;
        if(n < 0) {
            x = 1 / x;
            num = -1L * n;
        }

        return power(x, num);
    }

    private double power(double x, long n) {
        if(n == 0) {
            return 1.0;
        }

        if(n == 1) {
            return x;
        }

        if(n % 2 == 0) {
            return power(x * x, n / 2);
        }

        return x * power(x, n - 1);
    }
    // Time Complexity: O(log2 N)
    // Space Complexity: O(log N)

}
