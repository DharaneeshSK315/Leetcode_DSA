class Solution {
    public int findNonMinOrMax(int[] nums) {
        Arrays.sort(nums);
        int l=nums.length;
        if(l>2)
        {
            return nums[1];
        }
        else
        {
            return -1;
        }
    }
}