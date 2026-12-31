class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String,Integer> map= new HashMap<>();
        HashMap<String,Integer> map1= new HashMap<>();
        for(String x:words1)
        {
            map.put(x,map.getOrDefault(x,0)+1);
        }
        for(String x:words2)
        {
            map1.put(x,map1.getOrDefault(x,0)+1);
        }
        int count=0;
        for(String x:map.keySet())
        {
            if(map.get(x)==1 && map1.getOrDefault(x,0)==1)
            {
                count++;
            }
        }
        return count;
    }
}