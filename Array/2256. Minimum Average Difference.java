class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < nums.length; i++) {
            leftSum += nums[i];
            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == nums.length - 1) ? 0 : (totalSum - leftSum) / (nums.length - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}


/*
Approach: One-pass traversal
1. Calculate the total sum of the array.
2. Maintain a running leftSum.
3. For each index:
   - Add nums[i] to leftSum.
   - Calculate the left average: leftSum / (i + 1).
   - Calculate the right sum: totalSum - leftSum.
   - Calculate the right average. If no elements remain, use 0.
   - Calculate the absolute difference.
   - Update the answer only when the difference is strictly smaller. This preserves the smallest index in case of a tie.
 
*/
