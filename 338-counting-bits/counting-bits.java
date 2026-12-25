class Solution {
    public int[] countBits(int n) {

        int ans[]=new int[n+1];
        int c=0, k=0;
        
        for(int i=0; i<=n; i++)
        {
            k=i;
            c=0;
            while(k!=0)
            {
                if((k&1)==1)
                c++;

                k=k>>>1;      
            } 
            ans[i]=c;    
        }
        return ans;
    }
}