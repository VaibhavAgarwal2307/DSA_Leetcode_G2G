class Solution {
    public long maxProduct(int[] nums) {
        
       long max1=-100000;
       long max2=-100000;

       for(int n: nums)
       {
        long absVal=Math.abs(n);

        if(absVal>max1)
        {
            max2=max1;
            max1=absVal;
        }
        else if(absVal>max2)
        {
            max2=absVal;
        }
       }
       return max1*max2*100000;
    }
}