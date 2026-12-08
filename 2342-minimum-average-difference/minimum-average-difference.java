
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long totalSum = 0;
        long leftSum = 0;

        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int ans = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        // Calculate average difference
        for (int i = 0; i < n; i++) {

            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightSum = totalSum - leftSum;

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = (int) diff;
                ans = i;
            }
        }

        return ans;
    }
}
