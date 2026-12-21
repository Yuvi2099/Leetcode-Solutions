class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> h = new HashSet<>();
        HashSet<Integer> h2 = new HashSet<>();
        for(int i : nums1) h.add(i);
        for(int i : nums2) {
            if(h.contains(i)) h2.add(i);
        }
        int[] res = new int[h2.size()];
        int idx = 0;
        for(int i : h2) res[idx++] = i;
        return res;
    }
}