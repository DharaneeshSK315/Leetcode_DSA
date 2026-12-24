class Solution {
    public int findMaxK(int[] nums) {
       HashSet set=new HashSet<>();
       int max=-1;
       for(int x:nums)
       {
        if(set.contains(-x))
        {
            max=Math.max(max,Math.abs(x));
        }
        set.add(x);
       }
       return max;
    }
}