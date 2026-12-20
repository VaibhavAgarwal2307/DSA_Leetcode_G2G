class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        
        Map<Character, Integer> map=new HashMap<>();

        int sum=0;

        for(int i=0; i<word.length(); i++)
        {
            map.put(word.charAt(i), map.getOrDefault(word.charAt(i),0)+1);
        }

        for(int i=0; i<chars.length(); i++)
        {
           char c=chars.charAt(i);
           if(map.containsKey(c))
           {
            sum+=Math.min(limits[i], map.get(c));
           }
        }
        return sum;
    }
}