class Solution {
    public int minimumAverageDifference(int[] nums) {

        int idx=0;
       long min=Long.MAX_VALUE;
        long sum=0, s1=0;
        
        for(int n: nums)
        {
            sum+=n;
        }

        for(int i=0; i<nums.length; i++)
        {
            s1=s1+ nums[i];
            long leftAvg= s1/(i+1);
            long rightAvg=(i==nums.length-1) ? 0 : (sum-s1)/(nums.length-i-1);

            long diff=Math.abs(leftAvg-rightAvg);
           
           if(diff<min)
           {
            min=diff;
            idx=i;
           }
        }

        return idx;
    }
}