class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int max = 0;
        for(int pile : piles) {
            max = Math.max(max, pile);
        }

        int low = 1, high = max;
        while(low < high) {
            int mid = low + (high - low) / 2;
            long hours = 0;
            for(int pile : piles) {
                hours += (pile + mid - 1) / mid;
                if(hours > h) break;
            }

            if(hours > h)
                low = mid + 1;
            else
                high = mid;
        }
        return low;
    }
}

/*
nlogn time complexitiy with constant extra space
No array Modification
*/
