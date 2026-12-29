import java.util.*;

class Solution {
    public void sortColors(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        int index = 0;

        // Put 0, 1 and 2 into original array
        for (int key = 0; key <= 2; key++) {

            for (int i = 0; i < map.getOrDefault(key, 0); i++) {
                nums[index] = key;
                index++;
            }
        }
    }
}