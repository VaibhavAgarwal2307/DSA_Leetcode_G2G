class Solution {
    public boolean validDigit(int n, int x) {
        
        String s=Integer.toString(n);
        String str=Integer.toString(x);

        if(s.contains(str) && s.indexOf(str)!=0)
        return true;

        return false;
    }
}