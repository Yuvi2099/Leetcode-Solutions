class Solution {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] diff = new int[n];
        long sum = 0;
        for (int i = 0; i < n; i++) {
            diff[i] = Math.abs(nums1[i] - nums2[i]);
            sum += diff[i];
        }
        int[] sorted = nums1.clone();
        Arrays.sort(sorted);
        int max = 0;
        for (int i = 0; i < n; i++) {
            int trgt = nums2[i];
            int audit = Integer.MAX_VALUE;
            int idx = Arrays.binarySearch(sorted, trgt);
            if (idx < 0) {
                idx = -idx - 1;
            }
            if (idx < n) {
                audit = Math.min(audit, Math.abs(trgt - sorted[idx]));
            }
            if (idx > 0) {
                audit = Math.min(audit, Math.abs(trgt - sorted[idx - 1]));
            }
            max = Math.max(max, diff[i] - audit);
        }
        return (int) ((sum - max) % 1000000007);
    }
}