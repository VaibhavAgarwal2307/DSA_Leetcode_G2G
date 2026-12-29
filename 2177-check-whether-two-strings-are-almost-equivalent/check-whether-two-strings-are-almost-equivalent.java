class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {

        Map<Character, Integer> map1=new HashMap<>();
        Map<Character, Integer> map2=new HashMap<>();

    for(char ch: word1.toCharArray())
    {
        map1.put(ch, map1.getOrDefault(ch,0)+1);
    }

    for(char ch: word2.toCharArray())
    {
        map2.put(ch, map2.getOrDefault(ch,0)+1);
    }

    for(char ch: word1.toCharArray())
    {
        if(map2.containsKey(ch))
        {
        if(Math.abs(map2.get(ch)-map1.get(ch))>3)
        return false;
        }
        else if(map1.get(ch)>3)
        return false;
    }

    for(char ch: word2.toCharArray())
    {
        if(map1.containsKey(ch))
        {
        if(Math.abs(map2.get(ch)-map1.get(ch))>3)
        return false;
        }
        else if(map2.get(ch)>3)
        return false;
    }

    return true;
        
    }
}