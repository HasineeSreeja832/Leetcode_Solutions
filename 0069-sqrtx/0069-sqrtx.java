class Solution {
    public int mySqrt(int x) {
        // Edge case
        if (x == 0 || x == 1) {
            return x;
        }
        
        int low = 1;
        int high = x;
        int ans = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            // Check whether mid * mid is equal to x
            if (mid <= x / mid) {

                ans = mid;       // Store possible answer
                low = mid + 1;   // Search right side

            } else {

                high = mid - 1;  // Search left side
            }
        }

        return ans;
    }
}