class Solution {
    public int minDeletion(String s, int k) {

   Map<Character, Integer> map=new HashMap<>();
   int ans=0, p=0, sum=0;

   for(char ch: s.toCharArray())
   {
    map.put(ch, map.getOrDefault(ch,0)+1);
   }

   if(map.size()==k)
   return 0;

   int arr[]=new int[map.size()];

   for(int a: map.values())
   {
    arr[p]=a;
   p++;
   sum+=a;
   }

   Arrays.sort(arr);
   
   for(int i=0; i<arr.length-k; i++)
   ans+=arr[i];

   return ans;       
    }
}