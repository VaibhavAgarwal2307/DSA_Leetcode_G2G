class Solution {
    public String sortVowels(String s) {
        
        char ch[]=s.toCharArray();

        Map<Character, Integer> map=new LinkedHashMap<>();

        for(int i=0; i<ch.length; i++)
        {
            if(ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u')
            map.put(ch[i], map.getOrDefault(ch[i],0)+1);
        }

      List<Character> sortByFreq=map.entrySet().stream().sorted(Map.Entry.<Character,Integer>comparingByValue().reversed()).map(Map.Entry::getKey).collect(Collectors.toList());

      for(int i=0; i<ch.length; i++)
      {
        if(ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u')
        {
            char c=sortByFreq.get(0);
            ch[i]=c;
            map.put(ch[i], map.get(ch[i])-1 );

            if (map.get(ch[i]) == 0) {
                    sortByFreq.remove(0);
        }
      }
      }
      return new String(ch);
    }
}