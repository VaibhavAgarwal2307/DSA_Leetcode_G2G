class Solution {
    public boolean validPalindrome(String s) {

        int left=0, right=s.length()-1, c=0, savedLeft=-1, savedRight=-1;

        while(left<right)
        {
            if(s.charAt(left)!=s.charAt(right))
            {
             
             if(c==0)
                {
                c++;
                savedLeft=left;
                savedRight=right-1;
                left++;
                continue;
                }

                else   if(c==1)
                {   
                    c++;
                    left=savedLeft;
                    right=savedRight;
                    continue;
                }
               else return false;

            }
            left++;
            right--;
        }
        return true;
    }
}