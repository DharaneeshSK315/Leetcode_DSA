class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
       HashSet<Integer> set1=new HashSet<>();
       HashSet<Integer> set2=new HashSet<>();
       ArrayList<Integer> list=new ArrayList<>();
       for(int x:nums1)
       {
        set1.add(x);
       }
       for(int x:nums2)
       {
        set2.add(x);
       }
       for(int x:set2)
       {
        if(set1.contains(x))
        {
            list.add(x);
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