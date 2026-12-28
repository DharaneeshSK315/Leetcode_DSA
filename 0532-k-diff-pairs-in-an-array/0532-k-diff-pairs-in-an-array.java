import java.util.*;

class Solution {
    public int findPairs(int[] nums, int k) {

        if (k < 0) return 0;

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        for (int x : nums) {
            if (set.contains(x - k)) {
                result.add(x);
            }

            if (set.contains(x + k)) {
                result.add(x + k);
            }

            set.add(x);
        }

        return result.size();
    }
}