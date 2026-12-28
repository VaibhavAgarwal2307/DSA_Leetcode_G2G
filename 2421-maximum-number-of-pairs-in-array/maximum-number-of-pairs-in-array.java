class Solution {
    public int[] numberOfPairs(int[] nums) {
        
        int ans[]=new int[2];

        Map<Integer, Integer> map=new HashMap<>();
        int count=0;

        for(int n: nums)
        {
            map.put(n, map.getOrDefault(n,0)+1);
        }

        for(int k: map.values())
        {
            if(k>1)
            {
                count+=k/2;
            }
        }

        ans[0]=count;
        ans[1]=nums.length-count*2;

        return ans;
    }
}