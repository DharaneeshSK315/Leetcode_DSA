class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int duplicate=0;
        int missing=0;
        int count=0;
       HashSet<Integer> set=new HashSet<>();
       for(int i=0;i<grid.length;i++)
       {
        for(int j=0;j<grid.length;j++)
        {
            if(set.contains(grid[i][j]))
            {
              duplicate=grid[i][j];
              count++;
            }
            else
            {
                set.add(grid[i][j]);
                count++;
            }
        }
       }
       for(int i=1;i<=count;i++ )
       {
        if(!set.contains(i))
        {
            missing=i;
        }
       }
       return new int[]{duplicate,missing}; 
    }
}