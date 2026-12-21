class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {

        int total=0, i=0;
        
        for(i=0; i<timeSeries.length-1; i++)
        {
         if(timeSeries[i+1]>(timeSeries[i]+duration-1))
         {
            total+=duration;
         }
         else total=total+timeSeries[i+1]-timeSeries[i];
        }

        return total+duration;
    }
}