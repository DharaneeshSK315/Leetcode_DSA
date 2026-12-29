class Solution {
    public void reverseString(char[] s) {
        int start=0;
        int len=s.length-1;
        while(start<len)
        {
           char temp=s[start];
           s[start]=s[len];
           s[len]=temp;
           start++;
           len--;
        }
    }
}