class Solution {
    public int findMaxK(int[] nums) {
        Arrays.sort(nums);
        ArrayList<Integer> list=new ArrayList<>();
        for(int x:nums)
        {
            list.add(x);
        }
        for(int i=nums.length-1;i>=0;i--)
        {
            int tar=-nums[i];
            if(list.contains(tar))
            {
                return nums[i];
            }
        }
        return -1;
    }
}