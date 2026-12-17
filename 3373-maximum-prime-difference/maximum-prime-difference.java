class Solution {
    public int maximumPrimeDifference(int[] nums) {

        int c=0, min=Integer.MAX_VALUE, max=0;

     for(int i=0; i<nums.length; i++)
     {
        if(nums[i]<2)
        continue;
        c=0;
        for(int j=2; j*j<=nums[i]; j++)
        {
            if(nums[i]%j==0)
            {
                c++;
                break;
            }
        }
        if(c==0)
        {
            min=Math.min(min,i);
            max=Math.max(max, i);
        }
     }

     return Math.abs(min-max);   
    }
}