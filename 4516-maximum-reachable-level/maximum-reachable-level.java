class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        
        while(x<100 && t>0)
        {
            if(x<70)
            {
                if(t-fastRate<0)
                break;
            x++;
            t-=fastRate;
            }

            else 
            {
                if(t-slowRate<0)
                break;
                x++;
            t-=slowRate;
            }
        }

        return x;
    }
}