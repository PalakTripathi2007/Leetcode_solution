class NumArray {
    int[] prefix;
    public NumArray(int[] nums) {
        int n=nums.length;
        prefix=new int[n+1];
        prefix[0]=nums[0];
        for(int i=0;i<n;i++)
        {
          prefix[i+1]=prefix[i]+nums[i];
        }
    }
    
    public int sumRange(int left, int right) {
        int res=prefix[right+1]-prefix[left];
        return res;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */