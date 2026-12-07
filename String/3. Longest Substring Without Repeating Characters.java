class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] lastSeen = new int[128];
        Arrays.fill(lastSeen, -1);

        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            left = Math.max(left, lastSeen[c] + 1);
            maxLen = Math.max(maxLen, right - left + 1);
            lastSeen[c] = right;
        }

        return maxLen;
    }
}


/*
Store last index of each character.
left = start of current valid window.
If character repeats, jump left to lastSeen[c] + 1.
left = Math.max(left, lastSeen[c] + 1) to avoid moving backward.
Update maxLen = Math.max(maxLen, right - left + 1).
Update lastSeen[c] = right.

HashMap/set + sliding window
*/
