class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();

        for (int num : nums1) {
            s1.add(num);
        }

        for (int num : nums2) {
            s2.add(num);
        }

        // Select the smaller set
        Set<Integer> smaller = s1.size() <= s2.size() ? s1 : s2;
        Set<Integer> larger = s1.size() <= s2.size() ? s2 : s1;

        int[] res = new int[smaller.size()];
        int k = 0;

        for (int num : smaller) {
            if (larger.contains(num)) {
                res[k++] = num;
            }
        }

        return Arrays.copyOf(res, k);
    }
}