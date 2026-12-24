class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int l=nums.length;
        int in=0;
        int de=l-1;
        int max=-1;
        for(int i=0;i<l/2;i++)
        {
             max=Math.max(max,(nums[in]+nums[de]));
             in++;
             de--;
        }
        return max;
    }
}