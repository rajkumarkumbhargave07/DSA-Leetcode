class Solution {
    public String removeStars(String s) {
        char[] arr = s.toCharArray();
        int top = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '*') {
                top--;
            } else {
                arr[top++] = arr[i];
            }
        }

        return new String(arr, 0, top);
    }
}
