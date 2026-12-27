class Solution {
    public int passThePillow(int n, int time) {

        int i=1, k=0;
        
        while(time>0)
        {  
           if(i>0 && k==1)
            {
            i--;
            time--;
            if(i==1)
            k=0;
            continue;
            }

            else if(i<n && k==0)
            {
            i++;
            time--;
            if(i==n)
            k=1;
            continue;
            }
 
        }

        return i;
    }
}