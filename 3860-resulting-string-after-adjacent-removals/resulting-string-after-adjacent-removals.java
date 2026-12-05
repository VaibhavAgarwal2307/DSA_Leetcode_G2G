class Solution {
    public String resultingString(String s) {
        
        StringBuilder sb=new StringBuilder(s);

        for(int i=0; i<sb.length()-1;)
        {
            if(Math.abs(sb.charAt(i)-sb.charAt(i+1))==1  || Math.abs(sb.charAt(i)-sb.charAt(i+1))==25)
            {
                sb.delete(i, i+2);
                i=Math.max(0,i-1);
            }
            else i++;
        }

        return sb.toString();
    }
}