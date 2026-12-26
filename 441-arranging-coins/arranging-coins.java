class Solution {
    public int arrangeCoins(int n) {

        int i=1;
        
        for(; n>0 ; i++)
        {
            n-=i;
        }

        if(n==0)
        return i-1;

        return i-2;
    }
}