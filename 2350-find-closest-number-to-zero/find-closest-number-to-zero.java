class Solution {
    public int findClosestNumber(int[] nums) {
        
        int min=Integer.MAX_VALUE, ans=min;

        for(int i=0; i<nums.length; i++)
        {
            int abs=Math.abs(nums[i]);
       if(abs<min || (abs==min && nums[i]>ans))
       {
        min=abs;
        ans=nums[i];
       }
        }

        return ans;
    }
}