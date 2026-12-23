class Solution {
    public double average(int[] salary) {
       Arrays.sort(salary);
       int l=salary.length;
       int sum=0;
       for(int i=1;i<l-1;i++)
       {
        sum=sum+salary[i];
       } 
       double avg=(double)sum/(l-2);
       return avg;
    }
}