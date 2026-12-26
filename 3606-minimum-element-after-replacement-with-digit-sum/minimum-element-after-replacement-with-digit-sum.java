class Solution {
    public int minElement(int[] nums) {
        
        int min=Integer.MAX_VALUE, sum=0;

        for(int n: nums)
        {
            while(n>0)
            {
                sum+=n%10;
                n/=10;
            }
            min=Math.min(min, sum);
            sum=0;
        }
        return min;
    }
}