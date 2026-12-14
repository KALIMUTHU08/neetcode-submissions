class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        List<Integer> ls = new ArrayList<>();
        Set<Integer> hs = new HashSet<>();

        for (int x : nums) {
            max = Math.max(max, x);
            min = Math.min(min, x);
            hs.add(x);
        }

        for (int i = min; i < max; i++) {
            if (!hs.contains(i)) {
                ls.add(i);
            }
        }

        return ls;
    }
}