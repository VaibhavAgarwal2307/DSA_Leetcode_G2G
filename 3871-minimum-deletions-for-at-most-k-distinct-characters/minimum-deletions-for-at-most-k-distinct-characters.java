class Solution {
    public int minDeletion(String s, int k) {

   int freq[]= new int[26];

   int distinct=0, ans=0;

   for(char ch: s.toCharArray())
   {
    if(freq[ch-'a']==0)
    distinct++;
    freq[ch-'a']++;
   }

if(distinct<=k)
return 0;

Arrays.sort(freq);

for(int i=26-distinct; i<26-k; i++)
{
    ans+=freq[i];
}

return ans;
    }
}