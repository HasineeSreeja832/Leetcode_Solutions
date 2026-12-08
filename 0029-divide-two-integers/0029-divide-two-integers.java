class Solution {
    public int divide(int dividend, int divisor) {
        // Handle integer overflow
        if (dividend == Integer.MIN_VALUE &&
            divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Determine the sign of the answer
        boolean negative = (dividend < 0) ^ (divisor < 0);

        // Convert both numbers to long
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        long quotient = 0;

        // Keep subtracting large multiples
        while (a >= b) {

            long temp = b;
            long multiple = 1;

            // Find the largest doubled divisor
            while (a >= (temp << 1)) {
                temp = temp << 1;
                multiple = multiple << 1;
            }

            // Subtract that multiple
            a = a - temp;

            // Add the corresponding quotient
            quotient = quotient + multiple;
        }

        // Apply the correct sign
        if (negative) {
            quotient = -quotient;
        }

        return (int) quotient;
    }
}