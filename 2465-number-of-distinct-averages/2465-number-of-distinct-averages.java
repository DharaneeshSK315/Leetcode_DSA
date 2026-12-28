import java.util.*;

class Solution {
    public int distinctAverages(int[] nums) {

        Arrays.sort(nums);

        HashSet<Float> set=new HashSet<>();

        int n = nums.length - 1;

        for (int i = 0; i < nums.length / 2; i++) {

            float avg = (float)(nums[i] + nums[n]) / 2.0f;
             set.add(avg);

            n--;
        }

        return set.size();
    }
}