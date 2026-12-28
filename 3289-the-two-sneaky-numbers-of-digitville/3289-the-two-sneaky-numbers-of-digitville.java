class Solution {
    public int[] getSneakyNumbers(int[] nums) {
       HashSet<Integer> set=new HashSet<>();
       ArrayList<Integer> list=new ArrayList<>();
       for(int i=0;i<nums.length;i++)
       {
        if(set.contains(nums[i]))
        {
            list.add(nums[i]);
        }
        else
        {
            set.add(nums[i]);
        }
       } 
       int[] res=new int[list.size()];
       for(int i=0;i<list.size();i++)
       {
        res[i]=list.get(i);
       }
       return res;
       
    }
}