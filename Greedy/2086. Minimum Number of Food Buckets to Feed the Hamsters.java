class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 'H')
                continue;

            // Already fed by bucket on left
            if (i > 0 && arr[i - 1] == 'B')
                continue;

            // Prefer bucket on right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                buckets++;
            }
            // Otherwise place on left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                buckets++;
            }
            // Impossible to feed
            else {
                return -1;
            }
        }

        return buckets;
    }
}




/*
1) Traverse the string from left to right.
2) If current character is '.', skip it.
3) If current hamster is already fed by a bucket on the left, continue.
4) Prefer placing a bucket on the right:
   H.  -> place bucket at right position
5) If right is not possible, place bucket on the left:
   .H  -> place bucket at left position
6) If neither left nor right is empty, return -1.
7) Count buckets placed.
8) Return count.
*/
