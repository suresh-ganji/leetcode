class Solution {
    public int longestConsecutive(int[] nums) {
         HashSet<Integer> set = new HashSet<>();

        // Add all elements
        for (int num : nums) {
            set.add(num);
        }

        int max = 0;

        for (int num : set) {

            // Find the starting point
            if (num == Integer.MIN_VALUE || !set.contains(num - 1)) {

                int count = 1;
                long next = (long) num + 1;

                // Count consecutive numbers
                while (next <= Integer.MAX_VALUE &&
                       set.contains((int) next)) {

                    count++;
                    next++;
                }

                max = Math.max(max, count);
            }
        }

        return max;
    }
}