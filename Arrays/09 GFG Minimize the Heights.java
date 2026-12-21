class Solution {
    public int getMinDiff(int[] arr, int k) {
        int n = arr.length;
        Arrays.sort(arr);
        int res = arr[n - 1] - arr[0];

        // For all indices i, increment arr[0...i-1] by k and
        // decrement arr[i...n-1] by k
        for (int i = 1; i < arr.length; i++) {

            // Impossible to decrement height of ith tower by k, continue
            if (arr[i] - k < 0) continue;

            int minH = Math.min(arr[0] + k, arr[i] - k);
            // reason for having i above and i-1 below is that to keep 2 pointers 
            // and taking diff of same tower is illogical
            int maxH = Math.max(arr[i - 1] + k, arr[n - 1] - k);
            res = Math.min(res, maxH - minH);
        }
        return res;
    }
}
