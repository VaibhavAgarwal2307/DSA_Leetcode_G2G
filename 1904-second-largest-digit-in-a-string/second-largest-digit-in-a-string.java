class Solution {
    public int secondHighest(String s) {
        
      int first=-1, sec=-1;

        for(int i=0; i<s.length(); i++)
        {
            if(s.charAt(i)>='0' && s.charAt(i)<='9')
            {
                int temp=s.charAt(i)-'0';
                if(temp>first)
                {
                  sec=first;
                  first=temp;
                }
                else if(temp>sec && temp<first)
                sec=temp;
            }
        }

        return sec;
    }
}