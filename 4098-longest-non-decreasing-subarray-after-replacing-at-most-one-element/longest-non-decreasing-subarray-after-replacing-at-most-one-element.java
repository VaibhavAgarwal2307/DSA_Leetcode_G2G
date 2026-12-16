class Solution {
    public int longestSubarray(int[] nums) {

        if(nums.length<=2)
        return nums.length;
        
        int left=0, c=0, max=0, idx=-1;

        for(int right=0; right<nums.length-1; right++)
        {
        if(nums[right]>nums[right+1])
        {
            if(c==1)
            {
                left=idx+1;
            }
       idx=right;
       c=1;
        }
        
    if(c==1 && idx>left && idx+1<right+1) 
    {
    if(nums[idx-1]>nums[idx+1] && nums[idx]>nums[idx+2]) 
    {
    left=idx;
    }
    }

    max=Math.max(max,(right+1)-left+1);
        }
        
      return max;
    }
}