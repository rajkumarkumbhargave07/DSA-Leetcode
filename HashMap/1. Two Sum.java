class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[0];
    }
}



/*

1) Create a HashMap to store (number, index).
2) For each element, find complement = target - nums[i].
3) Check if complement already exists in HashMap.
4) If found, return [storedIndex, currentIndex].
5) Otherwise, store current number and its index.
6) Continue until pair is found.

*/
