class Solution {
    public boolean isPalindrome(int x) {
        
        if(x<0)
        return false;

        char ch[]=String.valueOf(x).toCharArray();
        int left=0, right=ch.length-1;

        while(left<right)
        {
            if(ch[left]!=ch[right])
            return false;

            left++;
            right--;
        }
        return true;
    }
}