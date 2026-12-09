class Solution {
    public boolean ISW(char n)
    {
        if(n=='W')
        {
            return true;
        }
        return false;
    }
    public int minimumRecolors(String blocks, int k) {
        int count=0;
        int n=blocks.length();
        for(int i=0;i<k;i++)
        {
            if(ISW(blocks.charAt(i)))
            {
                count++;
            }
        }
       int  min_count=count;
        for(int i=k;i<n;i++)
        {
            if(ISW(blocks.charAt(i)))
            {
                count++;
            }
            if(ISW(blocks.charAt(i-k)))
            {
                count--;
            }
            min_count=Math.min(min_count,count);
        }  
        return min_count;
    }
}