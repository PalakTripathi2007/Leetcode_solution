class Solution {
    public int heightChecker(int[] heights) {
        int count=0;
        int n=heights.length;
        int[]arr=heights.clone();
        for(int j=1;j<n;j++)
        {
            int key=arr[j];
            int i=j-1;
            while(i>=0&&arr[i]>key)
            {
               arr[i+1]=arr[i];
               i=i-1;
            }
            arr[i+1]=key;
        }
        for(int k=0;k<n;k++)
        {
            if(heights[k]!=arr[k])
            {
                count++;
            }
        }
        return count;
    }
}