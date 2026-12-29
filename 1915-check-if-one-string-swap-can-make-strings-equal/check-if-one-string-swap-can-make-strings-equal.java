class Solution {
    public boolean areAlmostEqual(String s1, String s2) {
        
        Map<Character, Integer> map1=new HashMap<>();
        Map<Character, Integer> map2=new HashMap<>();

        int c=0, k=0;

        for(char ch: s1.toCharArray())
        {
            map1.put(ch, map1.getOrDefault(ch,0)+1);
        }

        for(char ch: s2.toCharArray())
        {
            map2.put(ch, map2.getOrDefault(ch,0)+1);
        }

        for(char ch: s1.toCharArray())
        {
            if(map2.get(ch)!=map1.get(ch))
            return false;
        }

        for(int i=0; i<s1.length(); i++)
        {
            if(s1.charAt(i)!=s2.charAt(i))
            {
                c++;
                if(c==1)
                {
                    k=i;
                }
                if(c==2)
                {
                    if(s1.charAt(i)!=s2.charAt(k))
                    return false;
                }
                if(c>2)
                return false;
            }
        }
        return true;
    }
}