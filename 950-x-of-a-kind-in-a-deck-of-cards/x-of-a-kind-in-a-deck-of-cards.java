class Solution {
    public boolean hasGroupsSizeX(int[] deck) {
        
        Map<Integer, Integer> map=new HashMap<>();
        
        if(deck.length==1)
        return false;

        for(int i=0; i<deck.length; i++)
        {
            map.put(deck[i], map.getOrDefault(deck[i],0)+1);
        }

        int arr[]=new int[map.size()];
        int k=0;

        for(int n: map.values())
        {
            if(n==1)
            return false;
            arr[k++]=n;
        }
        Arrays.sort(arr);

        for(int i=2; i<=arr[0]; i++)
        {
            boolean canDevide=true;
             for(int j=0; j<arr.length; j++)
       {
       if(arr[j]%i!=0)
       {
        canDevide=false;
        break;
       }
            }
            if(canDevide)
            return true;
        }      

        return false;
    }
}