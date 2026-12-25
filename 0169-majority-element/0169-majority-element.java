class Solution {
    public int majorityElement(int[] nums) {
      HashMap<Integer,Integer> map=new HashMap<>();
      for(int x:nums)
      {
        map.put(x,map.getOrDefault(x,0)+1);
      }
      int max=-1;
      int re=0;
      for(int x:map.keySet())
      {
        if(map.get(x)>max)
        {
            max=Math.max(max,map.get(x));
            re=x;
        }
      }
      return re;
    }
}