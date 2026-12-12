class Solution {
    public long maxProduct(int[] nums) {
        long first = 0, second = 0; // two largest absolute values
        for (int x : nums) {
            long a = Math.abs((long) x);
            if (a > first) {
                second = first;
                first = a;
            } else if (a > second) {
                second = a;
            }
        }
        return first * second * 100000L;
    }
}