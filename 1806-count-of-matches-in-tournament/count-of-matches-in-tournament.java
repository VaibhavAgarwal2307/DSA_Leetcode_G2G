class Solution {
    public int numberOfMatches(int n) {
        
      return countOfMatches(n);  
    }

    int countOfMatches(int n)
    {
        int c=0;
        
        if(n<=1)
        return 0;
        
            if(n%2==0)
            {
              return  c+ n/2 +  countOfMatches(n/2);
            }
            else 
            {
               return c+(n-1)/2 + countOfMatches((n-1)/2 +1);
            }
        
    }
}